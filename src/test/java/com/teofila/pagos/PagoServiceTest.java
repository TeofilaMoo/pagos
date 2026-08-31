package com.teofila.pagos;

import com.teofila.pagos.dto.TransaccionResponseDto;
import com.teofila.pagos.entity.Estatus;
import com.teofila.pagos.entity.Transaccion;
import com.teofila.pagos.entity.enums.EstatusTransaccionEnum;
import com.teofila.pagos.exception.PagosException;
import com.teofila.pagos.facade.TransaccionFacade;
import com.teofila.pagos.service.EstatusService;
import com.teofila.pagos.service.NotificacionService;
import com.teofila.pagos.service.PagoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PagoServiceTest {

    @Mock
    private TransaccionFacade transaccionFacade;

    @Mock
    private EstatusService estatusService;

    @Mock
    private NotificacionService notificacionService;

    @InjectMocks
    private PagoService pagoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void cambiarEstatus_deberiaActualizarTransaccionYNotificar() {
        String numeroTransaccion = "00000001";
        EstatusTransaccionEnum nuevoEstatus = EstatusTransaccionEnum.APROBADO;

        Transaccion transaccion = new Transaccion();
        transaccion.setNumeroTransaccion(numeroTransaccion);

        Estatus estatus = new Estatus(1L, nuevoEstatus, true);
        transaccion.setEstatusTransaccion(estatus);

        when(transaccionFacade.buscarPorNumero(numeroTransaccion)).thenReturn(transaccion);
        when(estatusService.buscarPorDescripcion(nuevoEstatus)).thenReturn(estatus);
        when(transaccionFacade.guardar(transaccion)).thenReturn(transaccion);

        // Notificación exitosa
        TransaccionResponseDto response = pagoService.cambiarEstatus(numeroTransaccion, nuevoEstatus);

        assertNotNull(response);
        assertEquals(numeroTransaccion, response.getNumeroTransaccion());
        assertTrue(response.isNotificado());
        verify(notificacionService).notificarCambioEstatus(numeroTransaccion, nuevoEstatus.name());
    }

    @Test
    void cambiarEstatus_deberiaActualizarTransaccionPeroFallarNotificacion() {
        String numeroTransaccion = "00000003";
        EstatusTransaccionEnum nuevoEstatus = EstatusTransaccionEnum.APROBADO;

        Transaccion transaccion = new Transaccion();
        transaccion.setNumeroTransaccion(numeroTransaccion);

        Estatus estatus = new Estatus(1L, nuevoEstatus, true);
        transaccion.setEstatusTransaccion(estatus);

        when(transaccionFacade.buscarPorNumero(numeroTransaccion)).thenReturn(transaccion);
        when(estatusService.buscarPorDescripcion(nuevoEstatus)).thenReturn(estatus);
        when(transaccionFacade.guardar(transaccion)).thenReturn(transaccion);

        doThrow(new RuntimeException("Error al notificar"))
                .when(notificacionService).notificarCambioEstatus(numeroTransaccion, nuevoEstatus.name());

        TransaccionResponseDto response = pagoService.cambiarEstatus(numeroTransaccion, nuevoEstatus);

        assertNotNull(response);
        assertEquals(numeroTransaccion, response.getNumeroTransaccion());
        assertFalse(response.isNotificado());
    }
}