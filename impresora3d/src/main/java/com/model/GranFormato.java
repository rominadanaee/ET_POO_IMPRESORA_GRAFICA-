package com.model;

import java.time.LocalDate;

public class GranFormato extends TrabajoImpresion{
    private int anchoPulgadas;
    private String matrerialSoporte;

    public GranFormato(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, 
        int anchoPulgadas, String materialSoporte){
        super(id, codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setAnchoPulgadas(anchoPulgadas);
        setMatrerialSoporte(materialSoporte);
    }

    public GranFormato(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente, 
        int anchoPulgadas, String materialSoporte){
        super(codigoTrabajo, fechaDeEntrga, precioInicial, estado, idCliente);
        setAnchoPulgadas(anchoPulgadas);
        setMatrerialSoporte(materialSoporte);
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
             + " | Material: " + matrerialSoporte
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

    public String getMatrerialSoporte() {
        return matrerialSoporte;
    }

    public void setMatrerialSoporte(String matrerialSoporte){
        if(matrerialSoporte == null || matrerialSoporte.isBlank()){
            throw new IllegalArgumentException("especifique el material de soporte porfavor");
        }
        this.matrerialSoporte = matrerialSoporte;
    }
}