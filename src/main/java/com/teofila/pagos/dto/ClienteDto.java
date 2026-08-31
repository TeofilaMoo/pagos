package com.teofila.pagos.dto;

import com.teofila.pagos.util.ErrorMessages;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Schema(description = "Modelo para recibir los datos de registro de un cliente")
@Getter
public class ClienteDto {
    @NotBlank(message = ErrorMessages.NOMBRE_OBLIGATORIO)
    private String nombre;

    @NotBlank(message = ErrorMessages.APELLIDO_PATERNO_OBLIGATORIO)
    private String apellidoPaterno;

    @NotBlank(message = ErrorMessages.APELLIDO_MATERNO_OBLIGATORIO)
    private String apellidoMaterno;

    @NotBlank(message = ErrorMessages.TELEFONO_OBLIGATORIO)
    private String telefono;

    @NotBlank(message = ErrorMessages.CORREO_OBLIGATORIO)
    @Email(message = ErrorMessages.CORREO_FORMATO)
    private String correo;
}
