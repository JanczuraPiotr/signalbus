package pl.signalbus.orm;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import pl.signalbus.dao.ConsoleDao;
import pl.signalbus.dao.DeviceDao;
import pl.signalbus.dao.MagistralaDao;
import pl.signalbus.dao.VariableDao;
import pl.signalbus.event.ConsoleLogoutEvent;
import pl.signalbus.event.DeviceDeleteEvent;
import pl.signalbus.event.DeviceUpdateEvent;
import pl.signalbus.event.MagistralaDeleteEvent;
import pl.signalbus.event.MagistralaUpdateEvent;
import pl.signalbus.event.VariableDeleteEvent;
import pl.signalbus.event.VariableUpdateEvent;
import pl.signalbus.exception.RecordNotFoundException;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Comparator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

@Component
public class OrmContext {

    @PostConstruct
    void registerContext() {
        ModelOrm.registerContext(this);
    }

    @PreDestroy
    void unregisterContext() {
        ModelOrm.unregisterContext(this);
    }

    private static final class CacheEntry<T> {
        private final T value;
        private final AtomicReference<Instant> lastAccessedAt;

        private CacheEntry(T value, Instant now) {
            this.value = value;
            this.lastAccessedAt = new AtomicReference<>(now);
        }

        private T value() {
            return value;
        }

        private AtomicReference<Instant> cachedAt() {
            return lastAccessedAt;
        }

        private void touch(Instant now) {
            lastAccessedAt.set(now);
        }

        private boolean isExpired(Instant now, Duration ttl) {
            return Duration.between(lastAccessedAt.get(), now).compareTo(ttl) > 0;
        }
    }

    private static final String CACHE_TTL_SECONDS = "${signalbus.orm.cache-ttl-sec:3600}";
    private static final String MAX_ELEMENTS_IN_CACHE = "${signalbus.orm.max-elements-in-cache:1000}";

    private final Duration cacheTtl;
    private final int maxElementsInCache;

    private final ConsoleDao consoleDao;
    private final DeviceDao deviceDao;
    private final VariableDao variableDao;
    private final MagistralaDao magistralaDao;

    private final Map<UUID, CacheEntry<ConsoleOrm>> consoleMap = new ConcurrentHashMap<>();
    private final Map<UUID, CacheEntry<DeviceOrm>> deviceMap = new ConcurrentHashMap<>();
    private final Map<Long, CacheEntry<VariableOrm>> variableMap = new ConcurrentHashMap<>();
    private final Map<Long, CacheEntry<MagistralaOrm>> magistralaMap = new ConcurrentHashMap<>();

    private final Map<UUID, List<UUID>> consoleDevice = new ConcurrentHashMap<>();
    private final Map<UUID, List<UUID>> consoleMagistrala = new ConcurrentHashMap<>();

    public OrmContext(@Qualifier("consoleOrmDaoImpl") ConsoleDao console,
                      @Qualifier("deviceOrmDaoImpl") DeviceDao deviceDao,
                      @Qualifier("variableOrmDaoImpl") VariableDao variableDao,
                      @Qualifier("magistralaOrmDaoImpl") MagistralaDao magistralaDao,
                      @Value(CACHE_TTL_SECONDS) long cacheTtlSec,
                      @Value(MAX_ELEMENTS_IN_CACHE) int maxElementsInCache) {
        this.cacheTtl = Duration.ofSeconds(cacheTtlSec);
        this.consoleDao = console;
        this.deviceDao = deviceDao;
        this.variableDao = variableDao;
        this.magistralaDao = magistralaDao;
        this.maxElementsInCache = maxElementsInCache;
    }

    public ConsoleOrm console(UUID id) {
        if (!consoleMap.containsKey(id)) {

            var r = consoleDao.get(id)
                         .map(console -> new ConsoleOrm(console))
                         .orElseThrow(() -> new RecordNotFoundException("console", id));
            consoleMap.put(id, new CacheEntry<>(r, Instant.now()));
            return r;
        }

        return consoleMap.get(id).value();
    }

    public void invalidateConsole(UUID id) {
        var consoleOrm = consoleMap.remove(id);
        if (consoleOrm != null) {
            consoleOrm.value().invalidate();
        }
    }

    public List<UUID> deviceForConsole(ConsoleOrm console) {
        var now = Instant.now();
        return deviceDao.findForConsole(console.id()).stream()
                .map(row -> {
                    var orm = new DeviceOrm(row, console);
                    deviceMap.put(orm.id(), new CacheEntry<>(orm, now));
                    return orm.id();
                })
                .toList();
    }

    DeviceOrm device(ConsoleOrm console, UUID id) {
        var entry = deviceMap.get(id);
        if (entry == null || entry.value().console() != console) {
            return null;
        }
        entry.touch(Instant.now());
        return entry.value();
    }

    public List<Long> magistralaForConsole(ConsoleOrm console) {
        var now = Instant.now();
        return magistralaDao.findForConsole(console.id()).stream()
                .map(row -> {
                    var orm = new MagistralaOrm(row, console);
                    magistralaMap.put(orm.id(), new CacheEntry<>(orm, now));
                    return orm.id();
                })
                .toList();
    }

    MagistralaOrm magistrala(ConsoleOrm console, Long id) {
        var entry = magistralaMap.get(id);
        if (entry == null || entry.value().console() != console) {
            return null;
        }
        entry.touch(Instant.now());
        return entry.value();
    }

    @Scheduled(fixedRateString = CACHE_TTL_SECONDS, timeUnit = TimeUnit.SECONDS)
    public void removeExpiredEntries() {
        Instant now = Instant.now();

        consoleMap.values().removeIf(entry -> entry.isExpired(now, cacheTtl));
        deviceMap.values().removeIf(entry -> entry.isExpired(now, cacheTtl));
        variableMap.values().removeIf(entry -> entry.isExpired(now, cacheTtl));
        magistralaMap.values().removeIf(entry -> entry.isExpired(now, cacheTtl));
    }

    @Scheduled(fixedRate = 1, timeUnit = TimeUnit.MINUTES)
    public void removeExcessEntries() {
        trimCache(consoleMap);
        trimCache(deviceMap);
        trimCache(variableMap);
        trimCache(magistralaMap);
    }

    @EventListener
    public void onConsoleLogout(ConsoleLogoutEvent event) {
        consoleMap.remove(event.id());
    }

    @EventListener
    public void onDeviceUpdate(DeviceUpdateEvent event) {
        deviceMap.remove(event.device().id());
    }

    @EventListener
    public void onDeviceDelete(DeviceDeleteEvent event) {
        deviceMap.remove(event.device().id());
    }

    @EventListener
    public void onVariableUpdate(VariableUpdateEvent event) {
        variableMap.remove(event.variable().id());
    }

    @EventListener
    public void onVariableDelete(VariableDeleteEvent event) {
        variableMap.remove(event.variable().id());
    }

    @EventListener
    public void onMagistralaUpdate(MagistralaUpdateEvent event) {
        magistralaMap.remove(event.magistrala().id());
    }

    @EventListener
    public void onMagistralaDelete(MagistralaDeleteEvent event) {
        magistralaMap.remove(event.magistrala().id());
    }

    private <K, T> void trimCache(Map<K, CacheEntry<T>> cache) {
        if (cache.size() <= maxElementsInCache) {
            return;
        }

        var oldestFirst = cache.entrySet().stream()
                               .sorted(Comparator.comparing(entry -> entry.getValue().cachedAt().get()))
                               .toList();
        for (var entry : oldestFirst) {
            if (cache.size() <= maxElementsInCache) {
                break;
            }
            cache.remove(entry.getKey(), entry.getValue());
        }
    }
}
