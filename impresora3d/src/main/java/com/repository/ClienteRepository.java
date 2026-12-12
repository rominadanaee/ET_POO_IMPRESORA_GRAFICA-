package com.repository;
import java.util.ArrayList;
import com.dao.ClienteDAO;
import com.dao.IClienteDAO;
import com.model.Cliente;

public class ClienteRepository {
    private final IClienteDAO clienteDAO;
    
    public ClienteRepository(){
        this.clienteDAO = new ClienteDAO();
    }

    public boolean registrarCliente(Cliente cliente){
        if(cliente == null){
            return false;
        }
        return clienteDAO.Insertar(cliente);
    }

    public ArrayList<Cliente> obtenerTodos(){
        return clienteDAO.ObtenerTodos();
    }

    public boolean actualizarCliente(Cliente cliente){
        return cliente != null && cliente.getId() > 0 && clienteDAO.actualizar(cliente);
    }

    public boolean eliminarCliente(int id){
        return id > 0  && clienteDAO.eliminar(id);
    }

}
