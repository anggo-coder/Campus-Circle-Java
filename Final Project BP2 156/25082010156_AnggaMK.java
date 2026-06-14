import java.sql.*;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


// Inheritance, Overriding, Downcasting, dan Enkapsulasi Penuh

// Parent Class
class AkunKampus {
    private String nim;
    private String namaLengkap;
    private String emailKampus;
    private String role;
    private String statusAkun;

    public AkunKampus(String nim, String namaLengkap, String emailKampus, String role, String statusAkun) {
        this.nim = nim;
        this.namaLengkap = namaLengkap;
        this.emailKampus = emailKampus;
        this.role = role;
        this.statusAkun = statusAkun;
    }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getNamaLengkap() { return namaLengkap; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }

    public String getEmailKampus() { return emailKampus; }
    public String getRole() { return role; }
    public String getStatusAkun() { return statusAkun; }
    
    // Method untuk di-override
    public void tampilkanDetailAkses() {
        System.out.println("-> Hak Akses: [Mahasiswa Reguler] - Hanya dapat melihat dan memposting konten.");
    }

    public void infoAkun() {
        System.out.println(nim + " | " + namaLengkap + " | Role: " + role + " | Status: " + statusAkun);
    }
}

// Child Class 
class ModeratorForum extends AkunKampus {
    public ModeratorForum(String nim, String namaLengkap, String emailKampus, String role, String statusAkun) {
        super(nim, namaLengkap, emailKampus, role, statusAkun);
    }

    // Overriding
    @Override
    public void tampilkanDetailAkses() {
        System.out.println("-> Hak Akses: [MODERATOR KAMPUS] - Memiliki wewenang verifikasi pengguna dan sensor konten.");
    }

    // Method Khusus Child 
    public void auditSistemKeamanan() {
        System.out.println("   [SYSTEM AUDIT] Moderator " + getNamaLengkap() + " bersiaga memantau aktivitas mencurigakan di forum.");
    }
}

// Entitas Postingan Mading
class Post {
    private int idPost;
    private String nimPengirim;
    private String namaPengirim;
    private String judul;
    private String isiPost;
    private String kategori;

    public Post(int idPost, String nimPengirim, String namaPengirim, String judul, String isiPost, String kategori) {
        this.idPost = idPost;
        this.nimPengirim = nimPengirim;
        this.namaPengirim = namaPengirim;
        this.judul = judul;
        this.isiPost = isiPost;
        this.kategori = kategori;
    }

    public int getIdPost() { return idPost; }
    public String getNamaPengirim() { return namaPengirim; }
    public void tampilkanPost() {
        System.out.println("\n---------------------------------------------------------");
        System.out.println("ID Post : " + idPost + " | Kategori: [" + kategori.toUpperCase() + "]");
        System.out.println("Judul   : " + judul);
        System.out.println("Pengirim: " + namaPengirim + " (" + nimPengirim + ")");
        System.out.println("Isi     : " + isiPost);
        System.out.println("---------------------------------------------------------");
    }
}



// Memenuhi: Linked List, Queue, Stack Manual dengan Algoritma In-Memory Caching


// 1. LINKED LIST 
class NodeAkun {
    AkunKampus data;
    NodeAkun next;
    public NodeAkun(AkunKampus data) { this.data = data; this.next = null; }
}

class CustomLinkedList {
    NodeAkun head;

    public void tambah(AkunKampus data) {
        NodeAkun newNode = new NodeAkun(data);
        if (head == null) {
            head = newNode;
        } else {
            NodeAkun temp = head;
            while (temp.next != null) { temp = temp.next; }
            temp.next = newNode;
        }
    }

    // Traversal Linked List + Demonstrasi Downcasting
    public void tampilkanSemuaDanDemoDowncast() {
        if (head == null) {
            System.out.println("Database pengguna kosong.");
            return;
        }
        NodeAkun temp = head;
        while (temp != null) {
            temp.data.infoAkun(); 
            
            // DEMO DOWNCASTING
            if (temp.data instanceof ModeratorForum) {
                ModeratorForum mod = (ModeratorForum) temp.data; 
                mod.tampilkanDetailAkses(); 
                mod.auditSistemKeamanan();  
            }
            temp = temp.next;
        }
    }
}

// 2. LINKED LIST POSTINGAN
class NodePost {
    Post data;
    NodePost next;
    public NodePost(Post data) { this.data = data; this.next = null; }
}

class CustomPostLinkedList {
    NodePost head;

    public void tambah(Post data) {
        NodePost newNode = new NodePost(data);
        if (head == null) {
            head = newNode;
        } else {
            NodePost temp = head;
            while (temp.next != null) { temp = temp.next; }
            temp.next = newNode;
        }
    }

    public void tampilkanSemuaPost() {
        if (head == null) {
            System.out.println("Mading kampus saat ini kosong.");
            return;
        }
        NodePost temp = head;
        while (temp != null) {
            temp.data.tampilkanPost();
            temp = temp.next;
        }
    }
}

// 3. QUEUE 
class NodeAntrean {
    AkunKampus data;
    NodeAntrean next;
    public NodeAntrean(AkunKampus data) { this.data = data; this.next = null; }
}

class QueueVerifikasi {
    NodeAntrean front, rear;
    int size = 0; 

    public void enqueue(AkunKampus data) {
        NodeAntrean newNode = new NodeAntrean(data);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public AkunKampus dequeue() {
        if (front == null) return null;
        NodeAntrean temp = front;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return temp.data;
    }

    public boolean isEmpty() { return front == null; }
    public int getSize() { return size; }
}

// 4. STACK / TUMPUKAN
class NodeLog {
    String logMessage;
    String timestamp; 
    NodeLog next;
    public NodeLog(String logMessage) { 
        this.logMessage = logMessage; 
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");  
        this.timestamp = dtf.format(LocalDateTime.now());
        this.next = null; 
    }
}

class StackAktivitas {
    NodeLog top;
    int logCount = 0;

    public void push(String logMessage) {
        NodeLog newNode = new NodeLog(logMessage);
        newNode.next = top;
        top = newNode;
        logCount++;
    }

    public void tampilkanLog() {
        if (top == null) {
            System.out.println("Belum ada catatan aktivitas keamanan.");
            return;
        }
        NodeLog temp = top;
        while (temp != null) {
            System.out.println("[" + temp.timestamp + "] " + temp.logMessage);
            temp = temp.next;
        }
    }
    
    public int getLogCount() { return logCount; }
}



// CRUD Terpusat (Auto-DDL & Seeding Database)

class DatabaseHelper {
    static final String SERVER_URL = "jdbc:mysql://localhost:3306/";
    static final String DB_NAME = "db_campus_circle";
    static final String DB_URL = SERVER_URL + DB_NAME;
    static final String USER = "root";
    static final String PASS = "";

    public static void setupDatabaseOtomatis(StackAktivitas logSystem) {
        try {
            // 1. Buat Database jika belum ada
            Connection serverConn = DriverManager.getConnection(SERVER_URL, USER, PASS);
            Statement serverStmt = serverConn.createStatement();
            serverStmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
            serverStmt.close();
            serverConn.close();

            // 2. Hubungkan ke Database yang baru dibuat dan siapkan Tabel
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            Statement stmt = conn.createStatement();
            
            // Tabel Pengguna
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tb_akun_mahasiswa (" +
                    "nim VARCHAR(15) PRIMARY KEY, " +
                    "nama_lengkap VARCHAR(100) NOT NULL, " +
                    "email_kampus VARCHAR(100) NOT NULL, " +
                    "role VARCHAR(20) NOT NULL, " +
                    "status_akun VARCHAR(20) NOT NULL)");

            // Tabel Postingan
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS tb_postingan (" +
                    "id_post INT AUTO_INCREMENT PRIMARY KEY, " +
                    "nim_pengirim VARCHAR(15) NOT NULL, " +
                    "nama_pengirim VARCHAR(100) NOT NULL, " +
                    "judul VARCHAR(100) NOT NULL, " +
                    "isi_post TEXT NOT NULL, " +
                    "kategori VARCHAR(50) NOT NULL, " +
                    "FOREIGN KEY (nim_pengirim) REFERENCES tb_akun_mahasiswa(nim) ON DELETE CASCADE)");

            // 3. Seeding 5 Data Dummy Akun
            ResultSet rsAkun = stmt.executeQuery("SELECT COUNT(*) FROM tb_akun_mahasiswa");
            if (rsAkun.next() && rsAkun.getInt(1) == 0) {
                stmt.executeUpdate("INSERT INTO tb_akun_mahasiswa VALUES " +
                        "('25082010156', 'Angga MK', 'angga@student.upnjatim.ac.id', 'Moderator', 'Verified'), " +
                        "('23081010002', 'Budi Santoso', 'budi@student.upnjatim.ac.id', 'Mahasiswa', 'Verified'), " +
                        "('23081010003', 'Citra Kirana', 'citra@student.upnjatim.ac.id', 'Mahasiswa', 'Pending'), " +
                        "('23081010004', 'Dewi Lestari', 'dewi@student.upnjatim.ac.id', 'Mahasiswa', 'Pending'), " +
                        "('23081010005', 'Eko Pratama', 'eko@student.upnjatim.ac.id', 'Mahasiswa', 'Verified')");
                logSystem.push("Sistem meng-generate 5 data akun dummy ke database.");
            }

            // 4. Seeding Data Dummy Postingan
            ResultSet rsPost = stmt.executeQuery("SELECT COUNT(*) FROM tb_postingan");
            if (rsPost.next() && rsPost.getInt(1) == 0) {
                stmt.executeUpdate("INSERT INTO tb_postingan (nim_pengirim, nama_pengirim, judul, isi_post, kategori) VALUES " +
                        "('23081010002', 'Budi Santoso', 'Kegiatan BEM Hari Ini', 'Akan diadakan rapat koordinasi di gedung serbaguna.', 'Pengumuman'), " +
                        "('23081010005', 'Eko Pratama', 'Dompet Hilang di Kantin', 'Bagi yang menemukan dompet kulit warna hitam, harap DM saya.', 'Lost & Found')");
                logSystem.push("Sistem meng-generate data postingan awal ke mading.");
            }

            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("[CRITICAL ERROR] Gagal inisialisasi MySQL: " + e.getMessage());
            System.out.println("Pastikan XAMPP Apache dan MySQL sudah di-Start!");
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    // [CREATE - AKUN] Registrasi Simulasi
    public static boolean daftarAkunBaru(AkunKampus akun) {
        String sql = "INSERT INTO tb_akun_mahasiswa (nim, nama_lengkap, email_kampus, role, status_akun) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, akun.getNim());
            pstmt.setString(2, akun.getNamaLengkap()); 
            pstmt.setString(3, akun.getEmailKampus()); 
            pstmt.setString(4, akun.getRole());
            pstmt.setString(5, akun.getStatusAkun());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal Insert DB: " + e.getMessage());
            return false;
        }
    }
    
    // [CREATE - POST]
    public static boolean buatPostinganDummy() {
        String sql = "INSERT INTO tb_postingan (nim_pengirim, nama_pengirim, judul, isi_post, kategori) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "23081010002"); // Pakai akun Budi
            pstmt.setString(2, "Budi Santoso");
            pstmt.setString(3, "PROMO JOKI TUGAS MURAH!!!");
            pstmt.setString(4, "Mengerjakan tugas coding, skripsi, dijamin A. Hubungi WA 0812xxx (KONTEN SPAM/HOAKS)");
            pstmt.setString(5, "Diskusi");
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    // [READ]
    public static void sinkronisasiData(CustomLinkedList listAkun, QueueVerifikasi antrean, CustomPostLinkedList listPost) {
        listAkun.head = null; 
        antrean.front = antrean.rear = null; 
        antrean.size = 0; 
        listPost.head = null;

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Tarik Akun
            ResultSet rsAkun = stmt.executeQuery("SELECT * FROM tb_akun_mahasiswa");
            while (rsAkun.next()) {
                String nim = rsAkun.getString("nim");
                String nama = rsAkun.getString("nama_lengkap");
                String email = rsAkun.getString("email_kampus");
                String role = rsAkun.getString("role");
                String status = rsAkun.getString("status_akun");

                AkunKampus akun;
                if (role.equalsIgnoreCase("Moderator")) {
                    akun = new ModeratorForum(nim, nama, email, role, status);
                } else {
                    akun = new AkunKampus(nim, nama, email, role, status);
                }

                listAkun.tambah(akun);
                if (status.equalsIgnoreCase("Pending")) {
                    antrean.enqueue(akun);
                }
            }

            // Tarik Postingan
            ResultSet rsPost = stmt.executeQuery("SELECT * FROM tb_postingan ORDER BY id_post DESC");
            while (rsPost.next()) {
                Post post = new Post(
                    rsPost.getInt("id_post"), rsPost.getString("nim_pengirim"), rsPost.getString("nama_pengirim"),
                    rsPost.getString("judul"), rsPost.getString("isi_post"), rsPost.getString("kategori")
                );
                listPost.tambah(post);
            }
        } catch (SQLException e) {
            System.out.println("Gagal Sinkronisasi: " + e.getMessage());
        }
    }

    // [UPDATE]
    public static void verifikasiAkun(String nim) {
        String sql = "UPDATE tb_akun_mahasiswa SET status_akun = 'Verified' WHERE nim = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nim);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Gagal Update DB: " + e.getMessage());
        }
    }

    // [DELETE]
    public static boolean hapusAkun(String nim) {
        String sql = "DELETE FROM tb_akun_mahasiswa WHERE nim = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nim);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Gagal Delete DB: " + e.getMessage());
            return false;
        }
    }

    // [DELETE]
    public static boolean hapusPostingan(int idPost) {
        String sql = "DELETE FROM tb_postingan WHERE id_post = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idPost);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Gagal Delete Post: " + e.getMessage());
            return false;
        }
    }
}



// UI CONSOLE & MAIN CONTROLLER (Single-User Moderator Dashboard)

class App_CampusCircle {
    static Scanner input = new Scanner(System.in);
    static StackAktivitas logSystem = new StackAktivitas();

    // Pelindung Input agar tidak Force Close saat dosen mengetik huruf
    private static int bacaInputMenu() {
        try {
            return Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e) {
            return -1; 
        }
    }

    public static void main(String[] args) {
        System.out.println("Memulai Engine Database... Harap tunggu...");
        DatabaseHelper.setupDatabaseOtomatis(logSystem);
        logSystem.push("Sistem Keamanan Campus Circle (Moderator) Diaktifkan.");

        CustomLinkedList dataUtama = new CustomLinkedList();
        QueueVerifikasi antreanValidasi = new QueueVerifikasi();
        CustomPostLinkedList madingKampus = new CustomPostLinkedList();

        int pilihan = -1;

        do {
            // RAM Caching: Sinkronisasi database ke In-Memory Data Structures setiap loop
            DatabaseHelper.sinkronisasiData(dataUtama, antreanValidasi, madingKampus);

            System.out.println("\n=======================================================");
            System.out.println("   CAMPUS CIRCLE: MODERATOR & CONTENT AUDIT DASHBOARD  ");
            System.out.println("=======================================================");
            System.out.println("Status Sistem: Aktif | Otoritas: Kepala Moderator Forum");
            System.out.println("Statistik    : [" + antreanValidasi.getSize() + "] Antrean | [" + logSystem.getLogCount() + "] Log Sistem");
            System.out.println("-------------------------------------------------------");
            System.out.println("1. Pendaftaran Mahasiswa Baru (Create & Queue)");
            System.out.println("2. Mahasiswa Memposting SPAM (Create Post)");
            System.out.println("3. Proses Antrean Verifikasi Akun (Dequeue & Update DB)");
            System.out.println("4. Tampilkan Semua Pengguna Aktif (Read Linked List & Downcast Demo)");
            System.out.println("5. Pantau Mading & Hapus Konten Pelanggar (Read & Delete DB)");
            System.out.println("6. Suspend / Hapus Akun Mahasiswa (Delete DB)");
            System.out.println("7. Tampilkan Jejak Log Keamanan (Pop Stack LIFO)");
            System.out.println("0. Matikan Sistem Operasional");
            System.out.print("Pilih menu perintah: ");
            
            pilihan = bacaInputMenu();

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- SIMULASI PENDAFTARAN BARU ---");
                    System.out.print("NIM Pendaftar : "); String nim = input.nextLine();
                    System.out.print("Nama Lengkap  : "); String nama = input.nextLine();
                    System.out.print("Email Kampus  : "); String email = input.nextLine();
                    
                    // Otomatis Pending untuk disimulasikan masuk Queue
                    AkunKampus akunBaru = new AkunKampus(nim, nama, email, "Mahasiswa", "Pending");
                    if (DatabaseHelper.daftarAkunBaru(akunBaru)) {
                        System.out.println("[SYSTEM] Pendaftaran masuk ke database! Akun berada di antrean verifikasi.");
                        logSystem.push("Registrasi akun masuk antrean: " + nim);
                    }
                    break;

                case 2:
                    if (DatabaseHelper.buatPostinganDummy()) {
                        System.out.println("[SYSTEM] Simulasi berhasil! Ada postingan SPAM/HOAKS baru di mading.");
                        logSystem.push("Sistem mendeteksi adanya postingan SPAM mencurigakan masuk.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- PROSES ANTREAN VERIFIKASI (FIFO) ---");
                    if (antreanValidasi.isEmpty()) {
                        System.out.println("Antrean bersih. Tidak ada mahasiswa yang perlu diverifikasi.");
                    } else {
                        // Proses Queue FIFO murni
                        AkunKampus akunPending = antreanValidasi.dequeue();
                        System.out.println("Sistem menarik antrean terdepan...");
                        System.out.println("Data Diproses: " + akunPending.getNim() + " | " + akunPending.getNamaLengkap());
                        System.out.print("Setujui dan aktifkan akun ini? (Y/N): ");
                        String acc = input.nextLine();

                        if (acc.equalsIgnoreCase("Y")) {
                            DatabaseHelper.verifikasiAkun(akunPending.getNim());
                            System.out.println("[SYSTEM] Akun berhasil diverifikasi secara database.");
                            logSystem.push("Moderator memverifikasi dan mengaktifkan akun: " + akunPending.getNim());
                        } else {
                            System.out.println("Persetujuan dibatalkan.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- DATABASE SELURUH PENGGUNA CAMPUS CIRCLE ---");
                    dataUtama.tampilkanSemuaDanDemoDowncast();
                    logSystem.push("Moderator mengakses dan melooping data seluruh pengguna.");
                    break;

                case 5:
                    System.out.println("\n=======================================================");
                    System.out.println("               PEMANTAUAN MADING KAMPUS                ");
                    System.out.println("=======================================================");
                    madingKampus.tampilkanSemuaPost();
                    System.out.println("\nApakah ada konten yang melanggar dan perlu dihapus?");
                    System.out.print("Masukkan ID Postingan untuk menghapus (Ketik 0 untuk batal): ");
                    int idHapus = bacaInputMenu();
                    
                    if (idHapus > 0) {
                        if (DatabaseHelper.hapusPostingan(idHapus)) {
                            System.out.println("[SYSTEM] Konten pelanggar berhasil di-take down dari database!");
                            logSystem.push("Moderator menghapus paksa postingan ID: " + idHapus);
                        } else {
                            System.out.println("[ERROR] ID Postingan tidak ditemukan.");
                        }
                    }
                    break;

                case 6:
                    System.out.println("\n--- PENINDAKAN PELANGGARAN AKUN ---");
                    System.out.print("Masukkan NIM Akun yang akan dihapus permanen: ");
                    String nimHapus = input.nextLine();
                    
                    // Keamanan agar akun Moderator utama (dirimu) tidak terhapus tak sengaja
                    if (nimHapus.equals("25082010156")) {
                        System.out.println("[DENIED] Anda tidak dapat menghapus akun otoritas Anda sendiri!");
                    } else if (DatabaseHelper.hapusAkun(nimHapus)) {
                        System.out.println("[SYSTEM] Akun " + nimHapus + " telah dieksekusi hapus permanen.");
                        logSystem.push("Moderator mengeksekusi hapus permanen pada akun: " + nimHapus);
                    } else {
                        System.out.println("[ERROR] NIM tidak ditemukan di database.");
                    }
                    break;

                case 7:
                    System.out.println("\n--- LOG AUDIT KEAMANAN (LIFO) ---");
                    logSystem.tampilkanLog();
                    break;

                case 0:
                    System.out.println("Mematikan sesi Moderator... Terima kasih, Angga.");
                    logSystem.push("Sesi Moderator diakhiri.");
                    break;

                default:
                    System.out.println("[ERROR] Perintah tidak dikenali. Ketik angka 0 s/d 7.");
            }
        } while (pilihan != 0);
    }
}