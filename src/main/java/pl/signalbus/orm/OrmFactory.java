package pl.signalbus.orm;

import org.springframework.stereotype.Component;
import pl.signalbus.model.Console;
import pl.signalbus.model.Device;
import pl.signalbus.model.Variable;

import java.util.List;
import java.util.UUID;

@Component
public class OrmFactory {
    private final OrmContext ormContext;

    public OrmFactory(OrmContext ormContext) {
        this.ormContext = ormContext;
    }

    public ConsoleOrm console(Console console) {
        return new ConsoleOrm(console, ormContext);
    }

    public ConsoleOrm console(UUID consoleId) {
        return new ConsoleOrm(ormContext.console(consoleId), ormContext);
    }

    public DeviceOrm device(Device device) {
        return new DeviceOrm(device, ormContext);
    }

    public DeviceOrm device(UUID deviceId) {
        return new DeviceOrm(ormContext.device(deviceId), ormContext);
    }

    public VariableOrm variable(Variable variable) {
        return new VariableOrm(variable, ormContext);
    }

    public VariableOrm variable(long variableId) {
        return new VariableOrm(ormContext.variable(variableId), ormContext);
    }

    public List<VariableOrm> variableAvailableForConsole(UUID consoleId) {
        List<Variable> variables = ormContext.magistralaDao().findAvailableVariables(consoleId);
        return variables.stream().map(v -> new VariableOrm(v, ormContext)).toList();
    }

}
