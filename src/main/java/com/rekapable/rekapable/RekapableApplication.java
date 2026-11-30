package com.rekapable.rekapable;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class RekapableApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(RekapableApplication.class.getResource("Rekapable-Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 700);
        Navigator.setStage(stage);
        stage.setTitle("Rekapable");
        stage.setScene(scene);
        stage.show();
    }
}
