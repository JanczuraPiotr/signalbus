package pl.signalbus.model;

import java.util.UUID;

public record Device(UUID id, String name, String description, UUID consoleId) {
}
