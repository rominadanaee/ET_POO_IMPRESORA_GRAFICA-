package com.model;

public class Cliente {
    private int id;
    private String nombreCompleto;
    private String numero;
    private String correo;

    public Cliente(int id, String nombreCompleto, String numero, String correo){
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.numero = numero;
        this.correo = correo;
    }

    public Cliente(int id, String nombreCompleto, String numero, String correo){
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
        nombreCompleto = nombreCompleto;
    }

    public String getNumero(){
        return numero;
    }

    public void setNumero(String numero){
        this.numero = numero
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String toString(){
        return id + " || " + nombreCompleto + " || " + numero " || " + correo;
    };

}
