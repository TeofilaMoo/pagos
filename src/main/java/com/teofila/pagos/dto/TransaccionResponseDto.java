package com.teofila.pagos.dto;

import com.teofila.pagos.entity.Transaccion;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Schema(description = "Modelo de salida para modificación del estatus.")
@Getter
public class TransaccionResponseDto {
    private String numeroTransaccion;
    private String estatus;
    private boolean notificado;

    public TransaccionResponseDto(Transaccion  transaccion, boolean notificado) {
        this.numeroTransaccion = transaccion.getNumeroTransaccion();
        this.estatus = transaccion.getEstatusTransaccion().getDescripcion().name();
        this.notificado = notificado;
    }
}
