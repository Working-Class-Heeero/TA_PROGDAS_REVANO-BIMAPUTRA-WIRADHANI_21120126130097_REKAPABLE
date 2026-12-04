package com.rekapable.rekapable;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

public class RekapablePresensiRequestController {

    @FXML
    private TextField txtNama;

    @FXML
    private TextField txtTanggal;

    @FXML
    private ChoiceBox<String> cbMataKuliah;

    @FXML
    public void initialize() {
        cbMataKuliah.getItems().addAll("Kalkulus", "Pemrograman Dasar", "Bahasa Inggris I");

        if (Session.getJabatan() == Session.Jabatan.MAHASISWA) {
            txtNama.setText(Session.getNama());
            txtNama.setEditable(false);
        }
    }

    @FXML
    private void onAjukan() {
        String nama = txtNama.getText().trim();
        String tanggal = txtTanggal.getText().trim();
        String mataKuliah = cbMataKuliah.getValue();

        if (nama.isEmpty() || tanggal.isEmpty() || mataKuliah == null) {
            tampilkanPesan(Alert.AlertType.WARNING, "Semua kolom wajib diisi.");
            return;
        }

        PresensiRequest request = new PresensiRequest(nama, mataKuliah, tanggal);

        boolean duplikat = false;
        for (PresensiRequest r : AntreanPresensi.getAntrean()) {
            if (r.getNamaMahasiswa().equalsIgnoreCase(nama) && r.getMataKuliah().equalsIgnoreCase(mataKuliah) && r.getTanggal().equalsIgnoreCase(tanggal)) {
                duplikat = true;
                break;
            }
        }

        if (duplikat) {
            tampilkanPesan(Alert.AlertType.WARNING, "Request presensi gagal diajukan. Detail presensi tidak boleh sama.");
        }
        else {
            AntreanPresensi.ajukan(request);
            tampilkanPesan(Alert.AlertType.INFORMATION, "Request presensi berhasil diajukan.");
        }

        if (txtNama.isEditable()) {
            txtNama.clear();
        }
        txtTanggal.clear();
        cbMataKuliah.setValue(null);
    }

    @FXML
    private void onKembali() {
        Navigator.back();
    }

    private void tampilkanPesan(Alert.AlertType tipe, String pesan) {
        Alert alert = new Alert(tipe, pesan);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
