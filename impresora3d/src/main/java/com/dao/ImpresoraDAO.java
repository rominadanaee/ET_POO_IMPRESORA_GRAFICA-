package com.dao;

import java.sql.Connection;
import java.sql.Date;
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

public class ImpresoraDAO implements TrabajoImpresionDAO {

    private String UltimoError = "";

    public String getUltimoError(){
        return UltimoError;
    }
    
    @Override
    public boolean insertar(TrabajoImpresion trabajo) {
        String sql = "INSERT INTO impresora (codigoTrabajo, tipo, fechaDeEntrega, "
                + "precioInicial, estado, mililitroResina, pesoGramos, anchoPulgadas, id_cliente) "
                + "VALUES (?,?,?,?,?,?,?,?,?)";

        try (Connection conn = conexionDB.conexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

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
            } else if (trabajo instanceof Filamento) {
                Filamento f = (Filamento) trabajo;
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setDouble(7, f.getPesoGramos());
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
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("error al insertar los datos: " + e.getMessage());
            return false;
        }
    }

    @Override
    public ArrayList<TrabajoImpresion> ObtenerTodos() {
        ArrayList<TrabajoImpresion> lista = new ArrayList<>();
        String sql = "SELECT id, codigoTrabajo, tipo, fechaDeEntrega, precioInicial, estado, "
                + "mililitroResina, pesoGramos, anchoPulgadas, id_cliente "
                + "FROM impresora ORDER BY id DESC";

        try (Connection conn = conexionDB.conexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String codigo = rs.getString("codigoTrabajo");
                String tipo = rs.getString("tipo");
                Date sqlFecha = rs.getDate("fechaDeEntrega");
                LocalDate fecha = sqlFecha != null ? sqlFecha.toLocalDate() : null;
                int precioInicial = rs.getInt("precioInicial");
                String estado = rs.getString("estado");
                int idCliente = rs.getInt("id_cliente");

                if ("Resina".equalsIgnoreCase(tipo)) {
                    int ml = rs.getInt("mililitroResina");
                    lista.add(new Resina(id, codigo, fecha, precioInicial, estado, idCliente, ml));
                } else if ("Filamento".equalsIgnoreCase(tipo)) {
                    double gramos = rs.getDouble("pesoGramos");
                    lista.add(new Filamento(id, codigo, fecha, precioInicial, estado, idCliente, gramos));
                } else if ("GranFormato".equalsIgnoreCase(tipo) || "Gran formato".equalsIgnoreCase(tipo)) {
                    int pulgadas = rs.getInt("anchoPulgadas");
                    lista.add(new GranFormato(id, codigo, fecha, precioInicial, estado, idCliente, pulgadas));
                }
            }
        } catch (SQLException e) {
            System.out.println("error al seleccionar los datos: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(TrabajoImpresion trabajo) {
        String sql = "UPDATE impresora SET codigoTrabajo = ?, tipo = ?, fechaDeEntrega = ?, "
                + "precioInicial = ?, estado = ?, mililitroResina = ?, pesoGramos = ?, "
                + "anchoPulgadas = ?, id_cliente = ? WHERE id = ?";

        try (Connection conn = conexionDB.conexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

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
            } else if (trabajo instanceof Filamento) {
                Filamento f = (Filamento) trabajo;
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setDouble(7, f.getPesoGramos());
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
            ps.setInt(10, trabajo.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("error al actualizar el trabajo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM impresora WHERE id = ?";

        try (Connection conn = conexionDB.conexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("error al eliminar: " + e.getMessage());
            return false;
        }
    }

    @Override
    public int contarActivosPorTipo(String tipo) {
        String sql = "SELECT COUNT(*) FROM impresora WHERE LOWER(tipo) = LOWER(?) AND LOWER(estado) <> LOWER('Entregado')";

        try (Connection conn = conexionDB.conexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tipo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("error al contar activos por tipo: " + e.getMessage());
        }
        return 0;
    }
}