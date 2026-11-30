package com.rekapable.rekapable;

import javafx.application.HostServices;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayDeque;
import java.util.Deque;

public class Navigator {
    private static Stage stage;
    private static String halamanSaatIni;
    private static final Deque<String> riwayatHalaman = new ArrayDeque<>();

    public static void setStage(Stage s) { stage = s; }

    private static HostServices hostServices;

    public static void setHostServices(HostServices hs) { hostServices = hs; }

    public static void setStage(Stage s, String halamanAwal) {
        stage = s;
        halamanSaatIni = halamanAwal;
    }

    public static void goTo(String fxml) {
        String sebelumnya = halamanSaatIni;
        tampilkan(fxml);
        if (sebelumnya != null){
            riwayatHalaman.push(sebelumnya);
        }
    }

    public static void goToAndClear(String fxml) {
        tampilkan(fxml);
        riwayatHalaman.clear();
    }

    public static void back() {
        if (riwayatHalaman.isEmpty()){
            return;
        }
        tampilkan(riwayatHalaman.pop());
    }

    private static void tampilkan(String fxml) {
        try {
            stage.getScene().setRoot(FXMLLoader.load(Navigator.class.getResource(fxml)));
            halamanSaatIni = fxml;
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }
}