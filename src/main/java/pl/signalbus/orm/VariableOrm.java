package pl.signalbus.orm;

import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

import java.time.Instant;

public class VariableOrm extends ModelOrm {

    private final Variable variable;
    private final DeviceOrm deviceOrm;

    VariableOrm(Variable variable, DeviceOrm deviceOrm) {
        this.variable = variable;
        this.deviceOrm = deviceOrm;
    }

    long id() {
        return variable.id();
    }

    VariableType type() {
        return variable.type();
    }

    VariableDirection direction() {
        return variable.direction();
    }

    String name() {
        return variable.name();
    }

    String description() {
        return variable.description();
    }

    DeviceOrm device() {
        return deviceOrm;
    }

    Instant usedAt() {
        return variable.usedAt();
    }

    @Override
    void invalidate() {
    }
}
