package com.rekapable.rekapable;

import java.util.*;

public class AntreanPresensi {

    private static final Queue<PresensiRequest> antrean = new ArrayDeque<>();
    private static final List<PresensiRequest> riwayat = new ArrayList<>();

    public static void ajukan(PresensiRequest request) {
        antrean.offer(request);
    }

    public static void proses(PresensiRequest.Status hasil) {
        PresensiRequest request = antrean.poll();
        if (request != null) {
            request.setStatus(hasil);
            riwayat.add(request);
        }
    }

    public static Queue<PresensiRequest> getAntrean() {
        return antrean;
    }

    public static List<PresensiRequest> getSemuaRequestMahasiswa(String nama) {
        List<PresensiRequest> hasil = new ArrayList<>();
        if(Session.getJabatan() == Session.Jabatan.MAHASISWA) {
            for (PresensiRequest r : riwayat) {
                if (r.getNamaMahasiswa().equals(nama)) hasil.add(r);
            }
            for (PresensiRequest r : antrean) {
                if (r.getNamaMahasiswa().equals(nama)) hasil.add(r);
            }
        }

        else if(Session.getJabatan() == Session.Jabatan.ADMINISTRATOR) {
            for (PresensiRequest r : riwayat) {
                hasil.add(r);
            }
            for (PresensiRequest r : antrean) {
                hasil.add(r);
            }
        }
        Collections.reverse(hasil);
        return hasil;
    }
}

