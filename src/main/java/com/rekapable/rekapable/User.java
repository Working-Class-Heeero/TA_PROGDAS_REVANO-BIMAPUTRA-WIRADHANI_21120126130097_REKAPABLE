package com.rekapable.rekapable;

public class User{
    private String NamaPengguna;
    private String JabatanPengguna;

    public User(String NamaPengguna, String JabatanPengguna){
        this.NamaPengguna = NamaPengguna;
        this.JabatanPengguna = JabatanPengguna;
    }

    public String getNamaPengguna(){
        return NamaPengguna;
    }

    public String getJabatanPengguna(){
        return JabatanPengguna;
    }
}
