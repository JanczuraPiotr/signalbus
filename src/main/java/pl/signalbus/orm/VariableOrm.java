package pl.signalbus.orm;

import pl.signalbus.model.Variable;
import pl.signalbus.model.VariableDirection;
import pl.signalbus.model.VariableType;

import java.time.Instant;

public class VariableOrm {
    private final Variable variable;
    private final OrmContext ormContext;
    private DeviceOrm deviceOrm;

    VariableOrm(Variable variable, OrmContext ormContext) {
        this.variable = variable;
        this.ormContext = ormContext;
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
        if (deviceOrm == null) {
            deviceOrm = new DeviceOrm(ormContext.devices().device(variable.deviceId()),
                                                                  ormContext);
        }
        return deviceOrm;
    }

    Instant usedAt() {
        return variable.usedAt();
    }


}
