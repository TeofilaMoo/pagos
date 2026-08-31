package com.teofila.pagos.facade;

import com.teofila.pagos.entity.Cliente;
import com.teofila.pagos.exception.ClienteNotFoundException;
import com.teofila.pagos.repository.ClienteRepository;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;


@Component
public class ClienteFacade {
    private final ClienteRepository clienteRepository;

    public ClienteFacade(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public String buscarUltimoNumero() {
        Cliente ultimo = buscarUltimoCliente();
        return (ultimo != null) ? ultimo.getNumeroCliente() : Strings.EMPTY;
    }

    public Cliente buscarUltimoCliente() {
        return clienteRepository.findTopByOrderByNumeroClienteDesc().orElse(null);
    }

    public Cliente guardarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente buscarPorNumero(String numeroCliente) {
        return clienteRepository.findByNumeroCliente(numeroCliente)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente no encontrado"));
    }

    public Page<Cliente> listarClientes(Pageable pageable) {
        return clienteRepository.findAll(pageable);
    }

}
