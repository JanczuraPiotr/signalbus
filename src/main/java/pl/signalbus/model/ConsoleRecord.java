package pl.signalbus.model;

import java.time.Instant;
import java.util.UUID;

public record ConsoleRecord(
        UUID id,
        Instant createdAt,
        Instant lastLogin
) {
}
