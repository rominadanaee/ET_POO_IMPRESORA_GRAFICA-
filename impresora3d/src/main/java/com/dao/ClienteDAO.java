package com.dao;

import java.sql.PreparedStatement;
import java.sql.Connection;

import com.database.conexionDB;
import com.model.Cliente;

public class ClienteDAO {

    public boolean Insertar(Cliente cliente){
        String sql = "INSERT INTO cliente (nombre, Contacto, correo) VALUES (?, ?, ?)";

        try(Connection conn = conexionDB.conexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
           
            
            ps.setString(1, cliente.getNombreCompleto());
            ps.setString(2, cliente.getNumero());
            ps.setString(3, cliente.getCorreo());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("error al insertar al cliente");
            return false;
        }
    }
    
}
