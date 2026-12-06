package com.model;

import java.time.LocalDate;

public class Filamento extends TrabajoImpresion{
    private int pesoGramos;

    public Filamento(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int pesoGramos){
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        this.pesoGramos = pesoGramos;
    }

    public Filamento(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int pesoGramos){
        super(codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        this.pesoGramos = pesoGramos;
    }

    public String getTipo(){
        return "Filamento"
    };

    public int CalcularPrecio(){

    };

    public String Detalle(){

    };

    public int getPesoGramos() {
        return pesoGramos;
    }

    public void setPesoGramos(int pesoGramos) {
        this.pesoGramos = pesoGramos;
    }

}
