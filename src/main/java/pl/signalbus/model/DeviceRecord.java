package pl.signalbus.model;

import java.time.Instant;
import java.util.UUID;

public record DeviceRecord(
        UUID id,
        String name,
        String description,
        UUID consoleId,
        Instant usedAt
) {
}
