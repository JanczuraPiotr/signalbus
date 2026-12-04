package pl.signalbus.model;

import java.util.UUID;

public record MagistralaVariable(long id, String name, String deviceName, UUID deviceId) {
    public String label() {
        return deviceName + " (" + deviceId + ") — " + name + " (" + id + ")";
    }
}
