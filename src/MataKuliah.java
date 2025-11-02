public class MataKuliah {
    private String kode_matkul;
    private String namaMk;
    private int sks;

    // Constructor default
    public MataKuliah() {
    }

    // Constructor lengkap
    public MataKuliah(String kode_matkul, String namaMk, int sks) {
        setKodeMatkul(kode_matkul);
        setNamaMk(namaMk);
        setSks(sks);
    }

    // Getter dan Setter
    public String getKodeMatkul() {
        return kode_matkul;
    }

    public void setKodeMatkul(String kode_matkul) {
        if (kode_matkul == null || kode_matkul.trim().isEmpty()) {
            System.out.println("Kode mata kuliah tidak boleh kosong!");
        } else {
            this.kode_matkul = kode_matkul;
        }
    }

    public String getNamaMk() {
        return namaMk;
    }

    public void setNamaMk(String namaMk) {
        this.namaMk = namaMk;
    }

    public int getSks() {
        return sks;
    }

    public void setSks(int sks) {
        if (sks < 1 || sks > 6) {
            System.out.println("Jumlah SKS harus antara 1 hingga 6!");
        } else {
            this.sks = sks;
        }
    }

    // Method info()
    public void info() {
        System.out.println(kode_matkul + " - " + namaMk + " (" + sks + " SKS)");
    }
}
