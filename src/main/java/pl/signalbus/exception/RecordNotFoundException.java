package pl.signalbus.exception;

import org.springframework.http.HttpStatus;
import pl.signalbus.config.Msg;

import java.util.UUID;

public class RecordNotFoundException extends BusinessException {

    public RecordNotFoundException(String table, UUID id) {
        super(HttpStatus.NOT_FOUND, Msg.get("e.db.rec.none", table, id) );
    }

    public RecordNotFoundException(String table, Long id) {
        super(HttpStatus.NOT_FOUND, Msg.get("e.db.rec.none", table, id) );
    }
}
