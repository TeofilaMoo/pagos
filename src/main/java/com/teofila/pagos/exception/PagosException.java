package com.teofila.pagos.exception;

public class PagosException extends RuntimeException {

    public PagosException(String message) {
        super(message);
    }

    public PagosException(String message, Throwable cause) {
        super(message, cause);
    }
}
