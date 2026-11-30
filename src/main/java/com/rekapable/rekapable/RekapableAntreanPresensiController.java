package com.rekapable.rekapable;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.util.Queue;

public class RekapableAntreanPresensiController {

    @FXML
    private TableView<PresensiRequest> tblRequest;

    @FXML
    private TableColumn<PresensiRequest, String> colMahasiswa;

    @FXML
    private TableColumn<PresensiRequest, String> colMatkul;

    @FXML
    private TableColumn<PresensiRequest, String> colTanggal;

    @FXML
    private Label lblMahasiswa;

    @FXML
    private Label lblMatkul;

    @FXML
    private Label lblTanggal;

    @FXML
    private Button btnSetujui;

    @FXML
    private Button btnTolak;

    @FXML
    private Button btnKembali;


    @FXML
    public void initialize() {
        colMahasiswa.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNamaMahasiswa()));
        colMatkul.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMataKuliah()));
        colTanggal.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTanggal()));
        tblRequest.setPlaceholder(new Label("Tidak ada request menunggu"));

        btnSetujui.setOnAction(e -> prosesRequest(PresensiRequest.Status.DISETUJUI));
        btnTolak.setOnAction(e -> prosesRequest(PresensiRequest.Status.DITOLAK));
        btnKembali.setOnAction(e -> Navigator.back());


        refresh();
    }

    private void refresh() {
        Queue<PresensiRequest> antrean = AntreanPresensi.getAntrean();
        PresensiRequest head = antrean.peek();

        tblRequest.setItems(FXCollections.observableArrayList(antrean));

        lblMahasiswa.setText(head == null ? "-" : head.getNamaMahasiswa());
        lblMatkul.setText(head == null ? "-" : head.getMataKuliah());
        lblTanggal.setText(head == null ? "-" : head.getTanggal());

        btnSetujui.setDisable(head == null);
        btnTolak.setDisable(head == null);
    }

    private void prosesRequest(PresensiRequest.Status hasil) {
        AntreanPresensi.proses(hasil);
        refresh();
    }
}