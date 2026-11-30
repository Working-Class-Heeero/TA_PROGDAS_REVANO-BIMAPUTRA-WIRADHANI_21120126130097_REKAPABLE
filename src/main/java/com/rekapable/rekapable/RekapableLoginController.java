package com.rekapable.rekapable;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RekapableLoginController {
    @FXML
    private TextField UsernameInput;

    @FXML
    private PasswordField PasswordInput;

    @FXML
    private Label loginCheck;

    @FXML
    protected void onLoginButtonClick() {
        String Username = UsernameInput.getText().trim();
        String Password = PasswordInput.getText();

        AuthSystem Login = new AuthSystem(Username, Password);
        if(Username.isEmpty() || Password.isEmpty()) {
            loginCheck.setText("Username dan password tidak boleh kosong.");
        }

        else {
            String peran = Login.loginCheck();
            if (peran == null) {
                loginCheck.setText("Login gagal! Cek username dan password.");
                return;
            }

            switch (peran) {
                case "Mahasiswa":
                    loginCheck.setText("Login berhasil!");
                    Session.login(Login.getNamaPengguna(), Session.Jabatan.MAHASISWA);
                    Navigator.goToAndClear("Rekapable-Menu-Mahasiswa.fxml");
                    break;
                case "Dosen":
                    loginCheck.setText("Login berhasil!");
                    Session.login(Login.getNamaPengguna(), Session.Jabatan.DOSEN);
                    Navigator.goToAndClear("Rekapable-Menu-Dosen.fxml");
                    break;
                case "Administrator":
                    loginCheck.setText("Login berhasil!");
                    Session.login(Login.getNamaPengguna(), Session.Jabatan.ADMINISTRATOR);
                    Navigator.goToAndClear("Rekapable-Menu-Administrator.fxml");
                    break;
                default:
                    loginCheck.setText("Login gagal! Cek username dan password.");
                    break;
            }
        }
    }

    @FXML
    protected void onExitClick(){
        System.exit(0);
    }
}