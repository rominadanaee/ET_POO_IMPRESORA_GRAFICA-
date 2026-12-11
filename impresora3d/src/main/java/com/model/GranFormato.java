package com.model;

import java.time.LocalDate;

public class GranFormato extends TrabajoImpresion{
    private int anchoPulgadas;

    public GranFormato(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int anchoPulgadas){
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setAnchoPulgadas(anchoPulgadas);
    }

    public GranFormato(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int anchoPulgadas){
        super(codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setAnchoPulgadas(anchoPulgadas);
    }
    
    
    
    @Override 
    public String getTipo(){
        return "GranFormato";
    };

    @Override
    public int calcularPrecio(){
        return getPrecioInicial() + (anchoPulgadas * 100);

    };

    @Override
    public String detalle(){
        return "Código: " + getCodigoTrabajo()
             + " | Tipo: " + getTipo()
             + " | Ancho: " + anchoPulgadas + " pulgadas"
             + " | Precio: $" + calcularPrecio()
             + " | Estado: " + getEstado();
    }



    public int getAnchoPulgadas() {
        return anchoPulgadas;
    }

    public void setAnchoPulgadas(int anchoPulgadas) {
        if ( anchoPulgadas <= 0) {
            throw new IllegalArgumentException("el ancho debe ser mayor a 0");
        }
        this.anchoPulgadas = anchoPulgadas;
    
    }

}
