package pl.signalbus.orm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import pl.signalbus.dao.ConsoleDao;
import pl.signalbus.dao.DeviceDao;
import pl.signalbus.dao.MagistralaDao;
import pl.signalbus.dao.VariableDao;
import pl.signalbus.event.DeviceDeleteEvent;
import pl.signalbus.event.DeviceUpdateEvent;
import pl.signalbus.event.MagistralaDeleteEvent;
import pl.signalbus.event.MagistralaUpdateEvent;
import pl.signalbus.event.VariableDeleteEvent;
import pl.signalbus.event.VariableUpdateEvent;
import pl.signalbus.exception.RecordNotFoundException;
import pl.signalbus.model.Console;
import pl.signalbus.model.Device;
import pl.signalbus.model.Magistrala;
import pl.signalbus.model.Variable;

import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Component
public class OrmContext {
    private record CacheEntry<T>(T value, Instant cachedAt) { }

    private static final String CACHE_TTL_SECONDS = "${signalbus.orm.cache-ttl-sec:3600}";
    private static final String MAX_ELEMENTS_IN_CACHE = "${signalbus.orm.max-elements-in-cache:1000}";

    private final Duration cacheTtl;
    private final int maxElementsInCache;

    private final ConsoleDao consoleDao;
    private final DeviceDao deviceDao;
    private final VariableDao variableDao;
    private final MagistralaDao magistralaDao;

    private final Map<UUID, CacheEntry<Console>> consoleMap = new ConcurrentHashMap<>();
    private final Map<UUID, CacheEntry<Device>> deviceMap = new ConcurrentHashMap<>();
    private final Map<Long, CacheEntry<Variable>> variableMap = new ConcurrentHashMap<>();
    private final Map<Long, CacheEntry<Magistrala>> magistralaMap = new ConcurrentHashMap<>();

    public OrmContext(ConsoleDao console,
                      DeviceDao deviceDao,
                      VariableDao variableDao,
                      MagistralaDao magistralaDao,
                      @Value(CACHE_TTL_SECONDS) long cacheTtlSec,
                      @Value(MAX_ELEMENTS_IN_CACHE) int maxElementsInCache) {
        this.cacheTtl = Duration.ofSeconds(cacheTtlSec);
        this.consoleDao = console;
        this.deviceDao = deviceDao;
        this.variableDao = variableDao;
        this.magistralaDao = magistralaDao;
        this.maxElementsInCache = maxElementsInCache;
    }

    @Scheduled(fixedRateString = CACHE_TTL_SECONDS, timeUnit = TimeUnit.SECONDS)
    public void removeExpiredEntries() {
        Instant cutoff = Instant.now().minus(cacheTtl);
        consoleMap.values().removeIf(entry -> entry.cachedAt().isBefore(cutoff));
        deviceMap.values().removeIf(entry -> entry.cachedAt().isBefore(cutoff));
        variableMap.values().removeIf(entry -> entry.cachedAt().isBefore(cutoff));
        magistralaMap.values().removeIf(entry -> entry.cachedAt().isBefore(cutoff));
    }

    @Scheduled(fixedRate = 1, timeUnit = TimeUnit.MINUTES)
    public void removeExcessEntries() {
        trimCache(consoleMap);
        trimCache(deviceMap);
        trimCache(variableMap);
        trimCache(magistralaMap);
    }

    @EventListener
    public void onDeviceUpdate(DeviceUpdateEvent event) {
        deviceMap.remove(event.id());
    }

    @EventListener
    public void onDeviceDelete(DeviceDeleteEvent event) {
        deviceMap.remove(event.id());
    }

    @EventListener
    public void onVariableUpdate(VariableUpdateEvent event) {
        variableMap.remove(event.id());
    }

    @EventListener
    public void onVariableDelete(VariableDeleteEvent event) {
        variableMap.remove(event.id());
    }

    @EventListener
    public void onMagistralaUpdate(MagistralaUpdateEvent event) {
        magistralaMap.remove(event.id());
    }

    @EventListener
    public void onMagistralaDelete(MagistralaDeleteEvent event) {
        magistralaMap.remove(event.id());
    }

    public ConsoleDao consoleDao() {
        return consoleDao;
    }

    public Console console(UUID id) {
        var cached = consoleMap.get(id);
        if (cached != null) {
            return cached.value;
        }

        Console loaded = consoleDao.get(id)
                                   .orElseThrow(() -> new RecordNotFoundException("console", id));
        consoleMap.put(id, new CacheEntry<>(loaded, Instant.now()));

        return loaded;
    }

    public DeviceDao deviceDao() {
        return deviceDao;
    }

    public Device device(UUID id) {
        var cached = deviceMap.get(id);
        if (cached != null) {
            return cached.value;
        }

        Device loaded = deviceDao.get(id)
                                 .orElseThrow(() -> new RecordNotFoundException("device", id));
        deviceMap.put(id, new CacheEntry<>(loaded, Instant.now()));

        return loaded;
    }

    public VariableDao variableDao() {
        return variableDao;
    }

    public Variable variable(long id) {
        var cached = variableMap.get(id);
        if (cached != null) {
            return cached.value;
        }

        Variable loaded = variableDao.get(id)
                                     .orElseThrow(() -> new RecordNotFoundException("variable", id));
        variableMap.put(id, new CacheEntry<>(loaded, Instant.now()));

        return loaded;
    }

    public MagistralaDao magistralaDao() {
        return magistralaDao;
    }

    public Magistrala magistrala(long id) {
        var cached = magistralaMap.get(id);
        if (cached != null) {
            return cached.value;
        }

        Magistrala loaded = magistralaDao.get(id)
                                         .orElseThrow(() -> new RecordNotFoundException("magistrala", id));
        magistralaMap.put(id, new CacheEntry<>(loaded, Instant.now()) );

        return loaded;
    }


    private <K, T> void trimCache(Map<K, CacheEntry<T>> cache) {
        if (cache.size() <= maxElementsInCache) {
            return;
        }

        var oldestFirst = cache.entrySet().stream()
                               .sorted(Comparator.comparing(entry -> entry.getValue().cachedAt()))
                               .toList();
        for (var entry : oldestFirst) {
            if (cache.size() <= maxElementsInCache) {
                break;
            }
            cache.remove(entry.getKey(), entry.getValue());
        }
    }
}
