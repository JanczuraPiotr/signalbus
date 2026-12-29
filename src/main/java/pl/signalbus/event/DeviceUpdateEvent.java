package pl.signalbus.event;

import pl.signalbus.model.Device;

public record DeviceUpdateEvent(
        Device device
) {
}
