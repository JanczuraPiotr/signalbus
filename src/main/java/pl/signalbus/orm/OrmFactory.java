package pl.signalbus.orm;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import pl.signalbus.event.ConsoleLogoutEvent;

import java.util.UUID;

@Component
public class OrmFactory {

    private final OrmContext ormContext;

    public OrmFactory(OrmContext ormContext) {
        this.ormContext = ormContext;
    }

    public ConsoleOrm console(UUID consoleId) {
        return ormContext.console(consoleId);
    }

    @EventListener
    public void onConsoleLogout(ConsoleLogoutEvent event) {
        ormContext.invalidateConsole(event.id());
    }

}
