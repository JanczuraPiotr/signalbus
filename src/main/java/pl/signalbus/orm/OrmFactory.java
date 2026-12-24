package pl.signalbus.orm;

import org.springframework.stereotype.Component;
import pl.signalbus.model.Console;
import pl.signalbus.model.Device;
import pl.signalbus.model.Variable;

import java.util.UUID;

@Component
public class OrmFactory {
    private final OrmContext ormContext;

    public OrmFactory(OrmContext ormContext) {
        this.ormContext = ormContext;
    }

    public VariableOrm variableOrm(Variable variable) {
        return new VariableOrm(variable, ormContext);
    }

    public VariableOrm variableOrm(long variableId) {
        return new VariableOrm(ormContext.variable().variable(variableId), ormContext);
    }

    public DeviceOrm deviceOrm(Device device) {
        return new DeviceOrm(device, ormContext);
    }

    public DeviceOrm deviceOrm(UUID deviceId) {
        return new DeviceOrm(ormContext.device().device(deviceId), ormContext);
    }

    public ConsoleOrm consoleOrm(Console console) {
        return new ConsoleOrm(console, ormContext);
    }

    public ConsoleOrm consoleOrm(UUID consoleId) {
        return new ConsoleOrm(ormContext.console().console(consoleId), ormContext);
    }
}
