package com.teofila.pagos.exception;

public class TransaccionNotFoundException extends RuntimeException {
    public TransaccionNotFoundException(String message) {
        super(message);
    }
}
