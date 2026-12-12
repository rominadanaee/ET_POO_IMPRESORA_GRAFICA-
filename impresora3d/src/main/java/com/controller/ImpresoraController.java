package com.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.time.format.DateTimeParseException;
import com.model.Filamento;
import com.model.GranFormato;
import com.model.Resina;
import com.model.TrabajoImpresion;
import com.repository.ImpresoraRepository;

public class ImpresoraController {

    private ImpresoraRepository impresoraRepository = new ImpresoraRepository();
    private String ultimoMensaje = "";

    public String getUltimoMensaje() {
        return ultimoMensaje;

    }

    public boolean insertarImpresion(String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String durezaSTxt, String anchoPulgadasTxt, String materialSoporteTxt, String pesoGramosTxt, String colorFilamentoTxt) {
        TrabajoImpresion trabajo = armarTrabajo(0, codigoTrabajo, tipo, fechaDeEntrega, precioInicialTxt,
                estado, id_cliente, mililitroResinaTxt, durezaSTxt, anchoPulgadasTxt, materialSoporteTxt, pesoGramosTxt, colorFilamentoTxt);
        if (trabajo == null) {
            return false;
        }

        if (!impresoraRepository.hayCupoDisponible(trabajo.getTipo())) {
            ultimoMensaje = "no de pudo registar alcanzo el cupo maximo de trabajos";
            return false;
        }
        boolean ok = impresoraRepository.registrarTrabajo(trabajo);

        ultimoMensaje = ok
                ? "Trabajo registrado con exito"
                : "error en oracle al guardar" + impresoraRepository.getUltimoError();
        return ok;

    }

    public ArrayList<TrabajoImpresion> obtenerTrabajos() {
        return impresoraRepository.obtenerTodos();
    }

    public boolean actualizarTrabajo(int id, String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String durezaSTxt, String anchoPulgadasTxt, String materialSoporteTxt, String pesoGramosTxt, String colorFilamentoTxt) {
        if (id <= 0) {
            ultimoMensaje = "Seleccione un trabajo de la tabla antes de actualizar.";
            return false;
        }
        TrabajoImpresion trabajo = armarTrabajo(id, codigoTrabajo, tipo, fechaDeEntrega, precioInicialTxt,
                estado, id_cliente, mililitroResinaTxt, durezaSTxt, anchoPulgadasTxt, materialSoporteTxt, pesoGramosTxt, colorFilamentoTxt);
        if (trabajo == null) {
            return false;
        }
        boolean ok = impresoraRepository.actualizarTrabajo(trabajo);
        ultimoMensaje = ok
                ? "Trabajo actualizado con éxito."
                : "No se pudo actualizar. Revisa si el cupo de ese tipo está lleno. "+ impresoraRepository.getUltimoError();
        return ok;
    }

    public boolean eliminarTrabajo(int id) {
        if (id <= 0) {
            ultimoMensaje = "Seleccione un trabajo de la tabla antes de eliminar.";
            return false;
        }
        boolean ok = impresoraRepository.eliminarTrabajo(id);
        ultimoMensaje = ok
                ? "Trabajo eliminado con éxito."
                : "No se pudo eliminar el trabajo en la base de datos." + impresoraRepository.getUltimoError();
        return ok;
    }

    private TrabajoImpresion armarTrabajo(int id, String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String durezaSTxt, String anchoPulgadasTxt, String materialSoporteTxt, String pesoGramosTxt, String colorFilamentoTxt) {
        try {
            if (codigoTrabajo == null || codigoTrabajo.isBlank()
                    || tipo == null || fechaDeEntrega == null || fechaDeEntrega.isBlank()
                    || estado == null || estado.isBlank()) {
                ultimoMensaje = "Complete todos los campos obligatorios (código, tipo, fecha y estado).";
                return null;

            }
            String codigo = codigoTrabajo.trim().toUpperCase();
            if (!codigo.matches("[A-Z]{1,3}-\\d{3}")) {
                ultimoMensaje = "El codigo debe tener de 1 a 3 letras, un guion y 3 numeros (ej: PSI-002). Maximo 7 caracteres.";
                return null;
            }

            LocalDate fecha = LocalDate.parse(fechaDeEntrega.trim());
            int precio;
            try {
                precio = Integer.parseInt(precioInicialTxt.trim());

            } catch (NumberFormatException | NullPointerException e) {
                ultimoMensaje = "Error solo se aceptan caracteres numericos en precio inicial";
                return null;
            }

            int idCliente = Integer.parseInt(id_cliente.trim());
            if (precio <= 0 || idCliente <=0) {
                ultimoMensaje = "El precio inicial y el cliente deben ser mayores a 0.";
                return null;
            }
            
            TrabajoImpresion trabajo;
            if ("resina".equalsIgnoreCase(tipo)) {
                int ml;
                int dureza;
                try {
                    ml = Integer.parseInt(mililitroResinaTxt.trim());
                    dureza = Integer.parseInt(durezaSTxt.trim());
                } catch (NumberFormatException | NullPointerException e) {
                    ultimoMensaje = "Error solo se aceptan caracteres numéricos enteros en mililitros de resina y dureza";
                    return null;
                }

                if (ml <= 0 || dureza <= 0) {
                    ultimoMensaje = "Los mililitros de resina y dureza deben ser mayores a 0.";
                    return null;
                }
                trabajo = new Resina(codigo, fecha, precio, estado.trim(), idCliente, ml, dureza);
            } else if ("Filamento".equalsIgnoreCase(tipo)) {
                double gramos;
                try {
                    gramos = Double.parseDouble(pesoGramosTxt.trim().replace(',', '.'));
                } catch (NumberFormatException | NullPointerException e) {
                    ultimoMensaje = "Error solo se aceptan caracteres numericos y decimales con (,) en peso (gramos)";
                    return null;
                }
                if (gramos <= 0) {
                    ultimoMensaje = "El peso en gramos del filamento debe ser mayor a 0.";
                    return null;
                }
                if(colorFilamentoTxt == null || colorFilamentoTxt.isBlank()){
                    ultimoMensaje = "debe ingresar el color del filamento";
                    return null;
                }

                trabajo = new Filamento(codigo, fecha, precio, estado.trim(), idCliente, gramos, colorFilamentoTxt.trim());
            } else if ("GranFormato".equalsIgnoreCase(tipo)) {
                int pulgadas;
                try {
                    pulgadas = Integer.parseInt(anchoPulgadasTxt.trim());
                } catch (NumberFormatException | NullPointerException e) {
                    ultimoMensaje = "Error solo se aceptan caracteres numéricos enteros en Ancho (pulgadas)";
                    return null;
                }
                if (pulgadas <= 0) {
                    ultimoMensaje = "El ancho en pulgadas debe ser mayor a 0.";
                    return null;
                }
                if(materialSoporteTxt == null || materialSoporteTxt.isBlank()){
                    ultimoMensaje = "debe ingresar el material de soporte";
                }
                trabajo = new GranFormato(codigo, fecha, precio, estado.trim(), idCliente, pulgadas, materialSoporteTxt.trim());
            } else {
                ultimoMensaje = "Tipo de trabajo no válido: " + tipo;
                return null;
            }

            trabajo.setId(id);
            return trabajo;
        } catch (DateTimeParseException e) {
            System.out.println("Dato invalido: " + e.getMessage());
            ultimoMensaje = "Fecha inválida. Seleccione una fecha válida en el calendario.";
            return null;
        } catch (NumberFormatException e) {
            System.out.println("Dato numerico invalido:" + e.getMessage());
            ultimoMensaje = "Seleccione un cliente antes de guardar";
            return null;

        } catch (IllegalArgumentException e) {
            System.out.println("validacion del modelo" + e.getMessage());
            ultimoMensaje = e.getMessage();
            return null;

        }
    }
}