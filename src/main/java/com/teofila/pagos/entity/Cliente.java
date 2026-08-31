package com.teofila.pagos.entity;

import com.teofila.pagos.dto.ClienteDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "cliente",
        indexes = {
                @Index(name = "idx_numero_cliente", columnList = "numeroCliente", unique = true)
        }
)
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;

    @Getter
    @Column(unique = true, nullable = false)
    private String numeroCliente;

    @Getter
    @Setter
    @Column(nullable = false)
    private String nombre;

    @Getter
    @Setter
    @Column(nullable = false)
    private String apellidoMaterno;

    @Getter
    @Setter
    @Column(nullable = false)
    private String apellidoPaterno;

    @Getter
    @Setter
    @Column(nullable = false)
    private String telefono;

    @Getter
    @Setter
    @Column(nullable = false)
    private String correo;

    @Getter
    @Setter
    @Column(nullable = false, columnDefinition = "BIT DEFAULT TRUE")
    private Boolean activo;

    public Cliente(ClienteDto dto, String numeroCliente) {
        this.numeroCliente = numeroCliente;
        this.nombre  = dto.getNombre();
        this.apellidoPaterno = dto.getApellidoPaterno();
        this.apellidoMaterno = dto.getApellidoMaterno();
        this.telefono = dto.getTelefono();
        this.correo = dto.getCorreo();
        this.activo = Boolean.TRUE;
    }

}