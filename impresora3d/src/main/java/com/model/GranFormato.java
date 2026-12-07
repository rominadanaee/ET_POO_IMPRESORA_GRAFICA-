package com.model;

import java.time.LocalDate;

public class GranFormato extends TrabajoImpresion{
    private int anchoPulgadas;

    public GranFormato(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int anchoPulgadas){
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente)
        this.anchoPulgadas = anchoPulgadas;
    }

    public GranFormato(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int anchoPulgadas){
        super(codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        this.anchoPulgadas = anchoPulgadas;
    }
    
    public String getTipo(){
        return "Granformato";
    };

    public int CalcularPrecio(){

    };

    public String Detalle(){

    };

    public int getAnchoPulgadas() {
        return anchoPulgadas;
    }

    public void setAnchoPulgadas(int anchoPulgadas) {
        this.anchoPulgadas = anchoPulgadas;
    }

}
