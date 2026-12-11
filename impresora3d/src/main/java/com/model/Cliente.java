package com.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int id;
    private String nombreCompleto;
    private String numero;
    private String correo;
    private List<TrabajoImpresion> trabajos;


    public Cliente() {
        this.trabajos = new ArrayList<>();
    }

    public Cliente(String nombreCompleto, String numero, String Correo){

        setNombreCompleto(nombreCompleto);
        setNumero(numero);
        setCorreo(correo);
        this.trabajos = new ArrayList<>();

    }

    public Cliente(int id, String nombreCompleto, String numero,String Correo){
        setId(id);
        setNombreCompleto(nombreCompleto);
        setNumero(numero);
        setCorreo(correo);
        this.trabajos = new ArrayList<>();
    }

    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        
        if (id < 0) {
            throw  new IllegalArgumentException("El id del cliente debe ser mayor a 0");
        }
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto  == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("el nombrecompleto del cliente es obligatorio");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        if (numero == null || numero.isBlank() ) {
            throw new IllegalArgumentException("el numero del cliente debe ser obligatorio");
        }
        this.numero = numero.trim();
     }
    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.isBlank() || !correo.contains("@")) {
            throw new IllegalArgumentException("debe ingresar un correo valido");
        }
        this.correo = correo;
    }
    public List<TrabajoImpresion> getTrabajos() {
        return trabajos;
    }

    public void setTrabajos(List<TrabajoImpresion> trabajos) {
        this.trabajos = trabajos != null ? trabajos : new ArrayList<>();
    }

    public void agregarTrabajo(TrabajoImpresion trabajo) {
       if (trabajo != null && !this.trabajos.contains(trabajo)) {
        if (this.id > 0) {
            trabajo.setIdCliente(this.id);
        }
        this.trabajos.add(trabajo);
       }
    }

    @Override
    public String toString() {
        return id + " || " + nombreCompleto + " || " + numero + " || " + correo;
    }
}