package com.rekapable.rekapable;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RekapableMenuController {
    @FXML
    private Label PesanSelamatDatang;

    @FXML
    private Button BukaAntrean;

    @FXML
    private Button BukaPengajuan;

    @FXML
    private Button BukaPresensi;

    @FXML
    private Button Logout;

    @FXML
    public void initialize() {
        PesanSelamatDatang.setText("Selamat datang, " + Session.getJabatan() + " " + Session.getNama());

        BukaAntrean.setOnAction(e -> Navigator.goTo("Rekapable-Menu-AntreanRequest.fxml"));
        BukaPengajuan.setOnAction(e -> Navigator.goTo("Rekapable-Menu-Pengajuan-Absen.fxml"));
        BukaPresensi.setOnAction(e -> Navigator.goTo("Rekapable-Menu-PresensiMahasiswa.fxml"));

        Logout.setOnAction(e -> {
            Session.logout();
            Navigator.goToAndClear("Rekapable-Login.fxml");
        });
    }
}
