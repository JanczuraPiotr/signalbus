package pl.signalbus.orm;

import org.springframework.stereotype.Component;
import pl.signalbus.dao.ConsoleDao;
import pl.signalbus.dao.DeviceDao;
import pl.signalbus.dao.MagistralaDao;
import pl.signalbus.dao.VariableDao;

@Component
public record OrmContext(
        ConsoleDao console,
        DeviceDao devices,
        VariableDao variables,
        MagistralaDao magistrale
) {
}
