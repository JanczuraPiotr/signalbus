package pl.signalbus.event;

import pl.signalbus.model.Device;


public record DeviceDeleteEvent(
        Device device
) {
}
