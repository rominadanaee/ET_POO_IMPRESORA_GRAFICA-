package com.model;

import java.time.LocalDate;

public class Resina extends TrabajoImpresion{
    private int mililitroResina;

    public Resina(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int mililitroResina){
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        this.mililitroResina = mililitroResina;
    };

    public Resina(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int mililitroResina){
        super(codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        this.mililitroResina = mililitroResina;
    };

    public String getTipo(){
        return "Resina";
    };
    
    public int CalcularPrecio(){
        return getPrecioInicial() + (mililitroResina * 80);

        
    };

    public String Detalle(){
        return "Código: " + getCodigoTrabajo()
             + " | Tipo: " + getTipo()
             + " | Resina: " + mililitroResina + " ml"
             + " | Precio: $" + CalcularPrecio()
             + " | Estado: " + getEstado();
    };
    
    public int getMililitroResina() {
        return mililitroResina;
    }

    public void setMililitroResina(int mililitroResina) {
        this.mililitroResina = mililitroResina;
    }


}
