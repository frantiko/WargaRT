# WargaRT

Aplikasi layanan warga RT sederhana, dibuat untuk UTS Pemrograman Bergerak (IF702), PJJ Informatika, Universitas Siber Asia.

## Deskripsi

WargaRT adalah aplikasi Android yang menyediakan layanan dasar bagi warga RT, dengan dua peran pengguna: Admin (pengurus RT) dan User (warga biasa).

## Fitur

| Fitur | Admin | User |
|---|---|---|
| Lihat pengumuman | Ya | Ya |
| Tambah pengumuman | Ya | Tidak |
| Lihat & kelola data warga | Ya | Tidak |
| Lihat pengaduan | Ya | Ya |
| Tambah pengaduan | Tidak | Ya |
| Ubah status pengaduan | Ya | Tidak |
| Logout | Ya | Ya |

## Teknologi

- Java
- XML layout
- AndroidX
- Material Components
- minSdk 24

## Alur Aplikasi

Splash Screen (3 detik) → Login (pilih status Admin/User) → Dashboard (3 menu via Fragment: Pengumuman, Data Warga, Pengaduan) → Logout

Data aplikasi disimpan sementara secara in-memory, tidak menggunakan database.

## Dibuat oleh

Frantiko | PJJ Informatika, Universitas Siber Asia

---

© 2026 Frantiko. Dibuat untuk keperluan tugas akademik 
