package com.impresora3d;

import com.controller.ClienteController;
import com.controller.ImpresoraController;
import com.model.Cliente;
import com.model.Filamento;
import com.model.GranFormato;
import com.model.Resina;
import com.model.TrabajoImpresion;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class VentanaSecundaria {

    private final Stage stage;
    private final ImpresoraController controller;
    private final ClienteController clienteController;
    private final TrabajoImpresion trabajoEditar;
    private boolean exito = false;

    private ComboBox<String> cmbTipo;
     private TextField txtCodigoTrabajo;
    private DatePicker txtFechaDeEntrega;
    private TextField txtPrecioInicial;
    private ComboBox<String> txtEstado;

    private ComboBox<Cliente> cmbCliente;

    private VBox panelResina;
    private TextField txtMililitroResina;
    private TextField txtDurezaS;

    private VBox panelFilamento;
    private TextField txtPesoGramos;
    private TextField txtColorFilamento;

    private VBox panelGranFormato;
    private TextField txtAnchoPulgadas;
    private TextField txtMaterialSoporte;

    private Label lblMensajes;

    public VentanaSecundaria(ImpresoraController controller, ClienteController clienteController, TrabajoImpresion trabajoEditar){
        this.controller = controller;
        this.clienteController = clienteController;
        this.trabajoEditar = trabajoEditar;
        this.stage = new Stage();
        inicializando();
    }

    private void inicializando(){
        stage.setTitle(trabajoEditar == null ? "nuevo trabajo de impresion" : "editar trabajo de impresiom");
        stage.initModality(Modality.APPLICATION_MODAL);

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
        cmbCliente.getItems().setAll(clienteController.obtenerClientes());

        Button btnNuevoCliente = new Button("+");
        btnNuevoCliente.setOnAction(e -> abrirVentanaClientes());

        HBox filaCliente = new HBox(8, cmbCliente, btnNuevoCliente);

        txtMililitroResina = new TextField();
        txtMililitroResina.setPromptText("Ej: 120");
        txtDurezaS = new TextField();
        txtDurezaS.setPromptText("ej: 80");
        panelResina = new VBox(6, new Label("Resina (ml): "), txtMililitroResina, new Label("Dureza Shore: "), txtDurezaS);

        txtPesoGramos = new TextField();
        txtPesoGramos.setPromptText("Ej: 500");
        txtColorFilamento = new TextField();
        txtColorFilamento.setPromptText("ej: rosado");
        panelFilamento = new VBox(6, new Label("Peso (gramos):"), txtPesoGramos, new Label("color filamento: "), txtColorFilamento);

        txtAnchoPulgadas = new TextField();
        txtAnchoPulgadas.setPromptText("Ej: 24");
        txtMaterialSoporte = new TextField();
        txtMaterialSoporte.setPromptText("ej: vinilo");
        panelGranFormato = new VBox(6, new Label("Ancho (pulgadas):"), txtAnchoPulgadas, new Label("material soporte: "), txtMaterialSoporte);

        cmbTipo.setOnAction(e -> actualizarVisibilidadTipo());

        if(trabajoEditar != null){
            cargarTrabajoEnFormulario(trabajoEditar);
        }

        actualizarVisibilidadTipo();
        Button btnGuardar = new Button(trabajoEditar == null ? "Guardar" : "Actualizar");
        Button btnCancelar = new Button("Cancelar");
        btnGuardar.setOnAction(e -> guardarOActualizar());
        btnCancelar.setOnAction(e -> stage.close());

        HBox filaBotones = new HBox(10, btnGuardar, btnCancelar);
        lblMensajes = new Label("Complete los datos del trabajo");
        lblMensajes.setWrapText(true);

        VBox root = new VBox(8,
                new Label("Código del trabajo:"), txtCodigoTrabajo,
                new Label("Tipo:"), cmbTipo,
                new Label("Fecha de entrega:"), txtFechaDeEntrega,
                new Label("Precio inicial ($):"), txtPrecioInicial,
                new Label("Estado:"), txtEstado,
                new Label("Cliente:"), filaCliente,
                panelResina, panelFilamento, panelGranFormato,
                filaBotones, lblMensajes);
                root.setPadding(new Insets(16));
            stage.setScene(new Scene(root, 380, 560));
        }

    private void cargarTrabajoEnFormulario(TrabajoImpresion t) {
        txtCodigoTrabajo.setText(t.getCodigoTrabajo());
        txtCodigoTrabajo.setDisable(true);
        txtFechaDeEntrega.setValue(t.getFechaDeEntrega());
        txtPrecioInicial.setText(String.valueOf(t.getPrecioInicial()));
        txtEstado.setValue(t.getEstado());

        for (Cliente c : cmbCliente.getItems()) {
            if (c.getId() == t.getIdCliente()) {
                cmbCliente.setValue(c);
                break;
            }
        }

        if (t instanceof Resina) {
            Resina r = (Resina) t;
            cmbTipo.setValue("Resina");
            txtMililitroResina.setText(String.valueOf(r.getMililitroResina()));
            txtDurezaS.setText(String.valueOf(r.getDurezaS()));
        } else if (t instanceof Filamento) {
            Filamento f = (Filamento) t;
            cmbTipo.setValue("Filamento");
            txtPesoGramos.setText(String.valueOf(f.getPesoGramos()));
            txtColorFilamento.setText(f.getColorFilamento());
        } else if (t instanceof GranFormato) {
            GranFormato g = (GranFormato) t;
            cmbTipo.setValue("GranFormato");
            txtAnchoPulgadas.setText(String.valueOf(g.getAnchoPulgadas()));
            txtMaterialSoporte.setText(g.getMatrerialSoporte());
        }
    }

    private void actualizarVisibilidadTipo() {
        String tipo = cmbTipo.getValue();
        boolean esResina = "Resina".equals(tipo);
        boolean esFilamento = "Filamento".equals(tipo);
        boolean esGranFormato = "GranFormato".equals(tipo);

        panelResina.setVisible(esResina);
        panelResina.setManaged(esResina);

        panelFilamento.setVisible(esFilamento);
        panelFilamento.setManaged(esFilamento);

        panelGranFormato.setVisible(esGranFormato);
        panelGranFormato.setManaged(esGranFormato);
    }

    private void guardarOActualizar() {
        if (txtFechaDeEntrega.getValue() == null) {
            lblMensajes.setText("Selecciona una fecha de entrega.");
            mostrarAlerta("Dato faltante", "Debe seleccionar una fecha de entrega.");
            return;
        }

        if (cmbCliente.getValue() == null) {
            lblMensajes.setText("Selecciona un cliente.");
            mostrarAlerta("Dato faltante", "Debe seleccionar un cliente.");
            return;
        }

        boolean ok;
        if (trabajoEditar == null) {
            ok = controller.insertarImpresion(
                    txtCodigoTrabajo.getText(),
                    cmbTipo.getValue(),
                    txtFechaDeEntrega.getValue().toString(),
                    txtPrecioInicial.getText(),
                    txtEstado.getValue(),
                    String.valueOf(cmbCliente.getValue().getId()),
                    txtMililitroResina.getText(),
                    txtDurezaS.getText(),
                    txtAnchoPulgadas.getText(),
                    txtMaterialSoporte.getText(),
                    txtPesoGramos.getText(),
                    txtColorFilamento.getText());
        } else {
            ok = controller.actualizarTrabajo(
                    trabajoEditar.getId(),
                    txtCodigoTrabajo.getText(),
                    cmbTipo.getValue(),
                    txtFechaDeEntrega.getValue().toString(),
                    txtPrecioInicial.getText(),
                    txtEstado.getValue(),
                    String.valueOf(cmbCliente.getValue().getId()),
                    txtMililitroResina.getText(),
                    txtDurezaS.getText(),
                    txtAnchoPulgadas.getText(),
                    txtMaterialSoporte.getText(),
                    txtPesoGramos.getText(),
                    txtColorFilamento.getText());
        }

        if (ok) {
            exito = true;
            stage.close();
        } else {
            lblMensajes.setText(controller.getUltimoMensaje());
            mostrarAlerta("No se pudo guardar", controller.getUltimoMensaje());
        }
    }

    private void abrirVentanaClientes() {
        ClienteModalView modal = new ClienteModalView(cmbCliente.getItems());
        Cliente seleccionado = modal.mostrarYesperar();
        cmbCliente.getItems().setAll(clienteController.obtenerClientes());
        if (seleccionado != null) {
            for (Cliente c : cmbCliente.getItems()) {
                if (c.getId() == seleccionado.getId()) {
                    cmbCliente.getSelectionModel().select(c);
                    break;
                }
            }
        }
    }

    public boolean mostrarYesperar() {
        stage.showAndWait();
        return exito;
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
