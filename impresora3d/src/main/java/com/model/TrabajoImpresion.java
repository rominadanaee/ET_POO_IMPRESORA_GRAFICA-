package com.model;

import java.time.LocalDate;

public abstract class TrabajoImpresion implements CotizableTrabajo,TrabajoIdentificable{
    private int id;
    private String codigoTrabajo;
    private LocalDate fechaDeEntrega;
    private int precioInicial;
    private String estado;
    private int idCliente;

    public TrabajoImpresion(int id, String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente){
        this.id = id;
        this.codigoTrabajo = codigoTrabajo;
        this.fechaDeEntrega = fechaDeEntrga;
        this.precioInicial = precioInicial;
        this.estado = estado;
        this.idCliente = idCliente;
    }

    public TrabajoImpresion(){
        
    }

    public TrabajoImpresion(String codigoTrabajo, LocalDate fechaDeEntrga, int precioInicial, String estado, int idCliente){
        this.codigoTrabajo = codigoTrabajo;
        this.fechaDeEntrega = fechaDeEntrga;
        this.precioInicial = precioInicial;
        this.estado = estado;
        this.idCliente = idCliente;
    }

    public abstract String getTipo();
    @Override
    public abstract int CalcularPrecio();
    @Override
    public abstract String Detalle();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoTrabajo() {
        return codigoTrabajo;
    }

    public void setCodigoTrabajo(String codigoTrabajo) {
        this.codigoTrabajo = codigoTrabajo;
    }

    public LocalDate getFechaDeEntrega() {
        return fechaDeEntrega;
    }

    public void setFechaDeEntrega(LocalDate fechaDeEntrega) {
        this.fechaDeEntrega = fechaDeEntrega;
    }

    public int getPrecioInicial() {
        return precioInicial;
    }

    public void setPrecioInicial(int precioInicial) {
        this.precioInicial = precioInicial;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
}
