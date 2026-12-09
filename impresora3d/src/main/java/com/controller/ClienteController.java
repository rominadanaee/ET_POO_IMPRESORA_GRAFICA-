package com.controller;

import java.util.ArrayList;

import com.dao.ClienteDAO;
import com.model.Cliente;

public class ClienteController {

    private ClienteDAO clienteDAO = new ClienteDAO();

    public boolean registrarCliente(String nombre_completo, String numero_telefono, String correo) {
        Cliente cliente = armarCliente(0, nombre_completo, numero_telefono, correo);
        return cliente != null && clienteDAO.Insertar(cliente);
    }

    public ArrayList<Cliente> obtenerClientes() {
        return clienteDAO.ObtenerTodos();
    }

    public boolean actualizarCliente(int id, String nombre_completo, String numero_telefono, String correo) {

        if (id <= 0) {
            return false;
        }
        Cliente cliente = armarCliente(id,  nombre_completo, numero_telefono, correo);
        return cliente != null && clienteDAO.actualizar(cliente);
    }

    public boolean eliminarCliente(int id) {
        return id > 0 && clienteDAO.eliminar(id);
    }

    private Cliente armarCliente(int id, String nombre_completo, String numero_telefono, String correo) {
        if (nombre_completo == null || nombre_completo.isBlank()
                || numero_telefono == null || numero_telefono.isBlank()
                || correo == null || correo.isBlank()
                || !correo.contains("@")) {
            return null;
        }
        if (id == 0) {
            return new Cliente(nombre_completo.trim(), numero_telefono.trim(), correo.trim());
        }
        return new Cliente(id, nombre_completo.trim(), numero_telefono.trim(), correo.trim());
    }
}
