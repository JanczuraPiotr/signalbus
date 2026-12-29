package pl.signalbus.orm;

import pl.signalbus.model.Magistrala;


public class MagistralaOrm extends ModelOrm {

    public final Magistrala magistrala;
    private final ConsoleOrm consoleOrm;

    public MagistralaOrm(Magistrala magistrala, ConsoleOrm consoleOrm) {
        this.magistrala = magistrala;
        this.consoleOrm = consoleOrm;
    }

    long id() {
        return magistrala.id();
    }
    String name() {
        return magistrala.name();
    }
    String description() {
        return magistrala.description();
    }

    ConsoleOrm console() {
        return consoleOrm;
    }

    void invalidate() {
    }
}
