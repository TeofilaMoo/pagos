package com.teofila.pagos.entity;

import com.teofila.pagos.entity.enums.EstatusTransaccionEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "estatus_transaccion")
public class Estatus{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEstatus;

    @Setter
    @Getter
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstatusTransaccionEnum descripcion;

    @Column(nullable = false, columnDefinition = "BIT DEFAULT 1")
    private Boolean activo;
}