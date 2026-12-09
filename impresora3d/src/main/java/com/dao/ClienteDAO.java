package com.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Connection;

import com.database.conexionDB;
import com.model.Cliente;

public class ClienteDAO {

    public boolean Insertar(Cliente cliente){
        String sql = "INSERT INTO cliente (nombre_completo, numero_telefono, correo) VALUES (?, ?, ?)";

        try(Connection conn = conexionDB.conexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
           
            
            ps.setString(1, cliente.getNombreCompleto());
            ps.setString(2, cliente.getNumero());
            ps.setString(3, cliente.getCorreo());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("error al insertar al cliente");
            return false;
        }
    }

    public ArrayList <Cliente> ObtenerTodos(){
        ArrayList<Cliente> lista = new ArrayList<>();

        String sql = "SELECT id, nombre_completo, numero_telefono, correo FROM cliente ORDER BY id DESC";

        try(Connection conn = conexionDB.conexion(); PreparedStatement ps = conn.prepareStatement(sql); 
        ResultSet rs = ps.executeQuery()) {

            while ( rs.next()) {

                int id = rs.getInt("id");
                String nombre = rs.getString("nombre_completo");
                String Contacto = rs.getString("numero_telefono");
                String correo = rs.getString("correo");

                lista.add(new Cliente(id,nombre, Contacto, correo));
                
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener clientes:"+ e.getMessage());
        }

        return lista;

        }

        public boolean actualizar(Cliente cliente){
            String sql = "UPDATE cliente SET nombre_completo = ?, numero_telefono = ?, correo = ? WHERE id = ?";
            
            try(Connection conn = conexionDB.conexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, cliente.getNombreCompleto());
                ps.setString(2, cliente.getNumero());
                ps.setString(3, cliente.getCorreo());
                ps.setInt(4, cliente.getId());

                return  ps.executeUpdate() > 0;


                
            } catch (SQLException e) {
                System.out.println("error al actualizar los datos:" + e.getMessage());
                return false;
            }


        }

        public boolean eliminar(int id){
            String sql = "DELETE FROM cliente WHERE id = ?";
            try(Connection conn = conexionDB.conexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
                
            } catch (SQLException e) {
                System.out.println("error al eliminar cliente:" + e.getMessage());
                return false;
                
            }
        }


    
}
