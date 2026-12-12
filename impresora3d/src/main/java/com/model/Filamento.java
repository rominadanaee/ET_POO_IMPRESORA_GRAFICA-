package com.model;

import java.time.LocalDate;



public class Filamento extends TrabajoImpresion {
    private double pesoGramos;
    private String colorFilamento;

    public Filamento(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado,
            int idCliente, double pesoGramos, String colorFilamento) {
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setPesoGramos(pesoGramos);
        setColorFilamento(colorFilamento);
    }

    public Filamento(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente,
            double pesoGramos, String colorFilamento) {
        super(codigoTrabajo, fechaDeEntrga, precioInicial, colorFilamento, idCliente);
        setPesoGramos(pesoGramos);
        setColorFilamento(colorFilamento);
    }

    @Override
    public String getTipo() {
        return "Filamento";
    };

    @Override
    public int calcularPrecio() {
        return getPrecioInicial() + (int) Math.round(pesoGramos * 50);
    };

    @Override
    public String detalle() {
        return "Código: " + getCodigoTrabajo()
                + " | Tipo: " + getTipo()
                + " | Peso: " + pesoGramos + "g"
                + " | Color: " + colorFilamento
                + " | Precio: $" + calcularPrecio()
                + " | Estado: " + getEstado();
    }

    public double getPesoGramos() {
        return pesoGramos;
    }

    public void setPesoGramos(double pesoGramos) {
        if (pesoGramos <= 0) {
            throw new IllegalArgumentException("el peso en gramos del filamento debe ser mayor a 0");
        }
        this.pesoGramos = pesoGramos;
    }

        public String getColorFilamento() {
        return colorFilamento;
    }

    public void setColorFilamento(String colorFilamento) {
        if(colorFilamento == null || colorFilamento.isBlank()){
            throw new IllegalArgumentException("Escriba un color de filamento");
        }
        this.colorFilamento = colorFilamento;
    }

}