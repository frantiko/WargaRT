package com.frantiko.wargart;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

final class RtRepository {
    static final RtRepository INSTANCE = new RtRepository();

    final ArrayList<Announcement> announcements = new ArrayList<>();
    final ArrayList<Resident> residents = new ArrayList<>();
    final ArrayList<Complaint> complaints = new ArrayList<>();

    private RtRepository() {
        announcements.add(new Announcement("Kerja bakti hari Minggu",
                "Kumpul pukul 07.00 di balai RT. Bawa sapu dan alat kebersihan.", "18 Des 2026"));
        announcements.add(new Announcement("Jadwal ronda malam",
                "Jadwal baru sudah tersedia di pos keamanan.", "16 Des 2026"));
        announcements.add(new Announcement("Posyandu balita",
                "Pelayanan dimulai pukul 08.00 di balai RT. Mohon membawa buku KIA.", "12 Des 2026"));
        announcements.add(new Announcement("Rapat bulanan warga",
                "Kita akan membahas perbaikan saluran air di Gang Melati.", "10 Des 2026"));
        announcements.add(new Announcement("Pengumpulan barang daur ulang",
                "Setorkan kertas dan botol bersih ke bank sampah setiap Sabtu pagi.", "05 Des 2026"));

        residents.add(new Resident("Siti Rahma", "Jl. Melati No. 1", "0812-0000-0001"));
        residents.add(new Resident("Budi Santoso", "Jl. Melati No. 3", "0812-0000-0002"));
        residents.add(new Resident("Rina Lestari", "Jl. Mawar No. 5", "0812-0000-0003"));
        residents.add(new Resident("Andi Wijaya", "Jl. Kenanga No. 7", "0812-0000-0004"));
        residents.add(new Resident("Dewi Anggraini", "Jl. Kenanga No. 9", "0812-0000-0005"));

        complaints.add(new Complaint("Lampu jalan mati",
                "Lampu di depan pos ronda padam sejak kemarin.", Status.BARU));
        complaints.add(new Complaint("Saluran air tersumbat",
                "Air meluap ke jalan saat hujan di Gang Melati.", Status.DIPROSES));
        complaints.add(new Complaint("Sampah belum diangkut",
                "Tempat sampah di sebelah taman sudah penuh.", Status.SELESAI));
    }

    static final class Announcement {
        final String title;
        final String body;
        final String date;

        Announcement(String title, String body) {
            this(title, body, new SimpleDateFormat("dd MMM yyyy", new Locale("id", "ID")).format(new Date()));
        }

        private Announcement(String title, String body, String date) {
            this.title = title;
            this.body = body;
            this.date = date;
        }
    }

    static final class Resident {
        final String name;
        final String address;
        final String phone;

        Resident(String name, String address, String phone) {
            this.name = name;
            this.address = address;
            this.phone = phone;
        }
    }

    enum Status {
        BARU, DIPROSES, SELESAI
    }

    static final class Complaint {
        final String title;
        final String body;
        Status status;

        Complaint(String title, String body, Status status) {
            this.title = title;
            this.body = body;
            this.status = status;
        }
    }
}
