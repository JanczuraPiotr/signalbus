package pl.signalbus.config;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;
import pl.signalbus.exception.BusinessException;

@Component
public class ExceptionMessageResolver {

    public String resolveMessage(Throwable throwable) {
        Throwable rootCause = findRootCause(throwable);

        if (rootCause instanceof BusinessException ex) {
            return ex.getMessage();
        }
        if (rootCause instanceof IllegalArgumentException ex) {
            return ex.getMessage() != null ? ex.getMessage() : Msg.get("e.i.illegal");
        }
        if (rootCause instanceof DataIntegrityViolationException) {
            return Msg.get("e.db.integrity");
        }

        return Msg.get("e.sys");
    }


    public Throwable findRootCause(Throwable throwable) {
        if (throwable == null) {
            return null;
        }
        Throwable cause = throwable;
        while (cause.getCause() != null && cause.getCause() != cause) {
            cause = cause.getCause();
        }
        return cause;
    }
}