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

    
    
    @Override 
    public String getTipo(){
        return "Filamento";
    }
    
    @Override
    public int CalcularPrecio(){
        return getPrecioInicial() + (pesoGramos * 50);

    }

   
   
   @Override
    public String Detalle() {
    return "Código: " + getCodigoTrabajo()
         + " | Tipo: " + getTipo()
         + " | Peso: " + pesoGramos + "g"
         + " | Precio: $" + CalcularPrecio()
         + " | Estado: " + getEstado();
}


    public int getPesoGramos() {
        return pesoGramos;
    }

    public void setPesoGramos(int pesoGramos) {
        this.pesoGramos = pesoGramos;
    }

}
