package com.dao;

import java.util.ArrayList;

import com.model.TrabajoImpresion;

public interface TrabajoImpresionDAO {

    boolean insertar(TrabajoImpresion trabajo);
    ArrayList<TrabajoImpresion> ObtenerTodos();
    boolean actualizar(TrabajoImpresion trabajo);
    boolean eliminar(int id);
    int contarActivosPorTipo(String tipo);

    String getUltimoError();



    
}
