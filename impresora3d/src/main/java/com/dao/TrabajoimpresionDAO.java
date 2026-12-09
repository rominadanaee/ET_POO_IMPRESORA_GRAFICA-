package com.dao;

import java.util.ArrayList;

import com.model.TrabajoImpresion;

public interface  TrabajoimpresionDAO {

    boolean insertar(TrabajoImpresion trabajo);
    ArrayList<TrabajoImpresion> ObtenerTodos();
    ArrayList<TrabajoImpresion> obtenerClientes(int idCliente );
    boolean Actualizar(TrabajoImpresion trabajo);
    boolean eliminar(int id );
    boolean exiteCodigo (String codigoTrabajo);
    int contarActivosPorTipo(String tipo);

    
}
