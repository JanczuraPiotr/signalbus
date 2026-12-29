package pl.signalbus.security;

import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.LogoutSuccessEvent;
import org.springframework.stereotype.Component;
import pl.signalbus.event.ConsoleLogoutEvent;

import java.util.UUID;

@Component
public class ConsoleLogoutListener {

    @EventListener
    public ConsoleLogoutEvent onLogout(LogoutSuccessEvent event) {
        var authentication = event.getAuthentication();
        if (authentication.getAuthorities().stream()
                .noneMatch(authority -> UserRole.ROLE_CONSOLE.equals(authority.getAuthority()))) {
            return null;
        }
        return new ConsoleLogoutEvent(UUID.fromString(authentication.getName()));
    }
}
