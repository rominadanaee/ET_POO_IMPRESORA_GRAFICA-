package com.dao;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import com.database.conexionDB;
import com.model.Filamento;
import com.model.GranFormato;
import com.model.Resina;
import com.model.TrabajoImpresion;

public class ImpresoraDAO {

    public boolean Insertar (TrabajoImpresion trabajo){

        String sql = "INSERT INTO impresora (CodigoTrabajo, tipo, fechaDeEntrega, 
        precioInicial, estado, mililitroResina, pesoGramos, Anchopulgadas,id_cliente )" + "VALUES (?,?,?,?,?,?,?,?, ?)";

        try( Connection conn = conexionDB.ObtenetenerConexion();
         PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, trabajo.getCodigoTrabajo());
            ps.setString(2, trabajo.getTipo());
            ps.setString(3, trabajo.getFechaDeEntrega());
            ps.setString(4, trabajo.getPrecioInicial());
            ps.setString(5, trabajo.getEstado());

            if (trabajo instanceof Resina) {
                Resina r = (Resina) trabajo;
                ps.setInt(6, r.getMililitroResina());
                ps.setNull(7, java.sql.Types.NUMERIC);
                ps.setNull(8, java.sql.Types.NUMERIC);
                
            } else if (trabajo instanceof Filamento) {
                Filamento f = (Filamento) trabajo;
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setInt(7, f.getPesoGramos());
                ps.setNull(8, java.sql.Types.NUMERIC);

                
            } else if ( trabajo instanceof GranFormato ) {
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
            return  ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            System.out.println("error al insertar los datos:" + e.getMessage());
            return  false;
    
        }
    }

    public ArrayList <TrabajoImpresion> ObtenerTodos() {

        ArrayList<TrabajoImpresion> lista = new  ArrayList<>();

        String sql = "SELECT id, CodigoTrabajo, tipo, fechaDeEntrega, precioInicial, estado, mililitroResina, 
        pesoGramos, anchoPulgadas, id_cliente" + " FROM impresora ORDER BY id DESC";

        try(Connection conn = conexionDB.ObtenetenerConexion(); 
        PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery() ) {

            while (rs.next()) {

                int id = rs.getInt("id");
                String codigo = rs.getString("codigo");
                String tipo = rs.getString("tipo");
                int fechaDeEntrega = rs.getInt("fechaDeEntrega");
                LocalDate fecha = rs.getInt("fecha").toLocalDate();
                int precioInicial = rs.getInt("precioinicial");
                String estado = rs.getInt("estado");
                int idCliente =  rs.getInt("idCliente");

                if ("Resina".equalsIgnoreCase(tipo)) {
                    int ml = rs.getInt("mililitroResina");
                    lista.add(new Resina(codigo, fecha, precioInicial, estado, idCliente, ml));

                    
                } else if ("Filamento".equalsIgnoreCase(tipo)) {
                    int gramos = rs.getInt("pesoGramos");
                    lista.add(new Filamento(codigo, fecha, precioInicial, estado, idCliente, gramos));
                    
                } else if ("Granformato".equalsIgnoreCase(tipo)) {
                    int pulgadas = rs.getInt("Anchopulgadas");
                    lista.add(new GranFormato(codigo, fecha, precioInicial, estado, idCliente, pulgadas));
                    
                }

                
            }
            
        } catch (Exception e) {
            System.out.println("error al selecionar datos:" + e.getMessage());
        }
        return lista;


    }

    public  boolean actualizar(TrabajoImpresion trabajo){

        String sql = "UPDATE SET impresora CodigoTrabajo = ?, tipo =?, fechaDeEntrega=?, 
        precioInicial=? , estado = ?, mililitrosResina = ?, pesoGramos =?, Anchopulgadas =?,id_cliente =?" +" WHERE id = ?";

        try(Connection conn = conexionDB.obtenetenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, trabajo.getCodigoTrabajo());
            ps.setString(2, trabajo.getTipo());
            ps.setInt(3, trabajo.getFechaDeEntrega());
            ps.setInt(4, trabajo.getPrecioInicial());
            ps.setString(5, trabajo.getEstado());

            if (trabajo instanceof Resina) {
                Resina r = (Resina) trabajo;
                ps.setInt(6, r.getMililitroResina());
                ps.setNull(7, java.sql.Types.NUMERIC);
                ps.setNull(8, java.sql.Types.NUMERIC);
                
            } else if (trabajo instanceof Filamento) {
                Filamento f = (Filamento) trabajo;
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setInt(7, f.getPesoGramos());
                ps.setNull(8, java.sql.Types.NUMERIC);

                
            } else if ( trabajo instanceof GranFormato ) {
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
            ps.setInt(10.trabajo.getId());

            return ps.executeUpdate() >  0;


            
        } catch (Exception e) {
            System.out.println("error al actualizar los datos:" + e.getMessage());
            return  false;
        }
    }

    public boolean eliminar(int id){
        String sql = "DELETE FROM impresora WHERE id = ?" 

        try ( Connection conn = conexionDB.ObtenetenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return  ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            System.out.println("error al eliminar los datos:" + e.getMessage());
        }
    }
    
}

