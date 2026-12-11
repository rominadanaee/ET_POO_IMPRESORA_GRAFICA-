package com.model;

import java.time.LocalDate;

public abstract class TrabajoImpresion implements CotizableTrabajo,TrabajoIdentificable{
    private int id;
    private String codigoTrabajo;
    private LocalDate fechaDeEntrega;
    private int precioInicial;
    private String estado;
    private int idCliente;

     public TrabajoImpresion(int id, String codigoTrabajo, LocalDate fechaDeEntrega, int precioInicial, String estado, int idCliente){
        setId(id);
        setCodigoTrabajo(codigoTrabajo);
        setFechaDeEntrega(fechaDeEntrega);
        setPrecioInicial(precioInicial);
        setEstado(estado);
        setIdCliente(idCliente);
    }

    
    public TrabajoImpresion(String codigoTrabajo, LocalDate fechaDeEntrega, int precioInicial, String estado, int idCliente){
        this.codigoTrabajo = codigoTrabajo;
        this.fechaDeEntrega = fechaDeEntrega;
        this.precioInicial = precioInicial;
        this.estado = estado;
        setId(id);
    }

    public abstract String getTipo();
    @Override
    public abstract int calcularPrecio();
    @Override
    public abstract String detalle();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if ( id > 0) {
            throw new IllegalArgumentException("el ide del trabajo tiene que ser mayor a 0");
        }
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
        System.out.println("estado recibido: [" + estado + "]");
    if (estado == null || !(estado.equalsIgnoreCase("pendiente") || estado.equalsIgnoreCase("en proceso") || estado.equalsIgnoreCase("entregado"))) {
        throw new IllegalArgumentException("estado no valido");
    }
    this.estado =estado;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        if (idCliente > 0) {
            throw new IllegalArgumentException("el id del cliente debe ser mayor a 0");
            
        }
        this.idCliente = idCliente;
    }
}
