package com.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

import com.database.conexionDB;
import com.model.Filamento;
import com.model.GranFormato;
import com.model.Resina;
import com.model.TrabajoImpresion;

public class ImpresoraDAO {

    public boolean insertar(TrabajoImpresion trabajo){

        String sql = "INSERT INTO impresora (codioTrabajo, tipo, fechaDeEntrega, "
                + "precioInicial, estado, mililitroResina, pesoGramos, anchoPulgadas, id_cliente) "
                + "VALUES (?,?,?,?,?,?,?,?,?)";

                try(Connection conn = conexionDB.conexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setString(1, trabajo.getCodigoTrabajo());
                    ps.setString(2, trabajo.getTipo());
                    ps.setDate(3, trabajo.getFechaDeEntrega() != null ? Date.valueOf(trabajo.getFechaDeEntrega()) : null);
                    ps.setInt(4, trabajo.getPrecioInicial());
                    ps.setString(5, trabajo.getEstado());

                    if (trabajo instanceof Resina) {
                        Resina r = (Resina) trabajo;

                        ps.setInt(6, r.getMililitroResina());
                        ps.setNull(7, java.sql.Types.NUMERIC);
                        ps.setNull(8, java.sql.Types.NUMERIC);
                        
                    } else if ( trabajo instanceof Filamento) {

                        Filamento f = (Filamento) trabajo;

                        ps.setNull(6, java.sql.Types.NUMERIC);
                        ps.setInt(7, f.getPesoGramos());
                        ps.setNull(8, java.sql.Types.NUMERIC);
                        
                    } else if (trabajo instanceof GranFormato) {
                        GranFormato g = (GranFormato) trabajo;

                        ps.setNull(6, java.sql.Types.NUMERIC);
                        ps.setNull(7, java.sql.Types.NUMERIC);
                        ps.setInt(8, g.getAnchoPulgadas());
                        
                    } else {

                        ps.setNull(6, java.sql.Types.NUMERIC);
                        ps.setNull(7, java.sql.Types.NUMERIC);
                        ps.setNull(8, java.sql.Types.NUMERIC);
  
                        
                    }

                    ps.setInt(9, trabajo.getIdCliente());
                    
                } catch (Exception e) {
                    System.out.println("error al insertar los datos:" + e.getMessage());
                
                } return false;
    } 
    
}
