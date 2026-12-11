package com.impresora3d;

import com.model.Cliente;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.TextField;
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

    private TextField txtId; 

    
    private TextField txtNombre;
    private TextField txtCorreo;
    private TextField txtTelefono;
    private TableView<Cliente> tablaClientes;
    private final ObservableList<Cliente> listaClientes;
 
    public ClienteModalView() {
        this(FXCollections.observableArrayList());
    }

    public ClienteModalView(ObservableList<Cliente> clientesExistentes) {
        this.listaClientes = clientesExistentes != null
                ? clientesExistentes
                : FXCollections.observableArrayList();
        this.stage = new Stage();
        inicializarUI();
    }

    private void inicializarUI(){
        stage.setTitle("Gestión y Selección de Cliente");
        stage.initModality(Modality.APPLICATION_MODAL);
        GridPane form = new GridPane();

        form.setHgap(10);
        form.setVgap(10);

        txtId = new TextField();
        txtId.setPromptText("Ej: 1");
        txtNombre = new TextField();
        txtNombre.setPromptText("Nombre completo");
        txtCorreo = new TextField();
        txtCorreo.setPromptText("correo@ejemplo.com");
        txtTelefono = new TextField();
        txtTelefono.setPromptText("+56912345678");

        form.add(new Label("ID Cliente:"), 0, 0);
        form.add(txtId, 1, 0);
        form.add(new Label("Nombre:"), 0, 1);
        form.add(txtNombre, 1, 1);
        form.add(new Label("Correo:"), 0, 2);
        form.add(txtCorreo, 1, 2);
        form.add(new Label("Teléfono:"), 0, 3);
        form.add(txtTelefono, 1, 3);

        Button btnagregar = new Button("agregar a la lista");
        btnagregar.setOnAction( e -> agregarCliente());
        Button btnUsarSeleccionado = new Button("Traspasar al Formulario");
        btnUsarSeleccionado.setOnAction(e -> confirmarSeleccion());

        HBox botones = new HBox(10, btnagregar, btnUsarSeleccionado);

        tablaClientes = new TableView<>(listaClientes);
        tablaClientes.setPrefHeight(180);

        TableColumn<Cliente, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Cliente, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Cliente, String> colCorreo = new TableColumn<>("Correo");
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));

        tablaClientes.getColumns().addAll(colId, colNombre, colCorreo);

        VBox root = new VBox(12, new Label("Seleccione o registre un cliente:"), form, botones, tablaClientes);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 460, 420));
    }

    private void agregarCliente(){
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String nombre = txtNombre.getText().trim();
            String Correo = txtCorreo.getText().trim();
            String telefono = txtTelefono.getText().trim();

            if (id <= 0 || nombre.isBlank() || Correo.isBlank()) {
                mostaralerta("Validación", "ID mayor a 0, nombre y correo son obligatorios.");
                return;
                
            }

            Cliente nuevo  = new Cliente(nombre, telefono, Correo);
            listaClientes.add(nuevo);
            tablaClientes.getSelectionModel().select(nuevo);
            txtId.clear();
            txtNombre.clear();
            txtTelefono.clear();
            txtCorreo.clear();

            
        } catch (NumberFormatException e) {
        mostaralerta("Dato inválido", "El ID del cliente debe ser un número entero.");

        }


    }

    private  void confirmarSeleccion(){
        Cliente elegido = tablaClientes.getSelectionModel().getSelectedItem();
        if (elegido == null) {
            mostaralerta("Sin selección", "Selecciona un cliente de la tabla antes de traspasar.");
            return;
            
        }
        this.clienteSeleccionado = elegido;
        stage.close();
    }

    public Cliente mostrarYesperar(){
        stage.showAndWait();
        return clienteSeleccionado;
    }
    private void mostaralerta(String titulo, String mensaje){
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();

    }
    

        
    }







