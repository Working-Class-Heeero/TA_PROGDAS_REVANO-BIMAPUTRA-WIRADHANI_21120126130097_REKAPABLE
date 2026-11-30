package com.rekapable.rekapable;

public class Session {

    public enum Jabatan { MAHASISWA, DOSEN, ADMINISTRATOR }

    private static String nama;
    private static Jabatan jabatan;

    public static void login(String namaPengguna, Jabatan jabatanPengguna) {
        nama = namaPengguna;
        jabatan = jabatanPengguna;
    }

    public static void logout() {
        nama = null;
        jabatan = null;
    }

    public static String getNama()     { return nama; }
    public static Jabatan getJabatan() { return jabatan; }
}
