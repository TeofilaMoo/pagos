package com.teofila.pagos.repository;

import com.teofila.pagos.entity.Estatus;
import com.teofila.pagos.entity.enums.EstatusTransaccionEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface EstatusRepository extends JpaRepository<Estatus, Long> {
    Optional<Estatus> findByDescripcion(EstatusTransaccionEnum pendiente);
}
