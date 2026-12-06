package com.dao;

import java.sql.PreparedStatement;

import com.database.conexionDB;
import com.model.Resina;
import com.model.TrabajoImpresion;

public class ImpresoraDAO {

    Public boolean Insertar (Trabajo trabajo){

        String sql = "INSERT INTO impresora (CodigoTrabajo, tipo, fechaDeEntrega, 
        precioInicial, estado, mililitrosResina, pesoGramos, Anchopulgadas,id_cliente )" + "VALUES (?,?,?,?,?,?,?,?)";

        try( PreparedStatement ps = conexionDB.PreparedStatement(sql)) {
            ps.setString(1, trabajo.getCodigoTrabajo());
            ps.setString(2, trabajo.getTipo());
            ps.setString(3, trabajo.getFechaDeEntrega());
            ps.setString(4, trabajo.getPrecioInicial());
            ps.setString(5, trabajo.getEstado());

            if (trabajo instanceof Resina) {
                Resina r = (Resina) trabajo;
                ps.setInt(6, r.getMililitroResina());
                ps.setInt(7, java.sql.Types.NUMERIC);
                ps.setInt(8, java.sql.Types.NUMERIC);
                
            } else {
                
            }
            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    
}
