package com.teofila.pagos.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {

    private final RabbitTemplate rabbitTemplate;

    public NotificacionService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void notificarCambioEstatus(String numeroTransaccion, String nuevoEstatus) {
        String mensaje = "Transacción " + numeroTransaccion + " cambió a " + nuevoEstatus;
        rabbitTemplate.convertAndSend("pagosExchange", "pagos.estatus", mensaje);
    }
}
