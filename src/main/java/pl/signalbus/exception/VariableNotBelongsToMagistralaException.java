package pl.signalbus.exception;

import org.springframework.http.HttpStatus;
import pl.signalbus.config.Msg;

import java.util.UUID;

public class VariableNotBelongsToMagistralaException extends BusinessException {
    public VariableNotBelongsToMagistralaException(UUID variableId, UUID magistralaId) {
        super(HttpStatus.UNPROCESSABLE_CONTENT, Msg.get("magistrala.variable.e.none", variableId, magistralaId));
    }
}