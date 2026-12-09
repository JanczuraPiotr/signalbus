package pl.signalbus.model;

import java.util.UUID;

public record MagistralaRecord(
        long id,
        String name,
        String description,
        UUID consoleId
) {
}
