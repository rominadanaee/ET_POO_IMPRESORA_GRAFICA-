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
        String sql = "INSERT INTO impresora (codigoTrabajo, tipo, fechaDeEntrega,"
                + "precioInicial, estado, mililitroResina, durezaS, pesoGramos, colorFilamento, anchoPulgadas, materialSoporte, id_cliente) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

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
                ps.setInt(7, r.getDurezaS());
                ps.setNull(8, java.sql.Types.NUMERIC);
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setNull(10, java.sql.Types.NUMERIC);
                ps.setNull(11, java.sql.Types.VARCHAR);
            } else if (trabajo instanceof Filamento) {
                Filamento f = (Filamento) trabajo;
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setNull(7, java.sql.Types.NUMERIC);
                ps.setDouble(8, f.getPesoGramos());
                ps.setString(9, f.getColorFilamento());
                ps.setNull(10, java.sql.Types.NUMERIC);
                ps.setNull(11, java.sql.Types.VARCHAR);
            } else if (trabajo instanceof GranFormato) {
                GranFormato g = (GranFormato) trabajo;
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setNull(7, java.sql.Types.NUMERIC);
                ps.setNull(8, java.sql.Types.NUMERIC);
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setInt(10, g.getAnchoPulgadas());
                ps.setString(11, g.getMatrerialSoporte());
            } else {
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setNull(7, java.sql.Types.NUMERIC);
                ps.setNull(8, java.sql.Types.NUMERIC);
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setNull(10, java.sql.Types.NUMERIC);
                ps.setNull(11, java.sql.Types.VARCHAR);
            }

            ps.setInt(12, trabajo.getIdCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("error al insertar los datos: " + e.getMessage());
            UltimoError = e.getMessage();
            return false;
        }
    }

    @Override
    public ArrayList<TrabajoImpresion> ObtenerTodos() {
        ArrayList<TrabajoImpresion> lista = new ArrayList<>();
        String sql = "SELECT id, codigoTrabajo, tipo, fechaDeEntrega, precioInicial, estado, "
                + "mililitroResina, durezaS, pesoGramos, colorFilamento, anchoPulgadas, materialSoporte, id_cliente "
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
                    int dureza = rs.getInt("durezaS");
                    lista.add(new Resina(id, codigo, fecha, precioInicial, estado, idCliente, ml, dureza));
                } else if ("Filamento".equalsIgnoreCase(tipo)) {
                    double gramos = rs.getDouble("pesoGramos");
                    String color = rs.getString("colorFilamento");
                    lista.add(new Filamento(id, codigo, fecha, precioInicial, estado, idCliente, gramos, color));
                } else if ("GranFormato".equalsIgnoreCase(tipo) || "Gran formato".equalsIgnoreCase(tipo)) {
                    int pulgadas = rs.getInt("anchoPulgadas");
                    String material = rs.getString("materialSoporte");
                    lista.add(new GranFormato(id, codigo, fecha, precioInicial, estado, idCliente, pulgadas, material));
                }
            }
        } catch (SQLException e) {
            System.out.println("error al seleccionar los datos: " + e.getMessage());
            UltimoError = e.getMessage();
        }
        return lista;
    }

    @Override
    public boolean actualizar(TrabajoImpresion trabajo) {
        String sql = "UPDATE impresora SET codigoTrabajo = ?, tipo = ?, fechaDeEntrega = ?, "
                + "precioInicial = ?, estado = ?, mililitroResina = ?, durezaS = ?, pesoGramos = ?, colorFilamento = ?,"
                + "anchoPulgadas = ?, materialSoporte = ?, id_cliente = ? WHERE id = ?"; 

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
                ps.setInt(7, r.getDurezaS());
                ps.setNull(8, java.sql.Types.NUMERIC);
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setNull(10, java.sql.Types.NUMERIC);
                ps.setNull(11, java.sql.Types.VARCHAR);
            } else if (trabajo instanceof Filamento) {
                Filamento f = (Filamento) trabajo;
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setNull(7, java.sql.Types.NUMERIC);
                ps.setDouble(8, f.getPesoGramos());
                ps.setString(9, f.getColorFilamento());
                ps.setNull(10, java.sql.Types.NUMERIC);
                ps.setNull(11, java.sql.Types.VARCHAR);
            } else if (trabajo instanceof GranFormato) {
                GranFormato g = (GranFormato) trabajo;
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setNull(7, java.sql.Types.NUMERIC);
                ps.setNull(8, java.sql.Types.NUMERIC);
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setInt(10, g.getAnchoPulgadas());
                ps.setString(11, g.getMatrerialSoporte());
            } else {
                ps.setNull(6, java.sql.Types.NUMERIC);
                ps.setNull(7, java.sql.Types.NUMERIC);
                ps.setNull(8, java.sql.Types.NUMERIC);
                ps.setNull(9, java.sql.Types.VARCHAR);
                ps.setNull(10, java.sql.Types.NUMERIC);
                ps.setNull(11, java.sql.Types.VARCHAR);
            }

            ps.setInt(12, trabajo.getIdCliente());
            ps.setInt(13, trabajo.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("error al actualizar el trabajo: " + e.getMessage());
            UltimoError = e.getMessage();
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM impresora WHERE id = ?";

        try(Connection conn = conexionDB.conexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("error al eliminar: " + e.getMessage());
            UltimoError = e.getMessage();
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