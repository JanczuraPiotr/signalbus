package pl.signalbus.orm;

import pl.signalbus.model.Console;
import pl.signalbus.model.Device;

import java.time.Instant;
import java.util.UUID;

public class DeviceOrm {
    private final Device device;
    private final OrmContext ormContext;

    DeviceOrm(Device device, OrmContext ormContext) {
        this.device = device;
        this.ormContext = ormContext;
    }

    UUID id() {
        return device.id();
    }

    String name() {
        return device.name();
    }

    String description() {
        return device.description();
    }

    Console console() {
        return ormContext.console(device.consoleId());
    }

    Instant usedAt() {
        return device.usedAt();
    }

}
