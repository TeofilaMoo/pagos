package com.teofila.pagos.service;

import com.teofila.pagos.dto.ClienteDto;
import com.teofila.pagos.dto.ClienteResponseDto;
import com.teofila.pagos.entity.Cliente;
import com.teofila.pagos.exception.ClienteNotFoundException;
import com.teofila.pagos.exception.ClienteUpdateException;
import com.teofila.pagos.facade.ClienteFacade;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Slf4j
@Service
public class ClientesService {
    private final ClienteFacade facade;

    public ClientesService(ClienteFacade facade) {
        this.facade = facade;
    }

    public ClienteResponseDto alta(ClienteDto dto) {
        String ultimoRegistro = facade.buscarUltimoNumero();
        String nuevoNumeroCliente;
        if (!Strings.isEmpty(ultimoRegistro)) {
            int ultimoNumero = Integer.parseInt(ultimoRegistro);
            nuevoNumeroCliente = String.format("%08d", ultimoNumero + 1);
        } else {
            nuevoNumeroCliente = "00000001";
        }

        try {
            Cliente cliente = new Cliente(dto, nuevoNumeroCliente);
            return new ClienteResponseDto(facade.guardarCliente(cliente));
        } catch (Exception e) {
            log.error("Error al modificar: {}", e.getMessage(), e);
            throw new ClienteUpdateException("Ocurrió un error al dar de alta el cliente.");
        }
    }

    public Page<ClienteResponseDto> listarClientes(Pageable pageable) {
        Page<Cliente> clientes = facade.listarClientes(pageable);
        return clientes.map(ClienteResponseDto::new);
    }

    public Cliente buscarPorNumero(String numeroCliente) {
        return facade.buscarPorNumero(numeroCliente);
    }

    public ClienteResponseDto modificar(String numeroCliente, @Valid ClienteDto dto) {
        Cliente cliente = facade.buscarPorNumero(numeroCliente);
        if (Objects.isNull(cliente)) {
            throw new ClienteNotFoundException("Cliente no encontrado");
        }
        try {
            cliente.setNombre(dto.getNombre());
            cliente.setApellidoPaterno(dto.getApellidoPaterno());
            cliente.setApellidoMaterno(dto.getApellidoMaterno());
            cliente.setTelefono(dto.getTelefono());
            cliente.setCorreo(dto.getCorreo());

            return new ClienteResponseDto(facade.guardarCliente(cliente));

        } catch (Exception e) {
            log.error("Error al modificar: {}", e.getMessage(), e);
            throw new ClienteUpdateException("No se pudo actualizar el cliente " + numeroCliente, e);
        }
    }

    public String cambiarEstado(String numeroCliente, boolean activo) {
        Cliente cliente = facade.buscarPorNumero(numeroCliente);
        if (Objects.isNull(cliente)) {
            log.error("No se encontro cliente");
            throw new ClienteNotFoundException("Cliente no encontrado");
        }

        cliente.setActivo(activo);
        facade.guardarCliente(cliente);

        return activo ? "Cliente reactivado exitosamente"
                : "Cliente dado de baja exitosamente";
    }
}
