package com.teofila.pagos.service;

import com.teofila.pagos.dto.TransaccionDto;
import com.teofila.pagos.dto.TransaccionResponseDto;
import com.teofila.pagos.entity.Cliente;
import com.teofila.pagos.entity.Estatus;
import com.teofila.pagos.entity.Transaccion;
import com.teofila.pagos.entity.enums.EstatusTransaccionEnum;
import com.teofila.pagos.exception.PagosException;
import com.teofila.pagos.exception.TransaccionNotFoundException;
import com.teofila.pagos.facade.TransaccionFacade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Random;

@Slf4j
@Service
public class PagoService {
    private final TransaccionFacade transaccionFacade;
    private final ClientesService clientesService;
    private final EstatusService estatusService;
    private final NotificacionService notificacionService;

    public PagoService(TransaccionFacade transaccionFacade,
                       ClientesService ClientesService,
                       EstatusService estatusService,
                       NotificacionService notificacionService) {
        this.transaccionFacade = transaccionFacade;
        this.clientesService = ClientesService;
        this.estatusService = estatusService;
        this.notificacionService = notificacionService;
    }

    /*
    * @param
    * */
    public List<Transaccion> listarPorCliente(String numeroCliente, String tipo) {
        if ("origen".equalsIgnoreCase(tipo)) {
            return transaccionFacade.buscarPorClienteOrigen(numeroCliente);
        } else {
            return transaccionFacade.buscarPorClienteDestino(numeroCliente);
        }
    }

    public Transaccion buscarTransaccion(String numeroTransaccion) {
        Transaccion transaccion = transaccionFacade.buscarPorNumero(numeroTransaccion);
        if (Objects.isNull(transaccion)) {
            throw new TransaccionNotFoundException("No se encontró la transacción con número: " + numeroTransaccion);
        }
        return transaccion;
    }

    public Transaccion guardarTransaccion(TransaccionDto dto) {
        Cliente origen = clientesService.buscarPorNumero(dto.getClienteOrigen());
        Cliente destino = clientesService.buscarPorNumero(dto.getClienteDestino());

        LocalDateTime ahora = LocalDateTime.now();
        String fechaHora = ahora.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        int aleatorio = new Random().nextInt(90000000) + 10000000;
        String numeroTransaccion = fechaHora + "-" + aleatorio;

        Estatus estatusInicial = estatusService.buscarPorDescripcion(EstatusTransaccionEnum.PENDIENTE);

        try {
            Transaccion transaccion = new Transaccion(dto, origen, destino, numeroTransaccion, ahora, estatusInicial);
            return transaccionFacade.guardar(transaccion);

        } catch (Exception e) {
            log.error("Error al guardar transacción: {}", e.getMessage(), e);
            throw new PagosException("Falló la aplicación del pago");
        }
    }

    public String obtenerEstatus(String numeroTransaccion) {
        return transaccionFacade.obtenerEstatus(numeroTransaccion);
    }

    public TransaccionResponseDto cambiarEstatus(String numeroTransaccion, EstatusTransaccionEnum nuevoEstatus) {
        Transaccion transaccion = this.buscarTransaccion(numeroTransaccion);
        Estatus estatus = estatusService.buscarPorDescripcion(nuevoEstatus);
        transaccion.setEstatusTransaccion(estatus);

        try {
            Transaccion actualizado = transaccionFacade.guardar(transaccion);
            try {
                notificacionService.notificarCambioEstatus(actualizado.getNumeroTransaccion(), nuevoEstatus.name());
            } catch (Exception e) {
                log.error("El estatus se actualizó, pero falló la notificación", e);
                return new TransaccionResponseDto(actualizado, Boolean.FALSE);
            }
            return new TransaccionResponseDto(actualizado, Boolean.TRUE);
        } catch (Exception e) {
            log.error("Falló el cambio de estatus del pago", e);
            throw new PagosException("Falló el cambio de estatus del pago.");
        }
    }
}
