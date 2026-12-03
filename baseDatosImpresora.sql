CREATE TABLE Impresora (
    id INT PRIMARY KEY AUTO_INCREMENT,
    codioTrabajo VARCHAR(100) NOT NULL,
    fechaDeEntrega DATE NOT NULL,
    cliente VARCHAR(50) NOT NULL,
    precioInicial NUMBER NOT NULL,
    estado VARCHAR(20) NOT NULL,
    mililitroResina NUMBER CHECK(mililitroResina >= 0),
    pesoGramos NUMBER CHECK(pesoGramos >= 0),
    anchoPulgadas NUMBER CHECK(anchoPulgadas >= 0)
);