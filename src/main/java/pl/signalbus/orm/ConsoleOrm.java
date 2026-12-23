package pl.signalbus.orm;

import pl.signalbus.model.Console;

import java.time.Instant;
import java.util.UUID;

public class ConsoleOrm {
    private final Console console;
    private final OrmContext ormContext;

    ConsoleOrm(Console console, OrmContext ormContext) {
        this.console = console;
        this.ormContext = ormContext;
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
}
