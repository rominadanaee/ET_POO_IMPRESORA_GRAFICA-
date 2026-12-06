package com.model;

import java.time.LocalDate;

public class GranFormato extends TrabajoImpresion{
    private int anchoPulgadas;

    public GranFormato(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int anchoPulgadas){
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        this.anchoPulgadas = anchoPulgadas;
    }

    public GranFormato(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int anchoPulgadas){
        super(codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        this.anchoPulgadas = anchoPulgadas;
    }
    
    @Override 
    public String getTipo(){
        return "Granformato";
    };

    @Override 
    public int CalcularPrecio(){
        return  getPrecioInicial() + (anchoPulgadas * 800);

    };

    @Override 
    public String Detalle(){
         return "tipo" + getTipo()
         + "| codigo" + getCodigoTrabajo()
         + "| Resina" + anchoPulgadas + "pulg"
         + "| Estado" + getEstado();


    };

    public int getAnchoPulgadas() {
        return anchoPulgadas;
    }

    public void setAnchoPulgadas(int anchoPulgadas) {
        this.anchoPulgadas = anchoPulgadas;
    }

}
