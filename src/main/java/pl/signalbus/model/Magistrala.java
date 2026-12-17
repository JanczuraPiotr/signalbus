package pl.signalbus.model;

import java.util.UUID;

public record Magistrala(
        long id,
        String name,
        String description,
        UUID consoleId
) {
}
