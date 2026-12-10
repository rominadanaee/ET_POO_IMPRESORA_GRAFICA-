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

    public Cliente(String nombreCompleto, String numero, String correo) {
        this.nombreCompleto = nombreCompleto;
        this.numero = numero;
        this.correo = correo;
        this.trabajos = new ArrayList<>();
    }

    public Cliente(int id, String nombreCompleto, String numero, String correo) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.numero = numero;
        this.correo = correo;
        this.trabajos = new ArrayList<>();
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
    public List<TrabajoImpresion> getTrabajos() {
        return trabajos;
    }

    public void setTrabajos(List<TrabajoImpresion> trabajos) {
        this.trabajos = trabajos != null ? trabajos : new ArrayList<>();
    }

    public void agregarTrabajo(TrabajoImpresion trabajo) {
        if (trabajo != null) {
            this.trabajos.add(trabajo);
        }
    }

    @Override
    public String toString() {
        return id + " || " + nombreCompleto + " || " + numero + " || " + correo;
    }
}