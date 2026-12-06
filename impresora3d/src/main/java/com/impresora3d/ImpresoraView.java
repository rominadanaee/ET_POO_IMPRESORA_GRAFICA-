package com.impresora3d;

import com.controller.ImpresoraController;
import com.model.TrabajoImpresion;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class ImpresoraView {

    private ImpresoraController controller;
    //falta el cliente controller lol
    private TableView<TrabajoImpresion> tablaImpresiones;

    private ComboBox<String> cmbTipo;
    private TextField txtCodigoTrabajo;
    private DatePicker fechaDeEntrega;
    private TextField txtPrecioInicial;
    private ComboBox<String> estado;

    private TextField txtNombreCliente;
    private TextField txtTelefono;
    private TextField txtCorreo;

    private VBox panelResina;
    private TextField txtMililitroResina;

    private VBox panelFilamento;
    private TextField txtPesoGramos;

    private VBox panelGranFormato;
    private TextField txtAnchoPulgadas;

}
