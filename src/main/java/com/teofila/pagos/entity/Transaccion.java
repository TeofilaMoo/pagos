package com.teofila.pagos.entity;

import com.teofila.pagos.dto.TransaccionDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "transaccion",
        indexes = {
                @Index(name = "idx_numero_transaccion", columnList = "numeroTransaccion", unique = true),
                @Index(name = "idx_cliente_origen", columnList = "cliente_origen"),
                @Index(name = "idx_cliente_destino", columnList = "cliente_destino"),
                @Index(name = "idx_estatus_transaccion", columnList = "id_estatus")
        }
)
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTransaccion;

    @Setter
    @Getter
    @Column(nullable = false, unique = true)
    private String numeroTransaccion;   // folio único de la transacción

    @Column(nullable = false)
    private String concepto;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal monto;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @ManyToOne
    @JoinColumn(name = "cliente_origen", referencedColumnName = "numeroCliente")
    private Cliente clienteOrigen;

    @ManyToOne
    @JoinColumn(name = "cliente_destino", referencedColumnName = "numeroCliente")
    private Cliente clienteDestino;

    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "id_estatus")
    private Estatus estatusTransaccion;

    @CreationTimestamp
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    private LocalDateTime fechaActualizacion;

    public Transaccion(TransaccionDto dto, Cliente origen, Cliente destino,
                       String numeroTransaccion, LocalDateTime ahora,
                       Estatus estatusTransaccion) {

        this.numeroTransaccion = numeroTransaccion;
        this.concepto = dto.getConcepto();
        this.monto = dto.getMonto();
        this.fecha = ahora;
        this.clienteOrigen = origen;
        this.clienteDestino = destino;
        this.estatusTransaccion = estatusTransaccion;
        this.fechaCreacion = ahora;
        this.fechaActualizacion = LocalDateTime.of(1900, 1, 1, 0, 0);
    }
}