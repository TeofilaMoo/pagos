package com.teofila.pagos.util;

public final class ErrorMessages {

    public static final String CLIENTE_OBLIGATORIO = "El número de cliente es obligatorio.";
    public static final String CLIENTE_FORMATO = "El número de cliente debe tener entre 8";
    public static final String TRANSACCION_FORMATO = "Formato inválido. Debe ser yyyyMMdd-HHmmss-########";
    public static final String MONTO_OBLIGATORIO = "El monto es obligatorio.";
    public static final String MONTO_MINIMO = "El monto debe ser mayor a 0.";
    public static final String CONCEPTO_OBLIGATORIO = "El concepto no puede estar vacío.";
    public static final String NOMBRE_OBLIGATORIO = "El nombre del cliente es obligatorio.";
    public static final String APELLIDO_PATERNO_OBLIGATORIO = "El apellido paterno es obligatorio.";
    public static final String APELLIDO_MATERNO_OBLIGATORIO = "El apellido materno es obligatorio.";
    public static final String TELEFONO_OBLIGATORIO = "El telefono es obligatorio.";
    public static final String CORREO_OBLIGATORIO = "El correo es obligatorio.";
    public static final String CORREO_FORMATO = "El formato del correo es incorrecto.";

    private ErrorMessages() {
    }
}
