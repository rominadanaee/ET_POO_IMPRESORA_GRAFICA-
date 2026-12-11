package com;

import com.impresora3d.ImpresoraView;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        ImpresoraView vistaPrincipal = new ImpresoraView();
        primaryStage.setTitle("Sistema de Gestión - Taller de Impresión 3D");
        primaryStage.setScene(vistaPrincipal.crearEscena());
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}