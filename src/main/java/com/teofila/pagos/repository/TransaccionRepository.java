package com.teofila.pagos.repository;

import com.teofila.pagos.entity.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {

    Transaccion findByNumeroTransaccion(String numeroTransaccion);

    List<Transaccion> findByClienteOrigen_NumeroCliente(String numeroCliente);

    List<Transaccion> findByClienteDestino_NumeroCliente(String numeroCliente);
}