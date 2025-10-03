package com.brunodc.medsfx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.brunodc.medsfx.view.MainView;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        var root = new MainView().getRoot();
        var scene = new Scene(root, 900, 600);
        stage.setTitle("MedsFX • Estoque de Medicamentos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
