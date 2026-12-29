package pl.signalbus.event;

import pl.signalbus.model.Variable;

public record VariableInsertEvent(
        Variable variable
) {
}
