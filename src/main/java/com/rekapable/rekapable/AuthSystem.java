package com.rekapable.rekapable;

public class AuthSystem {

    private String[][] data = {
            {"MahasiswaHebat", "PasswordBudi", "Mahasiswa"},
            {"DosenKu", "JayaJayaJaya", "Dosen"},
            {"AdminAdminAdmin", "AdminSatuHati", "Administrator"}
    };

    private String username, password, peran;

    public AuthSystem(String username, String password) {
        this.username = username;
        this.password = password;
    }

    Mahasiswa m = new Mahasiswa("Budi");
    Dosen d = new Dosen("Soetardjo");
    Administrator a = new Administrator("Bagas");

    private boolean verifikasiAkun() {
        for (String[] akun : data) {
            if (akun[0].equals(username) && akun[1].equals(password)) {
                peran = akun[2];
                return true;
            }
        }
        return false;
    }
    public String loginCheck() {
        if (verifikasiAkun()) {
            if (peran.equalsIgnoreCase("Mahasiswa")) {
                String Jabatan = m.getJabatanPengguna();
                return Jabatan;
            }
            else if(peran.equalsIgnoreCase("Dosen")){
                String Jabatan = d.getJabatanPengguna();
                return Jabatan;
            }

            else if(peran.equalsIgnoreCase("Administrator")){
                String Jabatan = a.getJabatanPengguna();
                return Jabatan;
            }
        }

        else {
            return null;
        }
    return null;
    }

    public String getNamaPengguna(){
        if (peran.equalsIgnoreCase("Mahasiswa")) {
            String Nama = m.getNamaPengguna();
            return Nama;
        }
        else if(peran.equalsIgnoreCase("Dosen")){
            String Nama = d.getNamaPengguna();
            return Nama;
        }

        else if(peran.equalsIgnoreCase("Administrator")){
            String Nama = a.getNamaPengguna();
            return Nama;
        }

        return null;
    }
}
