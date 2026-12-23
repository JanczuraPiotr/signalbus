package pl.signalbus.orm;

import org.springframework.stereotype.Component;
import pl.signalbus.model.Console;
import pl.signalbus.model.Device;
import pl.signalbus.model.Variable;

@Component
public class OrmFactory {
    private final OrmContext ormContext;

    public OrmFactory(OrmContext ormContext) {
        this.ormContext = ormContext;
    }

    public VariableOrm variableOrm(Variable variable) {
        return new VariableOrm(variable, ormContext);
    }

    public DeviceOrm deviceOrm(Device device) {
        return new DeviceOrm(device, ormContext);
    }

    public ConsoleOrm consoleOrm(Console console) {
        return new ConsoleOrm(console, ormContext);
    }
}
