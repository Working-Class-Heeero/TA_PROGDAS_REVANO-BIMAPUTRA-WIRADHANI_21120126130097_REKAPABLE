package com.rekapable.rekapable;

public class PresensiRequest {

    public enum Status { MENUNGGU, DISETUJUI, DITOLAK }

    private final String namaMahasiswa;
    private final String mataKuliah;
    private final String tanggal;
    private Status status = Status.MENUNGGU;

    public PresensiRequest(String namaMahasiswa, String mataKuliah, String tanggal) {
        this.namaMahasiswa = namaMahasiswa;
        this.mataKuliah = mataKuliah;
        this.tanggal = tanggal;
    }

    public String getNamaMahasiswa() { return namaMahasiswa; }
    public String getMataKuliah()    { return mataKuliah; }
    public String getTanggal()       { return tanggal; }
    public Status getStatus()        { return status; }

    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return "[" + status + "] " + namaMahasiswa + " | " + mataKuliah + " | " + tanggal;
    }
}
