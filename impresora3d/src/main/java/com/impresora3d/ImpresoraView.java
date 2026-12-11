package com.impresora3d;


import com.controller.ClienteController;
import com.controller.ImpresoraController;
import com.model.Cliente;
import com.model.Filamento;
import com.model.GranFormato;
import com.model.Resina;
import com.model.TrabajoImpresion;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;


public class ImpresoraView {

    private ImpresoraController controller;
    private ClienteController clienteController;

    private ObservableList<TrabajoImpresion> listaTrabajos;
    private TextField txtBuscar;
    private TableView<TrabajoImpresion> tablaImpresiones;

    private ComboBox<String> cmbTipo;
    private TextField txtCodigoTrabajo;
    private DatePicker txtFechaDeEntrega;
    private TextField txtPrecioInicial;
    private ComboBox<String> txtEstado;
    private ComboBox<String> cmbFiltroTipo;
    private FilteredList<TrabajoImpresion> listafiltrada;

    
    private ComboBox<Cliente> cmbCliente;

    private VBox panelResina;
    private TextField txtMililitroResina;

    private VBox panelFilamento;
    private TextField txtPesoGramos;

    private VBox panelGranFormato;
    private TextField txtAnchoPulgadas;

    private Label lblMensajes;

    private int idSeleccionado = -1;

    public ImpresoraView() {
        this.controller = new ImpresoraController();
        this.clienteController = new ClienteController();
        this.listaTrabajos = FXCollections.observableArrayList();
        this.listafiltrada = new FilteredList<>(listaTrabajos, p -> true);
    }

    public Scene crearEscena() {
        VBox panelFormulario = crearPanelFormulario();
        VBox panelTabla = crearPanelTabla();

        HBox.setHgrow(panelTabla, Priority.ALWAYS);
        HBox raiz = new HBox(20, panelFormulario, panelTabla);
        raiz.setPadding(new Insets(20));

        cargarClientes();
        cargarDatosEnTabla();

        return new Scene(raiz, 1000, 560);
    }

    private VBox crearPanelFormulario() {
        Label lblTitulo = new Label("Gestion de Trabajos de Impresion");
        lblTitulo.setStyle("-fx-font-size: 17px; -fx-font-weight: bold;");

        txtCodigoTrabajo = new TextField();
        txtCodigoTrabajo.setPromptText("Ej: TRB-001");

        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("Resina", "Filamento", "GranFormato");
        cmbTipo.setValue("Resina");
        cmbTipo.setMaxWidth(Double.MAX_VALUE);

        txtFechaDeEntrega = new DatePicker();
        txtFechaDeEntrega.setMaxWidth(Double.MAX_VALUE);
        
        txtPrecioInicial = new TextField();
        txtPrecioInicial.setPromptText("Ej: 15000");

        txtEstado = new ComboBox<>();
        txtEstado.getItems().addAll("Pendiente", "En proceso", "Entregado");
        txtEstado.setValue("Pendiente");

       
        cmbCliente = new ComboBox<>();
        cmbCliente.setPromptText("elige un cliente");
        cmbCliente.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(cmbCliente, Priority.ALWAYS);

        Button btnNuevoCliente = new Button("+");
        btnNuevoCliente.setOnAction(e -> abrirVentanaClientes());

        HBox filaCliente = new HBox(8, cmbCliente, btnNuevoCliente);

        txtMililitroResina = new TextField();
        txtMililitroResina.setPromptText("Ej: 120");
        panelResina = new VBox(6, new Label("Resina (ml)"), txtMililitroResina);

        txtAnchoPulgadas = new TextField();
        txtAnchoPulgadas.setPromptText("Ej: 24");
        panelGranFormato = new VBox(6, new Label("Ancho (pulgadas):"), txtAnchoPulgadas);

        txtPesoGramos = new TextField();
        txtPesoGramos.setPromptText("Ej: 500");
        panelFilamento = new VBox(6, new Label("Peso (gramos):"), txtPesoGramos);

        actualizarVisibilidadTipo();
        cmbTipo.setOnAction(e -> actualizarVisibilidadTipo());

        Button btnGuardar = new Button("Guardar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");

        btnGuardar.setOnAction(e -> accionGuardar());
        btnActualizar.setOnAction(e -> accionActualizar());
        btnEliminar.setOnAction(e -> accionEliminar());
        btnLimpiar.setOnAction(e -> accionLimpiar());

        HBox filaBotones = new HBox(8, btnGuardar, btnActualizar, btnEliminar, btnLimpiar);

        lblMensajes = new Label("Listo");
        lblMensajes.setWrapText(true);

        VBox panel = new VBox(8, lblTitulo,
                new Label("Codigo del trabajo:"), txtCodigoTrabajo,
                new Label("Tipo:"), cmbTipo,
                new Label("Fecha de entrega:"), txtFechaDeEntrega,
                new Label("Precio incial ($):"), txtPrecioInicial,
                new Label("Estado:"), txtEstado,
                new Label("Cliente:"), filaCliente,
                panelResina, panelFilamento, panelGranFormato, filaBotones, lblMensajes);
        panel.setPrefWidth(330);
        return panel;
    }

    private VBox crearPanelTabla() {

        txtBuscar = new TextField();
        txtBuscar.setPromptText("buscar por codigo tipo o trabajo");
        HBox.setHgrow(txtBuscar, Priority.ALWAYS);

        cmbFiltroTipo = new ComboBox<>();
        cmbFiltroTipo.getItems().addAll("Todos", "Resina", "Filamento", "GranFormato");
        cmbFiltroTipo.setValue("Todos");

        HBox barraFiltros = new HBox(8, txtBuscar, cmbFiltroTipo);

        txtBuscar.textProperty().addListener((obs, viejo, nuevo) -> aplicarFiltroCombinado());
        cmbFiltroTipo.setOnAction(e -> aplicarFiltroCombinado());
            tablaImpresiones = new TableView<>();
            tablaImpresiones.setItems(listafiltrada);

            TableColumn<TrabajoImpresion, Number> colID = new TableColumn<>("ID"); 
            colID.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()));

            TableColumn<TrabajoImpresion, String> colCodigo = new TableColumn<>("Codigo");  

            colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigoTrabajo()));
            TableColumn<TrabajoImpresion, String> colTipo = new TableColumn<>("Tipo");

            colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
            TableColumn<TrabajoImpresion, String> colFecha = new TableColumn<>("Entrega");

            colFecha.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFechaDeEntrega() 
            != null ? c.getValue().getFechaDeEntrega().toString() : "" ));

            TableColumn<TrabajoImpresion, String> colEstado = new TableColumn<>("Estado");
            colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));

            TableColumn<TrabajoImpresion, Number> colPrecioInicial = new TableColumn<>("Precio Total");
            colPrecioInicial.setCellValueFactory( c -> new SimpleIntegerProperty(c.getValue().calcularPrecio()));

            TableColumn<TrabajoImpresion,   String> colCliente = new TableColumn<>("Cliente");
            colCliente.setCellValueFactory( c -> new SimpleStringProperty(BuscarNombreCliente (c.getValue().getIdCliente())));
            colCliente.setPrefWidth(150);

        tablaImpresiones.getColumns().add(colID);
        tablaImpresiones.getColumns().add(colCodigo);
        tablaImpresiones.getColumns().add(colTipo);
        tablaImpresiones.getColumns().add(colFecha);
        tablaImpresiones.getColumns().add(colEstado);
        tablaImpresiones.getColumns().add(colPrecioInicial);
        tablaImpresiones.getColumns().add(colCliente);

        tablaImpresiones.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {

            if ( seleccionado != null ) {
                llenarFormulario(seleccionado);
            }
        });

        VBox.setVgrow(tablaImpresiones, Priority.ALWAYS);
        return new  VBox(8, barraFiltros, tablaImpresiones);
    }

    private void aplicarFiltroCombinado(){

        String filtroTexto = txtBuscar.getText() == null ? "" : txtBuscar.getText().toLowerCase().trim();
        String tipoelegido = cmbFiltroTipo.getValue();

        listafiltrada.setPredicate( item -> {
            boolean coincideTipo = tipoelegido == null ||
                "todos".equalsIgnoreCase(tipoelegido) ||
                (item.getTipo() != null && item.getTipo().equalsIgnoreCase(tipoelegido));
            boolean coincideTexto = filtroTexto.isEmpty() ||
                (item.getCodigoTrabajo() != null && item.getCodigoTrabajo().toLowerCase().contains(filtroTexto))||
                (item.getTipo() != null && item.getTipo().toLowerCase().contains(filtroTexto) )||
                (item.getEstado() != null && item.getEstado().toLowerCase().contains(filtroTexto));

                return coincideTipo && coincideTexto;
        });

    }

    private String BuscarNombreCliente (int idCliente) {
        for (Cliente c : cmbCliente.getItems()) {

            if (c.getId() == idCliente) {
                return c.getNombreCompleto();
            }
        }
        return "";
    }

    private void actualizarVisibilidadTipo(){
        String tipo = cmbTipo.getValue();

        boolean esResina = "Resina".equals(tipo);
        boolean esFilamneto = "Filamento".equals(tipo);
        boolean esGranFormato = "GranFormato".equals(tipo);

        panelResina.setVisible(esResina);
        panelResina.setManaged(esResina);

        panelFilamento.setVisible(esFilamneto);
        panelFilamento.setManaged(esFilamneto);
        
        panelGranFormato.setVisible(esGranFormato);
        panelGranFormato.setManaged(esGranFormato);
    }

    private void cargarClientes(){
        cmbCliente.getItems().setAll(clienteController.obtenerClientes());
    }

    private void cargarDatosEnTabla(){
        listaTrabajos.setAll(controller.obtenerTrabajos());
    }

    private void llenarFormulario(TrabajoImpresion t) {
        this.idSeleccionado =t.getId();
        
        txtCodigoTrabajo.setText(t.getCodigoTrabajo());
        txtFechaDeEntrega.setValue(t.getFechaDeEntrega());
        txtPrecioInicial.setText(String.valueOf(t.getPrecioInicial()));
        txtEstado.setValue(t.getEstado());

        cmbCliente.setValue(null);

        for(Cliente c: cmbCliente.getItems()) {
            if (c.getId() == t.getIdCliente()) {
                cmbCliente.setValue(c);
                
            }
        }

        txtMililitroResina.clear();
        txtPesoGramos.clear();
        txtAnchoPulgadas.clear();

        if ( t instanceof Resina) {

            Resina r = (Resina) t;
            cmbTipo.setValue("Resina");
            txtMililitroResina.setText(String.valueOf(r.getMililitroResina()));
            
        } else if ( t instanceof Filamento) {
            Filamento f = (Filamento) t;
            cmbTipo.setValue("Filamento");
            txtPesoGramos.setText(String.valueOf(f.getPesoGramos()));
        } else if (t instanceof GranFormato) {
            GranFormato g = (GranFormato) t;
            cmbTipo.setValue("GranFormato");
            txtAnchoPulgadas.setText(String.valueOf(g.getAnchoPulgadas()));
        }
        actualizarVisibilidadTipo();
        lblMensajes.setText("Trabajo seleccionado");
    }

    private void accionGuardar(){



            if (txtFechaDeEntrega.getValue() == null) {
                lblMensajes.setText("Selecciona una fecha de entrega");
                mostrarAlerta("Dato Faltante", "Debe seleccionar una fecha de entrega");
                return;
                
            }

            if (cmbCliente.getValue() == null) {
                lblMensajes.setText("Selecciona un cliente ");
                mostrarAlerta("dato faltante ", "debe seleccionar una fecha de entrega");
                return;
            }



            boolean listo = controller.insertarImpresion(txtCodigoTrabajo.getText(), cmbTipo.getValue(), txtFechaDeEntrega.getValue().toString(),
            txtPrecioInicial.getText(), txtEstado.getValue(), String.valueOf(cmbCliente.getValue().getId()),
            txtMililitroResina.getText(), txtAnchoPulgadas.getText(), txtPesoGramos.getText());

            if(listo){
                accionLimpiar();
                cargarDatosEnTabla();
                lblMensajes.setText("Guardado con Exito!!");
            }else{
                lblMensajes.setText(controller.getUltimoMensaje());
                mostrarAlerta("No se pudo guardar", controller.getUltimoMensaje());
            }
    }

    private void accionActualizar(){
        if(idSeleccionado == -1){
            lblMensajes.setText("seleccione un id");
            mostrarAlerta("Selección requerida", "Seleccione un trabajo de la tabla para actualizar.");
            return;
        }
        if (txtFechaDeEntrega.getValue() == null) {
            mostrarAlerta("Dato faltante", "Debe seleccionar una fecha de entrega.");
            return;
        }
        if (cmbCliente.getValue() == null) {
            mostrarAlerta("Dato faltante", "Debe seleccionar un cliente.");
            return;
        }

        boolean listo = controller.actualizarTrabajo(idSeleccionado, txtCodigoTrabajo.getText(), cmbTipo.getValue(), txtFechaDeEntrega.getValue().toString(),
            txtPrecioInicial.getText(), txtEstado.getValue(), String.valueOf(cmbCliente.getValue().getId()),
            txtMililitroResina.getText(), txtAnchoPulgadas.getText(), txtPesoGramos.getText());

            if(listo){
                accionLimpiar();
                cargarDatosEnTabla();
                lblMensajes.setText("Datos actualizaods!!");
            }else{
                lblMensajes.setText("Error al actualizar");
                mostrarAlerta("No se pudo actualizar", controller.getUltimoMensaje());
            }
    }

    private void accionEliminar() {
        if (idSeleccionado == -1) {
            lblMensajes.setText("Selecciona uno primero.");
            mostrarAlerta("Selección requerida", "Seleccione un trabajo de la tabla para eliminar.");
            return;
        }

        boolean listo = controller.eliminarTrabajo(idSeleccionado);
        if (listo) {
            accionLimpiar();
            cargarDatosEnTabla();
            lblMensajes.setText(controller.getUltimoMensaje());
        } else {
            lblMensajes.setText(controller.getUltimoMensaje());
            mostrarAlerta("No se pudo eliminar", controller.getUltimoMensaje());
        }
    }

    private void accionLimpiar(){
        idSeleccionado = -1;
        txtCodigoTrabajo.clear();
        cmbTipo.setValue("Resina");
        txtPrecioInicial.clear();
        txtFechaDeEntrega.setValue(null);
        txtMililitroResina.clear();
        txtEstado.setValue("Pendiente");
        cmbCliente.setValue(null);
        txtMililitroResina.clear();
        txtAnchoPulgadas.clear();
        txtPesoGramos.clear();
        actualizarVisibilidadTipo();
        tablaImpresiones.getSelectionModel().clearSelection();
        lblMensajes.setText("todo listo!!");
    }
    private void abrirVentanaClientes() {
    ClienteModalView modal = new ClienteModalView(cmbCliente.getItems());
    Cliente seleccionado = modal.mostrarYesperar();



    cargarClientes();
    if (seleccionado != null) {
        for(Cliente c: cmbCliente.getItems()){
            if (c.getId() == seleccionado.getId()) {
                cmbCliente.getSelectionModel().select(c);
            }
        }

        lblMensajes.setText("Cliente seleccionado" + seleccionado.getNombreCompleto());
    
        
    }

    if (seleccionado != null) {
        if (!cmbCliente.getItems().contains(seleccionado)) {
            cmbCliente.getItems().add(seleccionado);
        }
        cmbCliente.getSelectionModel().select(seleccionado);
        lblMensajes.setText("Cliente seleccionado: " + seleccionado.getNombreCompleto());
    }

}

private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
