public class Mahasiswa {
    // data pribadi (enkapsulasi)
    private String nim;
    private String nama;
    private String prodi;
    private double ipk;
    private int umur;
    private int semester;
    private boolean aktif;
    private double ipkSebelumnya;
    private Dosen dosenWali;

    // KRS: array of MataKuliah
    private MataKuliah[] krs;
    private int jumlahKrs;
    private static final int KAPASITAS_KRS = 12;

    // batasan
    private static final double IPK_MIN = 0.0;
    private static final double IPK_MAX = 4.0;
    private static final int UMUR_MIN = 17;
    private static final int TOTAL_SKS_MAX = 24;

    // constructor default
    public Mahasiswa() {
        this.nim = "";
        this.nama = "";
        this.prodi = "";
        this.ipk = 0.0;
        this.umur = UMUR_MIN;
        this.semester = 1;
        this.aktif = true;
        this.ipkSebelumnya = 0.0;
        this.dosenWali = null;
        this.krs = new MataKuliah[KAPASITAS_KRS];
        this.jumlahKrs = 0;
    }

    // constructor minimal
    public Mahasiswa(String nim, String nama, Dosen dosenWali) {
        this();
        setNim(nim);
        setNama(nama);
        this.dosenWali = dosenWali;
    }

    // constructor lengkap
    public Mahasiswa(String nim, String nama, String prodi, double ipk, int umur,
            int semester, boolean aktif, double ipkSebelumnya, Dosen dosenWali) {
        this();
        setNim(nim);
        setNama(nama);
        setProdi(prodi);
        setIpk(ipk);
        setUmur(umur);
        this.semester = semester;
        this.aktif = aktif;
        this.ipkSebelumnya = ipkSebelumnya;
        this.dosenWali = dosenWali;
    }

    // ------------------------
    // getter & setter (dengan validasi)
    // ------------------------
    public String getNim() {
        return nim;
    }

    public boolean setNim(String nim) {
        if (nim == null || nim.trim().isEmpty()) {
            System.out.println("Error: NIM tidak boleh kosong.");
            return false;
        }
        this.nim = nim.trim();
        return true;
    }

    public String getNama() {
        return nama;
    }

    public boolean setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("Error: Nama tidak boleh kosong.");
            return false;
        }
        this.nama = nama.trim();
        return true;
    }

    public String getProdi() {
        return prodi;
    }

    public void setProdi(String prodi) {
        this.prodi = (prodi == null) ? "" : prodi.trim();
    }

    public double getIpk() {
        return ipk;
    }

    public boolean setIpk(double ipk) {
        if (ipk < IPK_MIN || ipk > IPK_MAX) {
            System.out.printf("Error: IPK harus antara %.1f dan %.1f.%n", IPK_MIN, IPK_MAX);
            return false;
        }
        this.ipk = ipk;
        return true;
    }

    public int getUmur() {
        return umur;
    }

    public boolean setUmur(int umur) {
        if (umur < UMUR_MIN) {
            System.out.println("Error: Umur minimal " + UMUR_MIN + " tahun.");
            return false;
        }
        this.umur = umur;
        return true;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public boolean isAktif() {
        return aktif;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    public double getIpkSebelumnya() {
        return ipkSebelumnya;
    }

    public void setIpkSebelumnya(double ipkSebelumnya) {
        if (ipkSebelumnya < IPK_MIN || ipkSebelumnya > IPK_MAX) {
            System.out.printf("Error: IPK sebelumnya harus antara %.1f dan %.1f.%n", IPK_MIN, IPK_MAX);
            return;
        }
        this.ipkSebelumnya = ipkSebelumnya;
    }

    public Dosen getDosenWali() {
        return dosenWali;
    }

    public void setDosenWali(Dosen dosenWali) {
        this.dosenWali = dosenWali;
    }

    // KRS getters
    public MataKuliah[] getKrs() {
        // kembalikan copy array berukuran jumlahKrs
        MataKuliah[] copy = new MataKuliah[jumlahKrs];
        System.arraycopy(krs, 0, copy, 0, jumlahKrs);
        return copy;
    }

    public int getJumlahKrs() {
        return jumlahKrs;
    }

    // ------------------------
    // KRS management
    // ------------------------
    // helper: hitung total SKS saat ini
    public int hitungTotalSks() {
        int total = 0;
        for (int i = 0; i < jumlahKrs; i++) {
            MataKuliah mk = krs[i];
            if (mk != null)
                total += mk.getSks();
        }
        return total;
    }

    // tambahMataKuliah: menambahkan MK ke KRS dengan validasi
    public boolean tambahMataKuliah(MataKuliah mk) {
        if (mk == null) {
            System.out.println("Error: MataKuliah tidak boleh null.");
            return false;
        }
        if (mk.getKodeMatkul() == null || mk.getKodeMatkul().trim().isEmpty()) {
            System.out.println("Error: Kode mata kuliah tidak valid.");
            return false;
        }
        // validasi duplikat kode
        for (int i = 0; i < jumlahKrs; i++) {
            if (krs[i] != null && mk.getKodeMatkul().equalsIgnoreCase(krs[i].getKodeMatkul())) {
                System.out.println("Error: Mata kuliah dengan kode " + mk.getKodeMatkul() + " sudah terdaftar di KRS.");
                return false;
            }
        }
        // validasi kapasitas KRS
        if (jumlahKrs >= krs.length) {
            System.out.println("Error: Kapasitas KRS penuh. Tidak bisa menambahkan mata kuliah lagi.");
            return false;
        }
        // validasi total SKS maksimal
        int totalSksSekarang = hitungTotalSks();
        if (totalSksSekarang + mk.getSks() > TOTAL_SKS_MAX) {
            System.out.println(
                    "Error: Menambahkan MK ini akan melebihi batas total SKS maksimal (" + TOTAL_SKS_MAX + ").");
            return false;
        }
        // validasi sks MK itu sendiri (MataKuliah setter harus sudah memvalidasi)
        int sks = mk.getSks();
        if (sks < 1 || sks > 6) {
            System.out.println("Error: SKS mata kuliah tidak valid (harus 1-6).");
            return false;
        }
        // semua validasi lulus -> tambahkan
        krs[jumlahKrs++] = mk;
        System.out.println("Sukses: Mata kuliah " + mk.getKodeMatkul() + " ditambahkan ke KRS.");
        return true;
    }

    // hapusMataKuliah: menghapus berdasarkan kode (case-insensitive)
    public boolean hapusMataKuliah(String kode) {
        if (kode == null || kode.trim().isEmpty()) {
            System.out.println("Error: Kode tidak valid.");
            return false;
        }
        String k = kode.trim();
        for (int i = 0; i < jumlahKrs; i++) {
            if (krs[i] != null && k.equalsIgnoreCase(krs[i].getKodeMatkul())) {
                // geser sisa elemen ke kiri
                for (int j = i; j < jumlahKrs - 1; j++) {
                    krs[j] = krs[j + 1];
                }
                krs[jumlahKrs - 1] = null;
                jumlahKrs--;
                System.out.println("Sukses: Mata kuliah dengan kode " + kode + " dihapus dari KRS.");
                return true;
            }
        }
        System.out.println("Info: Mata kuliah dengan kode " + kode + " tidak ditemukan di KRS.");
        return false;
    }

    // tampilKRS: menampilkan seluruh MK yang diambil
    public void tampilKRS() {
        System.out.println("==================================");
        System.out.println("KRS untuk: " + (nama.isEmpty() ? "-" : nama) + " (" + nim + ")");
        System.out.println("----------------------------------");
        if (jumlahKrs == 0) {
            System.out.println("Belum ada mata kuliah terdaftar.");
            return;
        }
        int totalSks = 0;
        for (int i = 0; i < jumlahKrs; i++) {
            MataKuliah mk = krs[i];
            if (mk != null) {
                System.out.printf("%d. %s - %s (%d SKS)%n", i + 1, mk.getKodeMatkul(), mk.getNamaMk(), mk.getSks());
                totalSks += mk.getSks();
            }
        }
        System.out.println("----------------------------------");
        System.out.println("Total MK: " + jumlahKrs + " | Total SKS: " + totalSks);
    }

    // ------------------------
    // tampilData (lengkap) - memanfaatkan getter
    // ------------------------
    public void tampilData() {
        System.out.println("================================================");
        System.out.println("NIM\t\t: " + getNim());
        System.out.println("Nama\t\t: " + getNama());
        System.out.println("Prodi\t\t: " + (getProdi() != null ? getProdi() : "-"));
        System.out.println("Umur\t\t: " + getUmur());
        System.out.println("IPK Saat Ini\t: " + getIpk());
        System.out.println("IPK Sebelumnya\t: " + ipkSebelumnya);
        System.out.println("Semester\t: " + semester);
        System.out.println("Status Aktif\t: " + (aktif ? "Aktif" : "Cuti/Tidak Aktif"));
        System.out.println("Nama Dosen Wali\t: " + (dosenWali != null ? dosenWali.getNama() : "Belum ditentukan"));
        System.out.println("Jumlah MK di KRS: " + jumlahKrs + " | Total SKS: " + hitungTotalSks());
    }
}