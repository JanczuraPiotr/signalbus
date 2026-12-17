package pl.signalbus.exception;

import org.springframework.http.HttpStatus;
import pl.signalbus.config.Msg;

import java.util.UUID;

public class MagistralaNotFoundException extends BusinessException {
    public MagistralaNotFoundException(UUID magistralaId) {
        super(HttpStatus.NOT_FOUND, Msg.get("magistrala.e.none", magistralaId) );
    }
}
