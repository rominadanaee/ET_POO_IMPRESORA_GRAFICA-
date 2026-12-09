CREATE TABLE Impresora (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigoTrabajo VARCHAR2(6) NOT NULL,
    tipo VARCHAR2(20) NOT NULL,
    fechaDeEntrega DATE NOT NULL,
    precioInicial NUMBER NOT NULL,
    estado VARCHAR2(20) NOT NULL,
    mililitroResina NUMBER CHECK(mililitroResina >= 0),
    pesoGramos NUMBER CHECK(pesoGramos >= 0),
    anchoPulgadas NUMBER CHECK(anchoPulgadas >= 0),
    id_cliente NUMBER REFERENCES cliente(id)
);

CREATE TABLE cliente(
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre_completo VARCHAR2(50) NOT NULL,
    numero_telefono VARCHAR2(20) NOT NULL,
    correo VARCHAR2(35)

);

