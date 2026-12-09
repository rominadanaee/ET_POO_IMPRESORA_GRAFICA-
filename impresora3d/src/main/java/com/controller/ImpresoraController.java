package com.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.time.format.DateTimeParseException;
import com.dao.ImpresoraDAO;
import com.model.Filamento;
import com.model.GranFormato;
import com.model.Resina;
import com.model.TrabajoImpresion;

public class ImpresoraController {
    private ImpresoraDAO impresoraDAO = new ImpresoraDAO();

    public boolean insertarImpresion(String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String anchoPulgadasTxt, String pesoGramosTxt) {
        TrabajoImpresion trabajo = armarTrabajo(0, codigoTrabajo, tipo, fechaDeEntrega, precioInicialTxt,
                estado, id_cliente, mililitroResinaTxt, anchoPulgadasTxt, pesoGramosTxt);
        return trabajo != null && impresoraDAO.insertar(trabajo);
    }

    public ArrayList<TrabajoImpresion> obtenerTrabajos() {
        return impresoraDAO.Obtenertodos();
    }

    public boolean actualizarTrabajo(int id, String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String anchoPulgadasTxt, String pesoGramosTxt) {
        if (id <= 0) {
            return false;
        }
        TrabajoImpresion trabajo = armarTrabajo(id, codigoTrabajo, tipo, fechaDeEntrega, precioInicialTxt,
                estado, id_cliente, mililitroResinaTxt, anchoPulgadasTxt, pesoGramosTxt);
        return trabajo != null && impresoraDAO.actualizar(trabajo);
    }

    public boolean eliminarTrabajo(int id) {
        return id > 0 && impresoraDAO.eliminar(id);
    }

    private TrabajoImpresion armarTrabajo(int id, String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String anchoPulgadasTxt, String pesoGramosTxt){
                try {
                    if (codigoTrabajo == null || codigoTrabajo.isBlank()
                            || tipo == null || fechaDeEntrega == null || fechaDeEntrega.isBlank()
                            || estado == null || estado.isBlank()
                            || precioInicialTxt == null || id_cliente == null){
                        return null;
                    }
                    LocalDate fecha = LocalDate.parse(fechaDeEntrega.trim());
                    int precio = Integer.parseInt(precioInicialTxt.trim());
                    int idCliente = Integer.parseInt(id_cliente.trim());
                    if (precio <= 0 || idCliente <= 0) {
                        return null;
                    }

                    TrabajoImpresion trabajo;
                    if ("resina".equalsIgnoreCase(tipo)) {
                        if (mililitroResinaTxt == null) {
                            return  null;
                            
                        }
                        int ml = Integer.parseInt(mililitroResinaTxt.trim());
                        if (ml <= 0) {
                            return null;
                        }
                        trabajo = new Resina(codigoTrabajo.trim(), fecha, precio, estado.trim(), idCliente, ml);
                    } else if ("Filamento".equalsIgnoreCase(tipo)) {
                        if (pesoGramosTxt == null) {
                            return null;
                            
                        }
                        int gramos = Integer.parseInt(pesoGramosTxt.trim());
                        if (gramos <= 0) {
                            return null;
                        }
                        
                        trabajo = new Filamento(codigoTrabajo.trim(), fecha, precio, estado.trim(), idCliente, gramos);
                    
                    }else if ("GranFormato".equalsIgnoreCase(tipo)) {
                        if (anchoPulgadasTxt == null) {
                            return null;
                            
                        }
                        int pulgadas = Integer.parseInt(anchoPulgadasTxt.trim());
                        if (pulgadas <= 0) {
                            return null;
                        }
                        trabajo = new GranFormato(codigoTrabajo.trim(), fecha, precio, estado.trim(), idCliente, pulgadas);
                    } else {
                        return null;
                    }
                    trabajo.setId(id);
                    return trabajo;
                } catch (NumberFormatException | DateTimeParseException e) {
                    System.out.println("Dato invalido: " + e.getMessage());
                    return null;
                }
            }
}