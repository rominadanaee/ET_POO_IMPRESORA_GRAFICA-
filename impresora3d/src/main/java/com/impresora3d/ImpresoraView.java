package com.impresora3d;


import java.util.Optional;

import com.controller.ClienteController;
import com.controller.ImpresoraController;
import com.model.Cliente;
import com.model.TrabajoImpresion;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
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
    private final FilteredList<TrabajoImpresion> listafiltrada;
    private final ObservableList<Cliente> listaClientes;
    private ComboBox<String> cmbFiltroTipo;
    private Label lblMensajes;

    public ImpresoraView() {
        this.controller = new ImpresoraController();
        this.clienteController = new ClienteController();
        this.listaTrabajos = FXCollections.observableArrayList();
        this.listafiltrada = new FilteredList<>(listaTrabajos, p -> true);
        this.listaClientes = FXCollections.observableArrayList();
    }

    public Scene crearEscena() {
        VBox panelTabla = crearPanelTabla();
        VBox.setVgrow(panelTabla, Priority.ALWAYS);

        Button btnNuevo = new Button("Nuevo Trabajo");
        Button btnEditar = new Button("Editar");
        Button btnEliminar = new Button("Eliminar");
        Button btnRefrescar = new Button("Refrescar");

        btnNuevo.setOnAction(e -> abrirModalTrabajo(null));
        btnEditar.setOnAction(e -> abrirModalEdicion());
        btnEliminar.setOnAction(e -> accionEliminar());
        btnRefrescar.setOnAction(e -> recargarTodo());

        HBox barraAcciones = new HBox(10, btnNuevo, btnEditar, btnEliminar, btnRefrescar);
        lblMensajes = new Label("Listo");
        lblMensajes.setWrapText(true);

        VBox raiz = new VBox(14, barraAcciones, panelTabla, lblMensajes);
        raiz.setPadding(new Insets(20));
        recargarTodo();

        return new Scene(raiz, 1000, 560);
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
        for (Cliente c : listaClientes) {

            if (c.getId() == idCliente) {
                return c.getNombreCompleto();
            }
        }
        return "";
    }

    private void recargarTodo() {
        listaClientes.setAll(clienteController.obtenerClientes());
        listaTrabajos.setAll(controller.obtenerTrabajos());
    }

    private void abrirModalTrabajo(TrabajoImpresion trabajoAEditar) {
        VentanaSecundaria modal = new VentanaSecundaria(controller, clienteController, trabajoAEditar);
        if (modal.mostrarYesperar()) {
            recargarTodo();
            lblMensajes.setText(trabajoAEditar == null
                    ? "Trabajo registrado con éxito."
                    : "Trabajo actualizado con éxito.");
        }
    }

    private void abrirModalEdicion() {
        TrabajoImpresion seleccionado = tablaImpresiones.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensajes.setText("Seleccione un trabajo de la tabla para editar.");
            mostrarAlerta("Selección requerida", "Seleccione un trabajo de la tabla para editar.");
            return;
        }
        abrirModalTrabajo(seleccionado);
    }

    private void accionEliminar() {
        TrabajoImpresion seleccionado = tablaImpresiones.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensajes.setText("Selecciona uno primero.");
            mostrarAlerta("Selección requerida", "Seleccione un trabajo de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que deseas eliminar el trabajo " + seleccionado.getCodigoTrabajo() + "?");

        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            lblMensajes.setText("Eliminación cancelada.");
            return;
        }

        boolean listo = controller.eliminarTrabajo(seleccionado.getId());
        if (listo) {
            recargarTodo();
            lblMensajes.setText(controller.getUltimoMensaje());
        } else {
            lblMensajes.setText(controller.getUltimoMensaje());
            mostrarAlerta("No se pudo eliminar", controller.getUltimoMensaje());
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