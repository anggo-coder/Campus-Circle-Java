# 🎓 Campus Circle: Moderator & Content Audit Dashboard

**Campus Circle** adalah sebuah *prototype* portal forum digital dan mading akademik yang bersifat eksklusif (tertutup). Aplikasi berbasis *Java Console* ini menyimulasikan tata kelola data (*Data Governance*) dan keamanan konten dari sudut pandang **Moderator / Administrator Dashboard**.

Proyek ini dibangun sebagai pemenuhan Evaluasi Akhir Semester (EAS) dengan mengintegrasikan Database MySQL, Prinsip Pemrograman Berorientasi Objek (OOP), dan implementasi Struktur Data manual (tanpa *library Collection* bawaan Java).

---

## ✨ Fitur Utama (Sesuai Rubrik EAS)

### 1. 🧬 Arsitektur Berbasis OOP Murni
Aplikasi ini diarsiteki dengan 4 pilar utama OOP untuk membedakan entitas dan wewenang pengguna secara logis:
* **Enkapsulasi:** Seluruh atribut krusial (`nim`, `statusAkun`, `role`) dilindungi dengan *modifier* `private`.
* **Inheritance (Pewarisan):** Class `ModeratorForum` mewarisi properti dari class parent `AkunKampus`.
* **Overriding:** Penyesuaian method `tampilkanDetailAkses()` secara dinamis sesuai peran pengguna.
* **Downcasting:** Sistem mendeteksi objek *Moderator* di dalam memori saat *runtime* untuk membuka wewenang khusus (seperti memblokir konten/akun).

### 2. 🗄️ Struktur Data Manual Terintegrasi
Tidak menggunakan `ArrayList`. Seluruh aliran data di memori dikelola murni menggunakan struktur node *custom*:
* **Linked List (In-Memory Caching):** Menampung ribuan data dari database ke RAM (RAM *Caching*) untuk proses baca dan pencarian yang instan.
* **Queue (FIFO - First In First Out):** Mengelola antrean pendaftaran mahasiswa baru. Akun baru berstatus *Pending* dan harus di-*Dequeue* oleh moderator untuk diaktifkan (*Verified*).
* **Stack (LIFO - Last In First Out):** Bertindak sebagai *Audit Trail* atau Log Keamanan Sistem. Setiap transaksi (Hapus data, aktivasi akun, blokir) direkam, dan log terbaru selalu muncul di tumpukan teratas.

### 3. 🔌 Auto-Database Provisioning (Plug & Play)
Penguji **tidak perlu** melakukan instalasi atau *import* file `.sql` secara manual. 
Cukup jalankan XAMPP, dan saat program di-*run*, engine Java secara cerdas akan:
1. Membuat database `db_campus_circle` (jika belum ada).
2. Membuat tabel `tb_akun_mahasiswa` dan `tb_postingan` berserta *Foreign Key*-nya.
3. Melakukan *seeding* (memasukkan data *dummy*) otomatis agar program langsung siap didemonstrasikan.

---

## 🛠️ Prasyarat & Instalasi

Untuk menjalankan aplikasi ini, pastikan *environment* berikut sudah terpasang:
1. **Java Development Kit (JDK)** versi 8 atau lebih baru.
2. **XAMPP** (Apache & MySQL Server).
3. **MySQL Connector/J** (`mysql-connector-j-8.x.x.jar`) sebagai *driver* JDBC.

### Langkah-langkah Menjalankan (*Quick Start*):
1. Buka dan aktifkan **MySQL** pada panel kontrol XAMPP.
2. Buka proyek ini di IDE favorit Anda (VS Code, Eclipse, atau NetBeans).
3. Pastikan file `mysql-connector-j-8.x.x.jar` sudah ditambahkan ke dalam **Referenced Libraries / Build Path** proyek.
4. Jalankan (*Run*) file `25082010156_AnggaMK.java`.
5. Aplikasi siap digunakan! Seluruh tabel dan data akan digenerate otomatis di latar belakang.

---

## 🚀 Skenario Demonstrasi (Ujian Praktik)

Agar presentasi berjalan optimal dan memukau, ikuti skenario linear berikut melalui menu console:

1. **[Menu 4] Analisis Pengguna Aktif:** Tunjukkan bagaimana Linked List menarik data dari DB, dan tunjukkan notifikasi `[SYSTEM AUDIT]` sebagai bukti bahwa **Downcasting** berjalan.
2. **[Menu 1] Simulasi Registrasi:** Daftarkan akun baru secara asal. Tunjukkan bahwa ia masuk ke antrean database dengan status *Pending*.
3. **[Menu 3] Eksekusi Verifikasi:** Lakukan proses persetujuan. Sistem akan memproses **Queue (FIFO)** dan mengeksekusi `UPDATE` status akun di MySQL.
4. **[Menu 2 & 5] Pemantauan Mading:** Buat postingan spam *dummy* (Menu 2), lalu buka mading (Menu 5) dan hapus postingan tersebut berdasarkan ID-nya (Demonstrasi CRUD *Delete* yang berelasi FK).
5. **[Menu 7] Audit Trail:** Tutup presentasi dengan menunjukkan Log Keamanan. Buktikan bahwa semua tindakan Anda barusan direkam menggunakan **Stack (LIFO)** di mana rekam jejak terbaru berada paling atas.

---

## 🗂️ Skema Database

Sistem ini menggunakan struktur relasional (*Many-to-One*) sederhana namun kuat:

* **`tb_akun_mahasiswa`** (Master)
  * `nim` (VARCHAR, Primary Key)
  * `nama_lengkap`, `email_kampus`, `role`, `status_akun`
* **`tb_postingan`** (Transaksi)
  * `id_post` (INT, Primary Key, Auto-Increment)
  * `nim_pengirim` (VARCHAR, Foreign Key -> `tb_akun_mahasiswa.nim`)
  * `nama_pengirim`, `judul`, `isi_post`, `kategori`

---

<p align="center">
  <b>Dikembangkan oleh:</b><br>
  Angga MK (25082010156) <br>
  <i>Untuk Evaluasi Akhir Semester - Bahasa Pemrograman 2</i>
</p>