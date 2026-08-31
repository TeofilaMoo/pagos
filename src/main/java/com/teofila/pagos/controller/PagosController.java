package com.teofila.pagos.controller;

import com.teofila.pagos.dto.TransaccionDto;
import com.teofila.pagos.dto.TransaccionResponseDto;
import com.teofila.pagos.entity.Transaccion;
import com.teofila.pagos.entity.enums.EstatusTransaccionEnum;
import com.teofila.pagos.exception.ClienteFormatoInvalidoException;
import com.teofila.pagos.exception.TipoClienteInvalidoException;
import com.teofila.pagos.exception.TransaccionFormatoInvalidoException;
import com.teofila.pagos.service.PagoService;
import com.teofila.pagos.util.ErrorMessages;
import com.teofila.pagos.util.Sanitizer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Pagos", description = "Endpoints para la administración de pagos")
@RestController
@RequestMapping("/api/pagos")
public class PagosController {
    private final PagoService pagoService;

    public PagosController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @Operation(
            summary = "Lista transacciones por cliente",
            description = "Permite obtener todas las transacciones de un cliente, filtrando por origen o destino."
    )
    @ApiResponse(responseCode = "200", description = "Transacciones obtenidas con éxito")
    @ApiResponse(responseCode = "400", description = "Formato inválido en número de cliente o tipo")
    @GetMapping("/por-cliente")
    public List<Transaccion> listarPorCliente(@RequestParam String numeroCliente,
                                              @RequestParam(defaultValue = "origen") String tipo) {
        if (!numeroCliente.matches(Sanitizer.NUMERO_CLIENTE)) {
            throw new ClienteFormatoInvalidoException(ErrorMessages.CLIENTE_FORMATO);
        }
        if (!tipo.equalsIgnoreCase("origen") && !tipo.equalsIgnoreCase("destino")) {
            throw new TipoClienteInvalidoException("Tipo inválido: debe ser 'origen' o 'destino'");
        }
        return pagoService.listarPorCliente(numeroCliente, tipo);
    }

    @Operation(
            summary = "Buscar transacción por número",
            description = "Permite obtener la información completa de una transacción utilizando su identificador."
    )
    @ApiResponse(responseCode = "200", description = "Transacción encontrada con éxito")
    @ApiResponse(responseCode = "404", description = "La transacción no existe")
    @ApiResponse(responseCode = "400", description = "Formato inválido en número de transacción")
    @GetMapping("/{numeroTransaccion}")
    public Transaccion buscarTransaccion(@PathVariable String numeroTransaccion) {
        if (!numeroTransaccion.matches(Sanitizer.NUMERO_TRANSACCION)) {
            throw new TransaccionFormatoInvalidoException(ErrorMessages.TRANSACCION_FORMATO);
        }
        return pagoService.buscarTransaccion(numeroTransaccion);
    }

    @Operation(
            summary = "Registrar nueva transacción",
            description = "Permite guardar una nueva transacción en el sistema."
    )
    @ApiResponse(responseCode = "200", description = "Transacción guardada con éxito")
    @ApiResponse(responseCode = "400", description = "Datos inválidos en la transacción")
    @PostMapping
    public Transaccion guardarTransaccion(@Valid @RequestBody TransaccionDto transacciondto) {
        return pagoService.guardarTransaccion(transacciondto);
    }

    @Operation(
            summary = "Obtener estatus de transacción",
            description = "Permite consultar el estatus actual de una transacción."
    )
    @ApiResponse(responseCode = "200", description = "Estatus obtenido con éxito")
    @ApiResponse(responseCode = "404", description = "La transacción no existe")
    @ApiResponse(responseCode = "400", description = "Formato inválido en número de transacción")
    @GetMapping("/{numeroTransaccion}/estatus")
    public String obtenerEstatus(@PathVariable String numeroTransaccion) {
        if (!numeroTransaccion.matches(Sanitizer.NUMERO_TRANSACCION)) {
            throw new TransaccionFormatoInvalidoException(ErrorMessages.TRANSACCION_FORMATO);
        }
        return pagoService.obtenerEstatus(numeroTransaccion);
    }

    @Operation(
            summary = "Cambiar estatus de transacción",
            description = "Permite actualizar el estatus de una transacción a uno de los valores definidos en el enum."
    )
    @ApiResponse(responseCode = "200", description = "Estatus de la transacción actualizado con éxito")
    @ApiResponse(responseCode = "404", description = "La transacción no existe")
    @ApiResponse(responseCode = "400", description = "Formato inválido en número de transacción o estatus")
    @PatchMapping("/{numeroTransaccion}/estatus")
    public TransaccionResponseDto cambiarEstatus(@PathVariable String numeroTransaccion,
                                                 @RequestParam EstatusTransaccionEnum nuevoEstatus) {
        if (!numeroTransaccion.matches(Sanitizer.NUMERO_TRANSACCION)) {
            throw new TransaccionFormatoInvalidoException(ErrorMessages.TRANSACCION_FORMATO);
        }
        return pagoService.cambiarEstatus(numeroTransaccion, nuevoEstatus);
    }
}