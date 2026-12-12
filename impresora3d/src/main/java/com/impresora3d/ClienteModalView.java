package com.impresora3d;

import com.controller.ClienteController;
import com.model.Cliente;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ClienteModalView {

    private final Stage stage;
    private Cliente clienteSeleccionado;

    private final ClienteController clienteController;

    private TextField txtNombre;
    private TextField txtCorreo;
    private TextField txtTelefono;
    private TableView<Cliente> tablaClientes;
    private final ObservableList<Cliente> listaClientes;

    public ClienteModalView() {
        this(FXCollections.observableArrayList());
    }

    public ClienteModalView(ObservableList<Cliente> clientesExistentes) {
        this.clienteController = new ClienteController();
        this.listaClientes = clientesExistentes != null
                ? clientesExistentes
                : FXCollections.observableArrayList();
        this.stage = new Stage();
        inicializarUI();
    }

    private void inicializarUI() {
        stage.setTitle("Gestión y Selección de Cliente");
        stage.initModality(Modality.APPLICATION_MODAL);
        GridPane form = new GridPane();

        form.setHgap(10);
        form.setVgap(10);

        txtNombre = new TextField();
        txtNombre.setPromptText("Nombre completo");
        txtNombre.setTextFormatter(
                new TextFormatter<String>(c -> c.getControlNewText().matches("[\\p{L} ]{0,50}") ? c : null));

        txtCorreo = new TextField();
        txtCorreo.setPromptText("correo@ejemplo.com");

        txtTelefono = new TextField();
        txtTelefono.setPromptText("12345678");
        txtTelefono
                .setTextFormatter(new TextFormatter<String>(c -> c.getControlNewText().matches("\\d{0,8}") ? c : null));

        HBox telefonBox = new HBox(5, new Label("+56 9"), txtTelefono);
        telefonBox.setAlignment(Pos.CENTER_LEFT);

        Label lblAyudaCorreo = new Label(
                "Correo válido: @gmail.com, @outlook.com, @hotmail.com, @yahoo.com o @icloud.com");
        lblAyudaCorreo.setWrapText(true);

        form.add(new Label("Nombre:"), 0, 0);
        form.add(txtNombre, 1, 0);
        form.add(new Label("Correo:"), 0, 1);
        form.add(txtCorreo, 1, 1);
        form.add(new Label("Teléfono:"), 0, 2);
        form.add(telefonBox, 1, 2);

        Button btnagregar = new Button("agregar a la lista");
        btnagregar.setOnAction(e -> agregarCliente());
        Button btnUsarSeleccionado = new Button("Traspasar al Formulario");
        btnUsarSeleccionado.setOnAction(e -> confirmarSeleccion());

        HBox botones = new HBox(10, btnagregar, btnUsarSeleccionado);

        tablaClientes = new TableView<>(listaClientes);
        tablaClientes.setPrefHeight(180);

        TableColumn<Cliente, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Cliente, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));

        TableColumn<Cliente, String> colCorreo = new TableColumn<>("Correo");
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));

        TableColumn<Cliente, String> colTelefono = new TableColumn<>("Telefono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("numero"));

        tablaClientes.getColumns().addAll(colId, colNombre, colCorreo, colTelefono);

        VBox root = new VBox(12, new Label("Seleccione o registre un cliente:"), form, lblAyudaCorreo, botones,
                tablaClientes);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 460, 460));
    }

    private void agregarCliente() {
        try {

            String nombre = txtNombre.getText().trim();
            String Correo = txtCorreo.getText().trim();
            String telefono = txtTelefono.getText().trim();

            boolean guardar = clienteController.registrarCliente(nombre, telefono, Correo);
            if (!guardar) {
                mostaralerta("No se pudo guardar", clienteController.getUltimoMensaje());
                return;
            }

            listaClientes.setAll(clienteController.obtenerClientes());
            if (!listaClientes.isEmpty()) {
                tablaClientes.getSelectionModel().select(0);
                ;
            }

            txtNombre.clear();
            txtTelefono.clear();
            txtCorreo.clear();

        } catch (NumberFormatException e) {
            mostaralerta("Dato inválido", "El ID del cliente debe ser un número entero.");

        }

    }

    private void confirmarSeleccion() {
        Cliente elegido = tablaClientes.getSelectionModel().getSelectedItem();
        if (elegido == null) {
            mostaralerta("Sin selección", "Selecciona un cliente de la tabla antes de traspasar.");
            return;

        }
        this.clienteSeleccionado = elegido;
        stage.close();
    }

    public Cliente mostrarYesperar() {
        stage.showAndWait();
        return clienteSeleccionado;
    }

    private void mostaralerta(String titulo, String mensaje) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();

    }
}