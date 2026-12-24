package pl.signalbus.event;

import java.util.UUID;

public record DeviceUpdateEvent(
        UUID id
) {
}
