package pl.signalbus.exception;

import org.springframework.http.HttpStatus;
import pl.signalbus.config.Msg;

import java.util.UUID;

public class DeviceNotFoundException extends BusinessException {
    public DeviceNotFoundException(UUID deviceId) {
        super(HttpStatus.NOT_FOUND, Msg.get("device.e.none", deviceId) );
    }
}
