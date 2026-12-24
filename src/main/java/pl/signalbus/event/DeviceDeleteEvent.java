package pl.signalbus.event;

import java.util.UUID;

public record DeviceDeleteEvent(
        UUID id
) {
}
