package pl.signalbus.event;

import pl.signalbus.model.Device;

import java.util.UUID;

public record DeviceInsertEvent(
        Device device
) {
}
