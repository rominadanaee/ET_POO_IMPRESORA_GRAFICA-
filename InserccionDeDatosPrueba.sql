INSERT INTO cliente (nombre, contacto, correo) VALUES ('pepe', '987654321', 'pepe.contreras@correo.cl');
INSERT INTO cliente (nombre, contacto, correo) VALUES ('pepito', '912345678', 'pepito.soto@correo.cl');
INSERT INTO cliente (nombre, contacto, correo) VALUES ('profe carlos', '956781234', 'profe@correo.cl');

INSERT INTO Impresora (codigoTrabajo, tipo, fechaDeEntrega, precioInicial, estado, mililitroResina, durezaS, pesoGramos, colorFilamento, anchoPulgadas, materialSoporte, id_cliente)
VALUES ('TR-001', 'Resina', DATE '2026-12-15', 5000, 'Pendiente', 120, 80, NULL, NULL, NULL, NULL, 1);

INSERT INTO Impresora (codigoTrabajo, tipo, fechaDeEntrega, precioInicial, estado, mililitroResina, durezaS, pesoGramos, colorFilamento, anchoPulgadas, materialSoporte, id_cliente)
VALUES ('TF-002', 'Filamento', DATE '2026-12-18', 4000, 'En proceso', NULL, NULL, 250, 'Rosado', NULL, NULL, 2);

INSERT INTO Impresora (codigoTrabajo, tipo, fechaDeEntrega, precioInicial, estado, mililitroResina, durezaS, pesoGramos, colorFilamento, anchoPulgadas, materialSoporte, id_cliente)
VALUES ('TG-003', 'GranFormato', DATE '2026-12-20', 8000, 'Pendiente', NULL, NULL, NULL, NULL, 24, 'Vinilo', 3);

SELECT id, codigoTrabajo, estado, colorFilamento FROM impresora WHERE tipo = 'Filamento';
SELECT colorFilamento FROM impresora WHERE codigoTrabajo = 'FI-008';

commit;