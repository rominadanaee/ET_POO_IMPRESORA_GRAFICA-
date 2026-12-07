package com.impresora3d;

import javax.swing.Box;

import com.controller.ImpresoraController;
import com.model.TrabajoImpresion;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ImpresoraView {

    private ImpresoraController controller;
    // falta el cliente controller lol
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

    private Label lblMensajes;

    private int idSeleccionado = -1;

    public ImpresoraView(){
        this.controller = mew ImpresoraController();
    }

    public scene crearEscena(){
        VBox panelFormulario = crearPanelFormulario();
        Vbox panelTabla = crearPanelTabla();

        HBox.setHgrow(panelFormulario, Priority.ALWAYS);
        HBox raiz = new Box(20, panelFormulario, panelTabla)
        raiz.setPadding(new Insets(20));

        cargarDatosEnTabla();

        return new Scene(raiz, 1000, 560)
    }

    private Vbox crearPanelFormulario() {
        Label lblTitulo = new Label("Gestion de Trabajos de Imprecion");
        lblTitulo.setStyle("-fx-font-size: 17px; -fx-font-weight: bold;");

        txtCodigoTrabajo = new TextField();
        txtCodigoTrabajo.setPromptText("Ej: TRB-001");

        cmbTipo = new ComboBox<>();
        cmdTipo.getItems().addAll("Resina", "Filamento");
        cmdTipo.setValue("Resina");
        cmdTipo.setMaxWidth(Double.MAX_VALUE);

        txtFechaDeEntrega = new TextField();
        txtPrecioInicial.setPromptText("Ej: 15000");

        txtEstado = new TextField();
        txtEstado.setPromptText("Ej: Pendiente");

        txtIdCliente = new TextField();
        txtIdCliente.setPromptText("Ej: 1");

        txtMililitroResina = new TextField();
        txtMililitroResina.setPromptText("Ej: 250");
        panelResina = new VBox(6, new Label("Mililitros de resina:"), txtMililitroResina);

        txtPesoGramos = new TextField();
        txtPesoGramos.setPromptText("Ej: 500");
        panelFilamento = new VBox(6, new Label("Peso (gramos):"), txtPesoGramos);

        actualizarVisibilidadTipo();
        cmdTipo.setOnAction(e -> actualizarVisibilidadTipo());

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
                new Label("ID cliente:"), txtIdCliente,

                panelResina, panelFilamento, panelGranFormato, filaBotones, lblMensajes);
        panel.setPrefWidth(330);
        return panel;
    }
}
