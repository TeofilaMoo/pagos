package com.teofila.pagos.facade;

import com.teofila.pagos.entity.Estatus;
import com.teofila.pagos.entity.enums.EstatusTransaccionEnum;
import com.teofila.pagos.repository.EstatusRepository;
import org.springframework.stereotype.Component;

@Component
public class EstatusFacade {
    private final EstatusRepository repository;

    public EstatusFacade(EstatusRepository repository) {
        this.repository = repository;
    }

    public Estatus buscarPorDescripcion(EstatusTransaccionEnum descripcion) {
        return repository.findByDescripcion(descripcion)
                .orElseThrow(() -> new RuntimeException("El estatus " + descripcion + " no existe."));
    }

}
