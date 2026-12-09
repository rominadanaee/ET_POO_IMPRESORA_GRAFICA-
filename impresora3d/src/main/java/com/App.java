package com;

import com.impresora3d.ImpresoraView;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application{
    public void start(Stage primaryStage){
        ImpresoraView VistaImpresora = new ImpresoraView();
        primaryStage.setTitle("--Impresiones3D!!--");
        primaryStage.setScene(VistaImpresora.crearEscena());
        primaryStage.show();
    };

    public static void main(String[] args) {
        launch(args);
    }
}
