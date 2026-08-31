package com.teofila.pagos.service;

import com.teofila.pagos.entity.Estatus;
import com.teofila.pagos.entity.enums.EstatusTransaccionEnum;
import com.teofila.pagos.facade.EstatusFacade;
import org.springframework.stereotype.Service;

@Service
public class EstatusService {
    private final EstatusFacade facade;

    public EstatusService(EstatusFacade facade) {
        this.facade = facade;
    }

    public Estatus buscarPorDescripcion(EstatusTransaccionEnum estatusEnum) {
        return  facade.buscarPorDescripcion(estatusEnum);
    }
}
