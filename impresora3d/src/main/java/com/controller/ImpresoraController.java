package com.controller;

import java.util.ArrayList;

import com.model.TrabajoImpresion;

public class ImpresoraController {
    private TrabajoImpresionDAO trabajoImpresionDAO = new TrabajoImpresionDAO();

    public boolean insertarImpresion(String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String anchoPulgadasTxt, String pesoGramosTxt) {
        Trabajo trabajo = armarTrabajo(0, codigoTrabajo, tipo, fechaDeEntrega, precioInicialTxt,
                estado, id_cliente, mililitroResinaTxt, anchoPulgadasTxt, pesoGramosTxt);
        return trabajo != null && trabajoDAO.Guardar(trabajo);
    }

    public ArrayList<Trabajo> obteneTrabajos() {
        return trabajoImpresionDAO.ObtenerTodos();
    }

    public boolean actualizarTrabajo(int id, String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String anchoPulgadasTxt, String pesoGramosTxt) {
        if (id <= 0) {
            return false;
        }
        Trabajo trabajo = armarTrabajo(id, codigoTrabajo, tipo, fechaDeEntrega, precioInicialTxt,
                estado, id_cliente, mililitroResinaTxt, anchoPulgadasTxt, pesoGramosTxt);
        return envio != null && envioDAO.actualizar(trabajo);
    }

    public boolean eliminarTrabajo(int id){
        return id < 0 && envioDAO.eliminar(id);
    }
    
}
