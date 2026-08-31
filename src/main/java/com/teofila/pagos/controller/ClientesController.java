package com.teofila.pagos.controller;

import com.teofila.pagos.dto.ClienteDto;
import com.teofila.pagos.dto.ClienteResponseDto;
import com.teofila.pagos.exception.ClienteFormatoInvalidoException;
import com.teofila.pagos.service.ClientesService;
import com.teofila.pagos.util.ErrorMessages;
import com.teofila.pagos.util.Sanitizer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Clientes", description = "Endpoints para la administración y búsqueda de clientes")
@RestController
@RequestMapping("/api/clientes")
@Validated
public class ClientesController {
    private final ClientesService clientesService;

    public ClientesController(ClientesService clientesService) {
        this.clientesService = clientesService;
    }

    @Operation(
            summary = "Da de alta cliente.",
            description = "Permite registrar un cliente."
    )
    @ApiResponse(responseCode = "200", description = "Cliente guardado con éxito")
    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ClienteResponseDto alta(@Valid @RequestBody ClienteDto dto) {
        return clientesService.alta(dto);
    }

    @Operation(
            summary = "Lista 20 clientes por página.",
            description = "Prmite visualizar los datos de 20 clientes."
    )
    @ApiResponse(responseCode = "200", description = "")
    @GetMapping
    public Page<ClienteResponseDto > listar(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return clientesService.listarClientes(pageable);
    }

    @Operation(
            summary = "Buscar cliente por número comercial",
            description = "Permite obtener toda la información de un cliente utilizando su identificador comercial de 8 dígitos."
    )
    @ApiResponse(responseCode = "200", description = "Cliente encontrado con éxito")
    @ApiResponse(responseCode = "404", description = "El número comercial no pertenece a ningún cliente")
    @GetMapping(value = "/{numeroCliente}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ClienteResponseDto  buscarPorNumero(@PathVariable String numeroCliente) {
        if (!numeroCliente.matches(Sanitizer.NUMERO_CLIENTE)) {
            throw new ClienteFormatoInvalidoException(ErrorMessages.CLIENTE_FORMATO);
        }
        return new ClienteResponseDto(clientesService.buscarPorNumero(numeroCliente));
    }

    @Operation(
            summary = "Actualiza cliente por número comercial",
            description = "Permite actualizar toda la información de un cliente por su identificador comercial."
    )
    @ApiResponse(responseCode = "200", description = "Cliente actualizado con éxito")
    @ApiResponse(responseCode = "404", description = "El número comercial no pertenece a ningún cliente")
    @PutMapping(value = "/{numeroCliente}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ClienteResponseDto  modificar(@PathVariable String numeroCliente,
                              @Valid @RequestBody ClienteDto dto) {
        if (!numeroCliente.matches(Sanitizer.NUMERO_CLIENTE)) {
            throw new ClienteFormatoInvalidoException(ErrorMessages.CLIENTE_FORMATO);
        }
        return clientesService.modificar(numeroCliente, dto);
    }

    @Operation(
            summary = "Cambia el estatus de un cliente",
            description = "Permite activa o desactivar un cliente a partir de su identificador comercial."
    )
    @ApiResponse(responseCode = "200", description = "Estado del cliente cambiado")
    @ApiResponse(responseCode = "404", description = "El número comercial no pertenece a ningún cliente")
    @PatchMapping("/{numeroCliente}/estado")
    public String cambiarEstado(@PathVariable String numeroCliente,
                                @RequestParam(defaultValue = "true") boolean activo) {
        if (!numeroCliente.matches(Sanitizer.NUMERO_CLIENTE)) {
            throw new ClienteFormatoInvalidoException(ErrorMessages.CLIENTE_FORMATO);
        }
        return clientesService.cambiarEstado(numeroCliente, activo);
    }
}