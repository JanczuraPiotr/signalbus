package pl.signalbus.dao;

import org.jooq.DSLContext;
import org.jooq.Records;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;
import pl.signalbus.event.DeviceUpdateEvent;
import pl.signalbus.event.DeviceDeleteEvent;
import pl.signalbus.model.Device;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DeviceDaoImpl implements DeviceDao {

    private final DSLContext dsl;
    private final ApplicationEventPublisher eventPublisher;

    public DeviceDaoImpl(DSLContext dsl, ApplicationEventPublisher eventPublisher) {
        this.dsl = dsl;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Optional<Device> get(UUID id) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID, USED_AT)
                  .from(TABLE)
                  .where(ID.eq(id))
                  .fetchOptional(Records.mapping(Device::new));
    }

    @Override
    public List<Device> findAll(UUID consoleId) {
        return dsl.select(ID, NAME, DESCRIPTION, CONSOLE_ID, USED_AT)
                  .from(TABLE)
                  .where(CONSOLE_ID.eq(consoleId))
                  .orderBy(NAME, ID)
                  .fetch(record -> new Device(record.get(ID),
                                              record.get(NAME),
                                              record.get(DESCRIPTION),
                                              record.get(CONSOLE_ID),
                                              record.get(USED_AT))
                  );
    }

    @Override
    public void insert(UUID consoleId, String name, String description) {
        dsl.insertInto(TABLE, NAME, DESCRIPTION, CONSOLE_ID)
           .values(name, description, consoleId)
           .execute();
    }

    @Override
    public boolean update(UUID consoleId, UUID id, String name, String description) {
        var r = dsl.update(TABLE)
                  .set(NAME, name)
                  .set(DESCRIPTION, description)
                  .where(ID.eq(id))
                  .and(CONSOLE_ID.eq(consoleId))
                  .execute() == 1;
        if (r) {
            eventPublisher.publishEvent(new DeviceUpdateEvent(id));
        }
        return r;
    }

    @Override
    public boolean delete(UUID consoleId, UUID id) {
        var r = dsl.deleteFrom(TABLE)
                  .where(ID.eq(id))
                  .and(CONSOLE_ID.eq(consoleId))
                  .execute() == 1;
        if(r) {
            eventPublisher.publishEvent(new DeviceDeleteEvent(id));
        }
        return r;
    }
}
