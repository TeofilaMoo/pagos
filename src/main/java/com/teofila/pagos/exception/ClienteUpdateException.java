package com.teofila.pagos.exception;

public class ClienteUpdateException extends RuntimeException {
    public ClienteUpdateException(String message) {
        super(message);
    }

    public ClienteUpdateException(String message, Throwable cause) {
        super(message, cause);
    }
}
