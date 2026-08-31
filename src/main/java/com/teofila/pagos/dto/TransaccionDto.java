package com.teofila.pagos.dto;

import com.teofila.pagos.util.ErrorMessages;
import com.teofila.pagos.util.Sanitizer;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Schema(description = "Modelo de entrada para las transacciones")
@Getter
@Setter
public class TransaccionDto {
    @NotBlank(message = ErrorMessages.CONCEPTO_OBLIGATORIO)
    private String concepto;

    @NotNull(message = ErrorMessages.MONTO_OBLIGATORIO)
    @DecimalMin(value = "0.01", message = ErrorMessages.MONTO_MINIMO)
    private BigDecimal monto;

    @NotBlank(message = ErrorMessages.CLIENTE_OBLIGATORIO)
    @Pattern(regexp = Sanitizer.NUMERO_CLIENTE, message = ErrorMessages.CLIENTE_FORMATO)
    private String clienteOrigen;

    @NotBlank(message = ErrorMessages.CLIENTE_OBLIGATORIO)
    @Pattern(regexp = Sanitizer.NUMERO_CLIENTE, message = ErrorMessages.CLIENTE_FORMATO)
    private String clienteDestino;

    @Pattern(regexp = Sanitizer.NUMERO_TRANSACCION, message = ErrorMessages.TRANSACCION_FORMATO)
    private String numeroTransaccion;
}
