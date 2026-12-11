package com.controller;

import java.util.ArrayList;

import com.dao.ClienteDAO;
import com.model.Cliente;

public class ClienteController {

    private ClienteDAO clienteDAO = new ClienteDAO();

    public boolean registrarCliente(String nombre, String contacto, String correo) {
        Cliente cliente = armarCliente(0, nombre, contacto, correo);
        return cliente != null && clienteDAO.Insertar(cliente);
    }

    public ArrayList<Cliente> obtenerClientes() {
        return clienteDAO.ObtenerTodos();
    }

    public boolean actualizarCliente(int id, String nombre, String contacto, String correo) {

        if (id < 0) {
            return false;
        }
        Cliente cliente = armarCliente(id, nombre, contacto, correo);
        return cliente != null && clienteDAO.actualizar(cliente);
    }

    public boolean eliminarCliente(int id) {
        return id > 0 && clienteDAO.eliminar(id);
    }

    private Cliente armarCliente(int id, String nombre, String contacto, String correo) {
        try {

            if (nombre == null || nombre.isBlank()
                || contacto == null || contacto.isBlank()
                || correo == null || correo.isBlank()
                || !correo.contains("@")) {
            return null;
        }
        if (id == 0) {
            return new Cliente(nombre.trim(), contacto.trim(), correo.trim());
        }
        return new Cliente(id, nombre.trim(), contacto.trim(), correo.trim());
    
            
        } catch (IllegalArgumentException e) {
            System.out.println("error en la validacion del cliente:" + e.getMessage());
            return  null;
        
        }
}    }
