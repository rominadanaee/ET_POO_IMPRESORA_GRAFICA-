package com.model;

import java.time.LocalDate;

public class Resina extends TrabajoImpresion{
    private int mililitroResina;

    public Resina(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int mililitroResina){
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setMililitroResina(mililitroResina);
    };

    public Resina(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int mililitroResina){
        super(codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setMililitroResina(mililitroResina);
    };

    @Override
    public String getTipo(){
        return "Resina";
    };
    
    @Override
    public int calcularPrecio(){
        return getPrecioInicial() + (mililitroResina * 80);

        
    };

    @Override
    public String detalle(){
        return "Código: " + getCodigoTrabajo()
             + " | Tipo: " + getTipo()
             + " | Resina: " + mililitroResina + " ml"
             + " | Precio: $" + calcularPrecio()
             + " | Estado: " + getEstado();
    };
    
    public int getMililitroResina() {
        return mililitroResina;
    }

    public void setMililitroResina(int mililitroResina) {
        if (mililitroResina <= 0) {
            throw new IllegalArgumentException("los mililitros deben ser mayores a 0");
        }
        this.mililitroResina = mililitroResina;
      
    }


}
