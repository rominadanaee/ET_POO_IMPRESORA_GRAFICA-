drop table Impresora;
drop table cliente;

CREATE TABLE cliente(
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre_completo VARCHAR2(50) NOT NULL,
    numero_telefono VARCHAR2(20) NOT NULL,
    correo VARCHAR2(35)
);

CREATE TABLE Impresora (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigoTrabajo VARCHAR2(6) NOT NULL unique,
    tipo VARCHAR2(20) NOT NULL
        check(tipo in('FILAMENTO', 'RESINA', 'GRAN_FORMATO')),
    fechaDeEntrega DATE NOT NULL,
    precioInicial NUMBER NOT NULL
        check(precioInicial >= 0),
    estado VARCHAR2(20) NOT NULL
        check(estado in ('PENDIENTE', 'EN_PROCESO', 'ENTREGADO')),
    mililitroResina NUMBER CHECK(mililitroResina >= 0),
    pesoGramos NUMBER CHECK(pesoGramos >= 0),
    anchoPulgadas NUMBER CHECK(anchoPulgadas >= 0),
    id_cliente NUMBER not null REFERENCES cliente(id)
);