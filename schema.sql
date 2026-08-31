-- Despues de compilar el proyecto Pagos proceder a poblar lel catalogo Estatus

INSERT INTO `pagos`.`estatus_transaccion`
(`activo`,
 `descripcion`)
VALUES
    (true,'PENDIENTE'),
    (true,'APROBADO'),
    (true,'RECHAZADO'),
    (true,'CANCELADO');
