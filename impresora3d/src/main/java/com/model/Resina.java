package com.model;

import java.time.LocalDate;

public class Resina extends TrabajoImpresion{
    private int mililitroResina;
    private int durezaS;

    public Resina(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int mililitroResina, int durezaS){
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setMililitroResina(mililitroResina);
        setDurezaS(durezaS);
    };

    public Resina(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, int mililitroResina, int durezaS){
        super(codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setMililitroResina(mililitroResina);
        setDurezaS(durezaS);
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
             + " | Dureza: " + durezaS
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

        public int getDurezaS() {
        return durezaS;
    }

    public void setDurezaS(int durezaS) {
        if(durezaS < 0){
            throw new IllegalArgumentException("La dureza debe ser un numero positivo entre el 0 y 100");
        }
        this.durezaS = durezaS;
    }
}