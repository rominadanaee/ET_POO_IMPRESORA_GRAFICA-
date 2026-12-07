package com.model;

public class Cliente {
    private int id;
    private String nombreCompleto;
    private String numero;
    private String correo;

    public Cliente() {
    }

    public Cliente(String nombreCompleto, String numero, String correo) {
        this.nombreCompleto = nombreCompleto;
        this.numero = numero;
        this.correo = correo;
    }

    public Cliente(int id, String nombreCompleto, String numero, String correo) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.numero = numero;
        this.correo = correo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return id + " || " + nombreCompleto + " || " + numero + " || " + correo;
    }
}