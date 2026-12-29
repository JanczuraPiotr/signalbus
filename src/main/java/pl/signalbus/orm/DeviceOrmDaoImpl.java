package pl.signalbus.orm;

import org.jooq.DSLContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;
import pl.signalbus.dao.DeviceDaoImpl;
import pl.signalbus.event.DeviceDeleteEvent;
import pl.signalbus.event.DeviceInsertEvent;
import pl.signalbus.event.DeviceUpdateEvent;
import pl.signalbus.model.Device;

import java.util.UUID;

@Repository
public class DeviceOrmDaoImpl extends DeviceDaoImpl {

    private final ApplicationEventPublisher eventPublisher;

    public DeviceOrmDaoImpl(DSLContext dsl, ApplicationEventPublisher eventPublisher) {
        super(dsl);
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Device insert(UUID consoleId, String name, String description) {
        Device device = super.insert(consoleId, name, description);
        if (device != null) {
            eventPublisher.publishEvent(new DeviceInsertEvent(device));
        }
        return device;
    }

    @Override
    public Device update(UUID id, String name, String description) {
        Device device = super.update(id, name, description);
        if (device != null) {
            eventPublisher.publishEvent(new DeviceUpdateEvent(device));
        }
        return device;
    }

    @Override
    public Device delete(UUID id) {
        var device = super.delete(id);
        if(device != null) {
            eventPublisher.publishEvent(new DeviceDeleteEvent(device));
        }
        return device;
    }
}
