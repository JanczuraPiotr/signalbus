package pl.signalbus.orm;


import pl.signalbus.model.Console;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class ConsoleOrm extends ModelOrm {

    private final Console console;

    private List<UUID> deviceOrm = null;
    private List<Long> magistralaOrm = null;

    ConsoleOrm(Console console) {
        this.console = console;
    }

    UUID id() {
        return console.id();
    }

    Instant createdAt() {
        return console.createdAt();
    }

    Instant lastLogin() {
        return console.lastLogin();
    }

    List<UUID> deviceList() {
        if (deviceOrm == null) {
            deviceOrm = ormContext().deviceForConsole(this);
        }
        return deviceOrm;
    }

    DeviceOrm device(UUID id) {
        if (!deviceList().contains(id)) {
            return null;
        }
        var result = ormContext().device(this, id);
        if (result == null) {
            deviceOrm = ormContext().deviceForConsole(this);
            result = ormContext().device(this, id);
        }
        return result;
    }

    List<Long> magistrala() {
        if (magistralaOrm == null) {
            magistralaOrm = ormContext().magistralaForConsole(this);
        }
        return magistralaOrm;
    }

    MagistralaOrm magistrala(Long id) {
        if (!magistrala().contains(id)) {
            return null;
        }
        var result = ormContext().magistrala(this, id);
        if (result == null) {
            magistralaOrm = ormContext().magistralaForConsole(this);
            result = ormContext().magistrala(this, id);
        }
        return result;
    }

    @Override
    public void invalidate() {

    }
}
