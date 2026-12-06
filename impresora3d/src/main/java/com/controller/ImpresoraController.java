package com.controller;

import java.util.ArrayList;

import com.dao.ImpresoraDAO;
import com.dao.trabajoImpresionDAO;
import com.model.TrabajoImpresion;

public class ImpresoraController {
    private ImpresoraDAO impresoraDAO = new ImpresoraDAO();

    public boolean insertarImpresion(String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String anchoPulgadasTxt, String pesoGramosTxt) {
        TrabajoImpresion trabajo = armarTrabajo(0, codigoTrabajo, tipo, fechaDeEntrega, precioInicialTxt,
                estado, id_cliente, mililitroResinaTxt, anchoPulgadasTxt, pesoGramosTxt);
        return trabajo != null && impresoraDAO.Guardar(trabajo);
    }

    public ArrayList<TrabajoImpresion> obtenerTrabajos() {
        return impresoraDAO.ObtenerTodos();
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

    public boolean eliminarTrabajo(int id){
        return id > 0 && impresoraDAO.eliminar(id);
    }
}
