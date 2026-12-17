package pl.signalbus.exception;

import org.springframework.http.HttpStatus;

public abstract class BusinessException extends RuntimeException {

    private final HttpStatus status;

    protected BusinessException(HttpStatus status, String userMessage) {
        super(userMessage);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}