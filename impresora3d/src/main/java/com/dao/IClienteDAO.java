package com.dao;

import java.util.ArrayList;

import com.model.Cliente;

public interface IClienteDAO  {

    boolean Insertar(Cliente cliente);
    ArrayList<Cliente> ObtenerTodos();
    boolean actualizar(Cliente cliente);
    boolean eliminar(int id);
    
   ;

    
}
