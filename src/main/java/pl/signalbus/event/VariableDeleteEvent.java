package pl.signalbus.event;

import pl.signalbus.model.Variable;

public record VariableDeleteEvent(
        Variable variable
) {
}
