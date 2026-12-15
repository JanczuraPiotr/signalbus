package pl.signalbus.model;

import java.time.Instant;
import java.util.UUID;

public record Variable(
        long id,
        VariableType type,
        String name,
        String description,
        UUID deviceId,
        Instant usedAt
) {
}
