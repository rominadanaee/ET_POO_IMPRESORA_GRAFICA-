INSERT INTO cliente (nombre, contacto, correo) VALUES ('pepe', '987654321', 'camila.rojas@correo.cl');

INSERT INTO cliente (nombre, contacto, correo) VALUES ('pepito', '912345678', 'matias.soto@correo.cl');
INSERT INTO cliente (nombre, contacto, correo) VALUES ('profe carlos', '956781234', 'valentina.perez@correo.cl');

INSERT INTO Impresora (codigoTrabajo, tipo, fechaDeEntrega, precioInicial, estado, mililitroResina, pesoGramos, anchoPulgadas, id_cliente)
VALUES ('R-001', 'Resina', DATE '2026-12-15', 5000, 'Pendiente', 120, NULL, NULL, 1);

INSERT INTO Impresora (codigoTrabajo, tipo, fechaDeEntrega, precioInicial, estado, mililitroResina, pesoGramos, anchoPulgadas, id_cliente)
VALUES ('F-002', 'Filamento', DATE '2026-12-18', 4000, 'En proceso', NULL, 250, NULL, 2);

INSERT INTO Impresora (codigoTrabajo, tipo, fechaDeEntrega, precioInicial, estado, mililitroResina, pesoGramos, anchoPulgadas, id_cliente)
VALUES ('G-003', 'GranFormato', DATE '2026-12-20', 8000, 'Pendiente', NULL, NULL, 24, 3);

commit;