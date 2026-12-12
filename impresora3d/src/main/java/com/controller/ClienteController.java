package com.controller;

import java.util.ArrayList;
import com.model.Cliente;
import com.repository.ClienteRepository;

public class ClienteController {

    private final ClienteRepository clienteRepository;
    private String ultimoMensaje = "";

    public ClienteController(){
        this.clienteRepository = new ClienteRepository();
    }

    public String getUltimoMensaje() {
        return ultimoMensaje;
    }

    public boolean registrarCliente(String nombre, String contacto, String correo) {
        Cliente cliente = armarCliente(0, nombre, contacto, correo);
        if (cliente == null) {
            return false;
        }
        boolean ok = clienteRepository.registrarCliente(cliente);
        ultimoMensaje = ok ? "Cliente registrado con exito."
                : "No se pudo guardar el cliente en la base de datos.";
        return ok;
    }

    public ArrayList<Cliente> obtenerClientes() {
        return clienteRepository.obtenerTodos();
    }

    public boolean actualizarCliente(int id, String nombre, String contacto, String correo) {
        if (id <= 0) {
            ultimoMensaje = "Seleccione un cliente antes de actualizar.";
            return false;
        }
        Cliente cliente = armarCliente(id, nombre, contacto, correo);
        if (cliente == null) {
            return false;
        }
        boolean ok = clienteRepository.actualizarCliente(cliente);
        ultimoMensaje = ok ? "Cliente actualizado con exito."
                : "No se pudo actualizar el cliente en la base de datos.";
        return ok;
    }

    public boolean eliminarCliente(int id) {
        if(id<= 0){
            ultimoMensaje = "selecciones un cliente antes de eliminarlo";
            return false;
        }
        boolean todoBien = clienteRepository.eliminarCliente(id);
        ultimoMensaje = todoBien ? "Cliente eliminado exitosamente! ( *︾▽︾)" : "no se pudo eliminar el cliente";
        return todoBien;
    }

    private Cliente armarCliente(int id, String nombre, String contacto, String correo) {
        try {

            if (nombre == null || !nombre.trim().matches("[\\p{L} ]+")) {
                ultimoMensaje = "El nombre solo puede contener letras.";
                return null;
            }
            String num = contacto == null ? "" : contacto.trim();
            if (num.matches("\\d{8}")) {
                num = "+56 9 " + num;
            }

            if (!num.matches("\\+56 9 \\d{8}")) {
                ultimoMensaje = "El telefono debe ser +56 9 seguido de 8 números.";
                return null;
            }
            if (correo == null || !correo.trim().toLowerCase()
                    .matches("^[a-z0-9._%+-]+@(gmail|outlook|hotmail|yahoo|icloud)\\.com$")) {
                ultimoMensaje = "El correo debe terminar en gmail.com, outlook.com, hotmail.com, yahoo.com o icloud.com.";
                return null;
            }
            if (id == 0) {
                return new Cliente(nombre.trim(), num, correo.trim());
            }
            return new Cliente(id, nombre.trim(), num, correo.trim());

        } catch (IllegalArgumentException e) {
            System.out.println("error en la validacion del cliente:" + e.getMessage());
            ultimoMensaje = e.getMessage();
            return null;

        }
    }
}