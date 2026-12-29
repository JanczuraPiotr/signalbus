package pl.signalbus.event;

import pl.signalbus.model.Magistrala;

public record MagistralaDeleteEvent(
        Magistrala magistrala
) {
}
