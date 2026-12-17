package pl.signalbus.config;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.server.ErrorEvent;
import com.vaadin.flow.server.ErrorHandler;
import com.vaadin.flow.server.ServiceInitEvent;
import com.vaadin.flow.server.VaadinServiceInitListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class VaadinGlobalErrorHandler implements VaadinServiceInitListener, ErrorHandler {

    private static final Logger log = LoggerFactory.getLogger(VaadinGlobalErrorHandler.class);

    private final ExceptionMessageResolver messageResolver;

    public VaadinGlobalErrorHandler(ExceptionMessageResolver messageResolver) {
        this.messageResolver = messageResolver;
    }

    @Override
    public void serviceInit(ServiceInitEvent event) {
        event.getSource().addSessionInitListener(sessionEvent ->
                                                         sessionEvent.getSession().setErrorHandler(this)
        );
    }

    @Override
    public void error(ErrorEvent event) {
        Throwable throwable = event.getThrowable();
        String userMessage = messageResolver.resolveMessage(throwable);

        log.error(Msg.get("e.gui.global", userMessage), throwable);

        UI currentUi = UI.getCurrent();
        if (currentUi != null) {
            currentUi.access(() -> {
                Notification notification = Notification.show(userMessage, 5000, Notification.Position.TOP_END);
                notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
            });
        }
    }
}