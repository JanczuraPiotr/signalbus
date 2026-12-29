package pl.signalbus.orm;

import pl.signalbus.model.Device;

import java.time.Instant;
import java.util.UUID;

public class DeviceOrm extends ModelOrm {
    private final Device device;
    private final ConsoleOrm consoleOrm;

    DeviceOrm(Device device, ConsoleOrm consoleOrm) {
        this.device = device;
        this.consoleOrm = consoleOrm;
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

    ConsoleOrm console() {
        return consoleOrm;
    }

    Instant usedAt() {
        return device.usedAt();
    }

    @Override
    void invalidate() {
    }
}
