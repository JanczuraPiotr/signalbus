package pl.signalbus.model;

import java.util.UUID;

public record Variable(long id,
                       VariableType type,
                       String name,
                       String description,
                       UUID deviceId) {
}
