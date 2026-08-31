package com.teofila.pagos.dto;

import com.teofila.pagos.entity.Cliente;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Schema(description = "Modelo de salida para los datos de un cliente")
@Setter
@Getter
public class ClienteResponseDto {
    private String numeroCliente;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String correo;
    private boolean activo;

    public ClienteResponseDto(Cliente cliente) {
        this.numeroCliente = cliente.getNumeroCliente();
        this.nombre = cliente.getNombre();
        this.apellidoPaterno = cliente.getApellidoPaterno();
        this.apellidoMaterno = cliente.getApellidoMaterno();
        this.correo = cliente.getCorreo();
        this.activo = cliente.getActivo();
    }
}
