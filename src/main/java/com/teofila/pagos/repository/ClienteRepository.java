package com.teofila.pagos.repository;

import com.teofila.pagos.entity.Cliente;
import com.teofila.pagos.entity.Estatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findTopByOrderByNumeroClienteDesc();

    Optional<Cliente> findByNumeroCliente(String numeroCliente);

}
