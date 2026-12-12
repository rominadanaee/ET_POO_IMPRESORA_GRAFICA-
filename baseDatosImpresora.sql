drop table Impresora;
drop table cliente;

CREATE TABLE cliente(
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre VARCHAR2(50) NOT NULL,
    contacto VARCHAR2(20) NOT NULL,
    correo VARCHAR2(100)
);

CREATE TABLE Impresora (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigoTrabajo VARCHAR2(20) NOT NULL UNIQUE,
    tipo VARCHAR2(20) NOT NULL,
    fechaDeEntrega DATE,
    precioInicial NUMBER NOT NULL CHECK(precioInicial >= 0),
    estado VARCHAR2(20) NOT NULL CHECK(estado IN('Pendiente', 'En proceso', 'Entregado')),
    mililitroResina NUMBER CHECK(mililitroResina >= 0),
    durezaS NUMBER CHECK(durezaS between 0 and 100),
    pesoGramos NUMBER CHECK(pesoGramos >= 0),
    colorFilamento VARCHAR2(20),
    anchoPulgadas NUMBER CHECK(anchoPulgadas >= 0),
    materialSoporte VARCHAR2(35),
    id_cliente NUMBER NOT NULL REFERENCES cliente(id)
);