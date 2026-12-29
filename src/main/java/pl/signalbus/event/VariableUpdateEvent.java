package pl.signalbus.event;

import pl.signalbus.model.Variable;

public record VariableUpdateEvent(
        Variable variable
) {
}
