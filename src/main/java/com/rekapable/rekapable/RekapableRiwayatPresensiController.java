package com.rekapable.rekapable;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RekapableRiwayatPresensiController {

    @FXML
    private TableView<PresensiRequest> tabelRiwayat;

    @FXML
    private TableColumn<PresensiRequest, String> kolomNamaMahasiswa;

    @FXML
    private TableColumn<PresensiRequest, String> kolomTanggal;

    @FXML
    private TableColumn<PresensiRequest, String> kolomMataKuliah;

    @FXML
    private TableColumn<PresensiRequest, PresensiRequest.Status> kolomStatus;

    @FXML
    private Button Kembali;

    @FXML
    public void initialize() {
        kolomNamaMahasiswa.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNamaMahasiswa()));
        kolomTanggal.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTanggal()));
        kolomMataKuliah.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMataKuliah()));
        kolomStatus.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getStatus()));

        kolomStatus.setCellFactory(kolom -> new TableCell<PresensiRequest, PresensiRequest.Status>() {
            @Override
            protected void updateItem(PresensiRequest.Status status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setText(null);
                    setStyle("");
                }

                else if (status == PresensiRequest.Status.DISETUJUI) {
                    setText("Berhasil");
                    setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                }

                else if (status == PresensiRequest.Status.DITOLAK) {
                    setText("Tidak berhasil");
                    setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                }

                else if (status == PresensiRequest.Status.MENUNGGU){
                    setText("Menunggu");
                    setStyle("-fx-text-fill: orange; -fx-font-weight: bold;");
                }
            }
        });

        tabelRiwayat.setPlaceholder(new Label("Belum ada riwayat presensi"));

        String nama = Session.getNama();
        tabelRiwayat.getItems().setAll(AntreanPresensi.getSemuaRequestMahasiswa(nama));
        Kembali.setOnAction(e -> Navigator.back());
    }
}