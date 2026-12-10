package com.model;

import java.time.LocalDate;

public interface  TrabajoIdentificable {

    int getId();
    void setId(int id);

    String getCodigoTrabajo();
    void setCodigoTrabajo(String codigoTrabajo);

    LocalDate getFechaDeEntrega();
    void setFechaDeEntrega(LocalDate fechaDeEntrega);


    int getIdCliente();
    void setIdCliente(int idCliente);



    int getPrecioInicial();
    void setPrecioInicial(int precioInicial);



    String getEstado();
    void setEstado(String estado);


    
}
