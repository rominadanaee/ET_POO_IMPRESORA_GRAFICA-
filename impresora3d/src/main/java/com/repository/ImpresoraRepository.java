
package com.repository;

import java.util.ArrayList;
import com.dao.ImpresoraDAO;
import com.dao.TrabajoImpresionDAO;
import com.model.TrabajoImpresion;

public class ImpresoraRepository {

    public static final int CUPO_MAX_RESINA = 3;
    public static final int CUPO_MAX_FILAMENTO = 5;
    public static final int CUPO_MAX_GRAN_FORMATO = 2;

    private final TrabajoImpresionDAO trabajoImpresionDAO;

    public ImpresoraRepository() {
        this.trabajoImpresionDAO = new ImpresoraDAO();
    }
    
    public String getUltimoError() {
        return trabajoImpresionDAO.getUltimoError();
    }

    public int obtenerCupoMaximo(String tipo) {
        if ("Resina".equalsIgnoreCase(tipo)) {
            return CUPO_MAX_RESINA;
        } else if ("Filamento".equalsIgnoreCase(tipo)) {
            return CUPO_MAX_FILAMENTO;
        } else if ("GranFormato".equalsIgnoreCase(tipo) || "Gran formato".equalsIgnoreCase(tipo)) {
            return CUPO_MAX_GRAN_FORMATO;
        }
        return 0;
    }

    public int contarActivosPorTipo(String tipo) {
        return trabajoImpresionDAO.contarActivosPorTipo(tipo);
    }

    public boolean hayCupoDisponible(String tipo) {
        int cupoMax = obtenerCupoMaximo(tipo);
        if (cupoMax <= 0) {
            return false;
        }
        int activos = trabajoImpresionDAO.contarActivosPorTipo(tipo);
        return activos < cupoMax;
    }

    public boolean registrarTrabajo(TrabajoImpresion trabajo) {
        if (trabajo == null || !hayCupoDisponible(trabajo.getTipo())) {
            return false;
        }
        return trabajoImpresionDAO.insertar(trabajo);
    }

    public ArrayList<TrabajoImpresion> obtenerTodos() {
        return trabajoImpresionDAO.ObtenerTodos();
    }

    public boolean actualizarTrabajo(TrabajoImpresion trabajo) {
        if (trabajo == null || trabajo.getId() <= 0) {
            return false;
        }

        TrabajoImpresion anterior = null;
        for (TrabajoImpresion t : trabajoImpresionDAO.ObtenerTodos()) {
            if (t.getId() == trabajo.getId()) {
                anterior = t;
                break;
            }
        }

        boolean quedaActivo = !"Entregado".equalsIgnoreCase(trabajo.getEstado());
        if (quedaActivo && anterior != null) {
            boolean eraActivo = !"Entregado".equalsIgnoreCase(anterior.getEstado())
                    && anterior.getTipo().equalsIgnoreCase(trabajo.getTipo());
            int activos = trabajoImpresionDAO.contarActivosPorTipo(trabajo.getTipo());
            int maximo = obtenerCupoMaximo(trabajo.getTipo());
            int activosV = eraActivo ? activos : activos + 1;

        if (activosV > maximo) {
                return false;
            }
        } else if (quedaActivo && anterior == null && !hayCupoDisponible(trabajo.getTipo())) {
            return false;
        }

        return trabajoImpresionDAO.actualizar(trabajo);
        }

    public boolean eliminarTrabajo(int id) {
        return id > 0 && trabajoImpresionDAO.eliminar(id);
    }
}