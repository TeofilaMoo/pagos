package com.teofila.pagos.facade;

import com.teofila.pagos.dto.TransaccionResponseDto;
import com.teofila.pagos.entity.Transaccion;
import com.teofila.pagos.repository.TransaccionRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransaccionFacade {
    private final TransaccionRepository repository;

    public TransaccionFacade(TransaccionRepository repository) {
        this.repository = repository;
    }

    public Transaccion guardar(Transaccion transaccion) {
        return repository.save(transaccion);
    }

    public Transaccion buscarPorNumero(String numeroTransaccion) {
        return repository.findByNumeroTransaccion(numeroTransaccion);
    }

    public List<Transaccion> buscarPorClienteOrigen(String numeroCliente) {
        return repository.findByClienteOrigen_NumeroCliente(numeroCliente);
    }

    public List<Transaccion> buscarPorClienteDestino(String numeroCliente) {
        return repository.findByClienteDestino_NumeroCliente(numeroCliente);
    }

    public String obtenerEstatus(String numeroTransaccion) {
        Transaccion transaccion = buscarPorNumero(numeroTransaccion);
        return transaccion.getEstatusTransaccion().getDescripcion().name();
    }

}
