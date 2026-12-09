package pl.signalbus.model;

import java.time.Instant;
import java.util.UUID;

public record VariableRecord(
        long id,
        VariableType type,
        String name,
        String description,
        UUID deviceId,
        Instant usedAt
) {
}
