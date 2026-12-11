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

    public String getUltimoMensaje(){
        return ultimoMensaje;
    
    }

        
    public boolean insertarImpresion(String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String anchoPulgadasTxt, String pesoGramosTxt) {
        TrabajoImpresion trabajo = armarTrabajo(0, codigoTrabajo, tipo, fechaDeEntrega, precioInicialTxt,
                estado, id_cliente, mililitroResinaTxt, anchoPulgadasTxt, pesoGramosTxt);
        if (trabajo == null) {
            return false;
        }

        if ( !impresoraRepository.hayCupoDisponible(trabajo.getTipo())) {
            ultimoMensaje = "no de pudo registar alcanzo el cupo maximo de trabajos";
            return false;
        }
        boolean ok = impresoraRepository.registrarTrabajo(trabajo);

        ultimoMensaje =ok
        ? "Trabajo registrado con exito"
        : "error en oracle al guardar" + impresoraRepository.getUltimoError();
        return ok;

    }

    
    public ArrayList<TrabajoImpresion> obtenerTrabajos() {
        return impresoraRepository.obtenerTodos();
    }

    public boolean actualizarTrabajo(int id, String codigoTrabajo, String tipo, String fechaDeEntrega,
            String precioInicialTxt, String estado, String id_cliente,
            String mililitroResinaTxt, String anchoPulgadasTxt, String pesoGramosTxt) {
        if (id <= 0) { 
            ultimoMensaje = "Seleccione un trabajo de la tabla antes de actualizar.";
            return false;
        }
        TrabajoImpresion trabajo = armarTrabajo(id, codigoTrabajo, tipo, fechaDeEntrega, precioInicialTxt,
                estado, id_cliente, mililitroResinaTxt, anchoPulgadasTxt, pesoGramosTxt);
        if (trabajo == null) {
            return false;
        }
        boolean ok = impresoraRepository.actualizarTrabajo(trabajo);
        ultimoMensaje = ok
          ? "Trabajo actualizado con éxito."
                : "No se pudo actualizar el trabajo en la base de datos." + impresoraRepository.getUltimoError();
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
            String mililitroResinaTxt, String anchoPulgadasTxt, String pesoGramosTxt){
                try {
                    if (codigoTrabajo == null || codigoTrabajo.isBlank()
                            || tipo == null || fechaDeEntrega == null || fechaDeEntrega.isBlank()
                            || estado == null || estado.isBlank()) {
                       ultimoMensaje = "Complete todos los campos obligatorios (código, tipo, fecha y estado).";
                return null;
                         
                    }
                    LocalDate fecha = LocalDate.parse(fechaDeEntrega.trim());
                    int precio = Integer.parseInt(precioInicialTxt.trim());
                    int idCliente = Integer.parseInt(id_cliente.trim());
                    if (precio <= 0 || idCliente <= 0) {
                        ultimoMensaje = "El precio inicial y el cliente deben ser mayores a 0." + impresoraRepository.getUltimoError();
                        return null;
                    }

                    TrabajoImpresion trabajo;
                    if ("resina".equalsIgnoreCase(tipo)) {
                        int ml = Integer.parseInt(mililitroResinaTxt != null ? mililitroResinaTxt.trim() : "");
                        if (ml <= 0) {
                            ultimoMensaje = "Los mililitros de resina deben ser mayores a 0.";
                            return null;
                        }
                        trabajo = new Resina(codigoTrabajo.trim(), fecha, precio, estado.trim(), idCliente, ml);
                    } else if ("Filamento".equalsIgnoreCase(tipo)) {
                        int gramos = Integer.parseInt(pesoGramosTxt.trim());
                        if (gramos <= 0) {
                          ultimoMensaje = "El peso en gramos del filamento debe ser mayor a 0.";
                            return null;
                        }
                        trabajo = new Filamento(codigoTrabajo.trim(), fecha, precio, estado.trim(), idCliente, gramos);
                    }else if ("GranFormato".equalsIgnoreCase(tipo)) {
                        int pulgadas = Integer.parseInt(anchoPulgadasTxt.trim());
                        if (pulgadas <= 0) {
                            ultimoMensaje = "El ancho en pulgadas debe ser mayor a 0." + impresoraRepository.getUltimoError();
                            return null;
                        }
                        trabajo = new GranFormato(codigoTrabajo.trim(), fecha, precio, estado.trim(), idCliente, pulgadas);
                    } else {
                        ultimoMensaje = "Tipo de trabajo no válido: " + tipo;
                        return null;
                    }
                    trabajo.setId(id);
                    return trabajo;
                } catch (DateTimeParseException  e) {
                    System.out.println("Dato invalido: " + e.getMessage());
                    ultimoMensaje = "Fecha inválida. Seleccione una fecha válida en el calendario.";
                    return null;
                }
                catch(NumberFormatException e){
                    System.out.println("Dato numerico invalido:" + e.getMessage());
                    ultimoMensaje = e.getMessage();
                    return  null;

                }
                catch(IllegalArgumentException e)    {
                    System.out.println("validacion del modelo" + e.getMessage());
                    return null;

                }
            }
}