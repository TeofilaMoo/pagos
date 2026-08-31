package com.teofila.pagos.util;

public final class Sanitizer {
    public static final String NUMERO_CLIENTE = "\\d{8}";
    public static final String NUMERO_TRANSACCION = "^\\d{8}-\\d{6}-\\d{8}$";

    private Sanitizer() {
    }
}