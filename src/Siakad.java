import java.util.Scanner;

public class Siakad {

    static Dosen[] daftarDosen = new Dosen[100];
    static Mahasiswa[] daftarMahasiswa = new Mahasiswa[500];
    static int countDosen = 0;
    static int countMahasiswa = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initSampleData();
        boolean running = true;

        while (running) {
            showMenu();
            String pilihan = sc.nextLine().trim();

            switch (pilihan.toLowerCase()) {
                case "a", "1" -> tampilDaftarMahasiswa();
                case "b", "2" -> cariMahasiswaByNIM();
                case "c", "3" -> hitungRataRataIPK();
                case "d", "4" -> gantiDosenWali();
                case "e", "5" -> tambahMahasiswaBaru();
                case "f", "6" -> kelolaKRSMenu(); // <-- menu KRS ditambahkan
                case "q", "0" -> {
                    System.out.println("Keluar. Terima kasih!");
                    running = false;
                }
                default -> System.out.println("Pilihan tidak valid. Coba lagi.");
            }
        }

        sc.close();
    }

    static void showMenu() {
        System.out.println("\n=== SIAKAD - Menu ===");
        System.out.println("a. (1) Daftar Mahasiswa");
        System.out.println("b. (2) Cari data berdasarkan NIM");
        System.out.println("c. (3) Hitung rata-rata IPK");
        System.out.println("d. (4) Ganti dosen wali");
        System.out.println("e. (5) Tambah mahasiswa baru");
        System.out.println("f. (6) Kelola KRS Mahasiswa");
        System.out.println("0. (q) Keluar");
        System.out.print("Pilih menu (a/b/c/d/e/f/0): ");
    }

    static void initSampleData() {
        Dosen dosen1 = new Dosen(12345, "Pak Willy Kabel", "aktif", "Teknik Informatika", "wimlysamlim123");
        Dosen dosen2 = new Dosen(54321, "Pa Isan Gemoyy", "tetap", "Teknik Industri", "tocil123");
        addDosen(dosen1);
        addDosen(dosen2);
        dosen2.setNama("Hasanudin Gemoyy");

        Mahasiswa mhs1 = new Mahasiswa("2410010", "Taufik Ismail", dosen1);
        mhs1.setProdi("Teknik Informatika");
        mhs1.setIpk(3.75);
        mhs1.setIpkSebelumnya(3.68);
        mhs1.setSemester(3);
        mhs1.setAktif(true);
        addMahasiswa(mhs1);

        Mahasiswa mhs2 = new Mahasiswa("2410020", "Teh Aulll", dosen2);
        mhs2.setProdi("Teknik Industri");
        mhs2.setIpk(3.20);
        mhs2.setIpkSebelumnya(3.10);
        mhs2.setSemester(5);
        mhs2.setAktif(true);
        addMahasiswa(mhs2);
    }

    // === array helpers ===
    static void addDosen(Dosen d) {
        if (countDosen < daftarDosen.length) {
            daftarDosen[countDosen++] = d;
        } else {
            System.out.println("Kapasitas daftar dosen penuh.");
        }
    }

    static void addMahasiswa(Mahasiswa m) {
        if (countMahasiswa < daftarMahasiswa.length) {
            daftarMahasiswa[countMahasiswa++] = m;
        } else {
            System.out.println("Kapasitas daftar mahasiswa penuh.");
        }
    }

    // === menu actions ===
    static void tampilDaftarMahasiswa() {
        System.out.println("\n--- Daftar Mahasiswa ---");
        if (countMahasiswa == 0) {
            System.out.println("Belum ada data mahasiswa.");
            return;
        }
        for (int i = 0; i < countMahasiswa; i++) {
            Mahasiswa m = daftarMahasiswa[i];
            String dosenNama = (m.getDosenWali() != null) ? m.getDosenWali().getNama() : "Belum ditentukan";
            System.out.printf("%s | %s | %s | IPK: %.2f | Wali: %s\n",
                    m.getNim(), m.getNama(), (m.getProdi() != null ? m.getProdi() : "-"), m.getIpk(), dosenNama);
        }
    }

    static void cariMahasiswaByNIM() {
        System.out.print("\nMasukkan NIM yang dicari: ");
        String nim = sc.nextLine().trim();
        Mahasiswa found = findMahasiswaByNIM(nim);
        if (found == null) {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
        } else {
            found.tampilData();
        }
    }

    static Mahasiswa findMahasiswaByNIM(String nim) {
        if (nim == null)
            return null;
        for (int i = 0; i < countMahasiswa; i++) {
            if (daftarMahasiswa[i].getNim().equalsIgnoreCase(nim))
                return daftarMahasiswa[i];
        }
        return null;
    }

    static void hitungRataRataIPK() {
        System.out.println("\n--- Hitung Rata-rata IPK ---");
        double total = 0;
        int count = 0;
        for (int i = 0; i < countMahasiswa; i++) {
            double ipk = daftarMahasiswa[i].getIpk();
            if (ipk >= 0.0 && ipk <= 4.0) {
                total += ipk;
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Belum ada data IPK yang valid.");
        } else {
            double rata = total / count;
            System.out.printf("Rata-rata IPK dari %d mahasiswa: %.2f\n", count, rata);
        }
    }

    static void gantiDosenWali() {
        System.out.print("\nMasukkan NIM mahasiswa yang akan diganti dosen wali: ");
        String nim = sc.nextLine().trim();
        Mahasiswa m = findMahasiswaByNIM(nim);
        if (m == null) {
            System.out.println("Mahasiswa tidak ditemukan.");
            return;
        }

        System.out.println(
                "Dosen saat ini: " + (m.getDosenWali() != null ? m.getDosenWali().getNama() : "Belum ditentukan"));
        System.out.println("Daftar Dosen tersedia:");
        for (int i = 0; i < countDosen; i++) {
            Dosen d = daftarDosen[i];
            System.out.printf("%d. %s (NIDN: %d)\n", i + 1, d.getNama(), d.getNidn());
        }
        System.out.println("0. Tambah dosen baru");
        System.out.print("Pilih nomor dosen (atau 0 untuk tambah): ");
        String sel = sc.nextLine().trim();
        try {
            int idx = Integer.parseInt(sel);
            if (idx == 0) {
                Dosen newD = buatDosenBaru();
                addDosen(newD);
                m.setDosenWali(newD);
                System.out.println("Dosen wali berhasil diganti menjadi: " + newD.getNama());
            } else if (idx >= 1 && idx <= countDosen) {
                m.setDosenWali(daftarDosen[idx - 1]);
                System.out.println("Dosen wali berhasil diganti menjadi: " + m.getDosenWali().getNama());
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Input tidak valid.");
        }
    }

    static Dosen buatDosenBaru() {
        System.out.println("\n--- Tambah Dosen Baru ---");
        System.out.print("Masukkan NIDN (angka): ");
        int nidn = readIntSafe();
        System.out.print("Masukkan Nama Dosen: ");
        String nama = sc.nextLine().trim();
        System.out.print("Masukkan Status Dosen: ");
        String status = sc.nextLine().trim();
        System.out.print("Masukkan Program Studi: ");
        String prodi = sc.nextLine().trim();
        System.out.print("Masukkan Password Akun: ");
        String password = sc.nextLine().trim();
        return new Dosen(nidn, nama, status, prodi, password);
    }

    static void tambahMahasiswaBaru() {
        System.out.println("\n--- Tambah Mahasiswa Baru ---");
        System.out.print("NIM: ");
        String nim = sc.nextLine().trim();
        if (nim.isEmpty()) {
            System.out.println("NIM tidak boleh kosong. Pembatalan.");
            return;
        }
        if (findMahasiswaByNIM(nim) != null) {
            System.out.println("NIM sudah ada. Batalkan penambahan.");
            return;
        }

        System.out.print("Nama: ");
        String nama = sc.nextLine().trim();
        System.out.print("Program Studi: ");
        String prodi = sc.nextLine().trim();

        System.out.print("IPK (0.0 - 4.0, ketik 0 jika belum ada): ");
        double ipk = readDoubleRange(0.0, 4.0);

        System.out.print("IPK Sebelumnya (0.0 - 4.0, ketik 0 jika belum ada): ");
        double ipkPrev = readDoubleRange(0.0, 4.0);

        System.out.print("Semester (angka): ");
        int semester = readIntSafe();

        System.out.print("Status Aktif (true/false): ");
        boolean aktif = readBooleanSafe();

        System.out.println("Pilih dosen wali dari daftar atau 0 = buat baru:");
        for (int i = 0; i < countDosen; i++) {
            Dosen d = daftarDosen[i];
            System.out.printf("%d. %s (NIDN: %d)\n", i + 1, d.getNama(), d.getNidn());
        }
        System.out.print("Pilihan: ");
        String sel = sc.nextLine().trim();
        Dosen wali = null;
        try {
            int idx = Integer.parseInt(sel);
            if (idx == 0) {
                wali = buatDosenBaru();
                addDosen(wali);
            } else if (idx >= 1 && idx <= countDosen) {
                wali = daftarDosen[idx - 1];
            } else {
                System.out.println("Pilihan tidak valid, dosen wali tidak diset.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Input tidak valid, dosen wali tidak diset.");
        }

        Mahasiswa m = new Mahasiswa(nim, nama, wali);
        m.setProdi(prodi);
        m.setIpk(ipk);
        m.setIpkSebelumnya(ipkPrev);
        m.setSemester(semester);
        m.setAktif(aktif);

        addMahasiswa(m);
        System.out.println("Mahasiswa baru berhasil ditambahkan.");
    }

    // ---------- KRS menu ----------
    static void kelolaKRSMenu() {
        System.out.print("\nMasukkan NIM mahasiswa untuk kelola KRS: ");
        String nim = sc.nextLine().trim();
        Mahasiswa m = findMahasiswaByNIM(nim);
        if (m == null) {
            System.out.println("Mahasiswa tidak ditemukan.");
            return;
        }

        boolean kembali = false;
        while (!kembali) {
            System.out.println("\n--- Menu KRS untuk " + m.getNama() + " (" + m.getNim() + ") ---");
            System.out.println("1. Tambah Mata Kuliah ke KRS");
            System.out.println("2. Hapus Mata Kuliah dari KRS");
            System.out.println("3. Lihat KRS Mahasiswa");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            String pilihan = sc.nextLine().trim();
            switch (pilihan) {
                case "1" -> tambahMataKuliahKeMhs(m);
                case "2" -> hapusMataKuliahDariMhs(m);
                case "3" -> m.tampilKRS();
                case "0" -> kembali = true;
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }

    static void tambahMataKuliahKeMhs(Mahasiswa m) {
        System.out.println("\n--- Tambah Mata Kuliah ---");
        System.out.print("Masukkan Kode MK: ");
        String kode = sc.nextLine().trim();
        if (kode.isEmpty()) {
            System.out.println("Error: Kode MK tidak boleh kosong.");
            return;
        }

        // cek duplikat di KRS mahasiswa
        MataKuliah[] existing = m.getKrs();
        for (MataKuliah mm : existing) {
            if (mm != null && kode.equalsIgnoreCase(mm.getKodeMatkul())) {
                System.out.println("Error: Kode MK '" + kode + "' sudah terdaftar di KRS mahasiswa.");
                return;
            }
        }

        System.out.print("Masukkan Nama MK: ");
        String namaMk = sc.nextLine().trim();
        System.out.print("Masukkan SKS (1-6): ");
        int sks = readIntRange(1, 6);

        // buat objek MataKuliah (setter di MataKuliah juga validasi)
        MataKuliah mk = new MataKuliah();
        mk.setKodeMatkul(kode);
        mk.setNamaMk(namaMk);
        mk.setSks(sks);

        // panggil method Mahasiswa untuk menambah (ada validasi tambahan di sana)
        m.tambahMataKuliah(mk);
    }

    static void hapusMataKuliahDariMhs(Mahasiswa m) {
        System.out.print("\nMasukkan kode MK yang akan dihapus: ");
        String kode = sc.nextLine().trim();
        if (kode.isEmpty()) {
            System.out.println("Error: Kode MK tidak boleh kosong.");
            return;
        }
        m.hapusMataKuliah(kode);
    }

    // === input validators / helpers ===
    static int readIntSafe() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Input harus angka. Coba lagi: ");
            }
        }
    }

    static int readIntRange(int min, int max) {
        while (true) {
            int v = readIntSafe();
            if (v < min || v > max)
                System.out.print("Nilai harus antara " + min + " dan " + max + ". Coba lagi: ");
            else
                return v;
        }
    }

    static double readDoubleRange(double min, double max) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                double val = Double.parseDouble(line);
                if (val < min || val > max) {
                    System.out.printf("Nilai harus antara %.1f dan %.1f. Coba lagi: ", min, max);
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.print("Input harus angka (decimal). Coba lagi: ");
            }
        }
    }

    static boolean readBooleanSafe() {
        while (true) {
            String line = sc.nextLine().trim().toLowerCase();
            if (line.equals("true") || line.equals("t") || line.equals("ya") || line.equals("y"))
                return true;
            if (line.equals("false") || line.equals("f") || line.equals("tidak") || line.equals("n"))
                return false;
            System.out.print("Input harus true/false (atau ya/tidak). Coba lagi: ");
        }
    }
}
