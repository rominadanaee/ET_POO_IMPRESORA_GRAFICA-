package com.model;

import java.time.LocalDate;

public class Filamento extends TrabajoImpresion {
    private int pesoGramos;

    public Filamento(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado,
            int idCliente, int pesoGramos) {
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setPesoGramos(pesoGramos);
    }

    public Filamento(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente,
            int pesoGramos) {
        super(codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setPesoGramos(pesoGramos);
    }

    @Override
    public String getTipo() {
        return "Filamento";
    };

    @Override
    public int calcularPrecio() {

        return getPrecioInicial() + (pesoGramos * 50);

    };

    @Override
    public String detalle() {
        return "Código: " + getCodigoTrabajo()
                + " | Tipo: " + getTipo()
                + " | Peso: " + pesoGramos + "g"
                + " | Precio: $" + calcularPrecio()
                + " | Estado: " + getEstado();
    }

    public int getPesoGramos() {
        return pesoGramos;
    }

    public void setPesoGramos(int pesoGramos) {
        if (pesoGramos <= 0) {
            throw new IllegalArgumentException("el peso en gramos del filamento debe ser mayor a 0");
        }
        this.pesoGramos = pesoGramos;
    }
}