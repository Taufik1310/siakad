public class Dosen {
    private int nidn;
    private String nama;
    private String prodi;
    private String status_dosen;
    private String password;
    
    public int getNidn() {
        return nidn;
    }
    
    public String getNama() {
        return nama;
    }
    
    public String getProdi() {
        return prodi;
    }
    
    public String getStatusDosen() {
        return status_dosen;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setNidn(int nidn) {
        this.nidn = nidn;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public void setProdi(String prodi) {
        this.prodi = prodi;
    }
    
    public void setStatusDosen(String status_dosen) {
        this.status_dosen = status_dosen;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public Dosen() {
        this.nidn = 0;
        this.nama = "";
        this.prodi = "";
        this.status_dosen = "";
        this.password = "";
    }
    
    public Dosen(int nidn, String nama, String status_dosen, String prodi, String password) {
        this.nidn = nidn;
        this.nama = nama;
        this.prodi = prodi;
        this.status_dosen = status_dosen;
        this.password = password;
    }
    
    void info() {
        System.out.println("==============================================");
        System.out.println("Data Dosen");
        System.out.println("----------------------------------------------");
        System.out.println("NIDN\t\t: " + nidn);
        System.out.println("Nama\t\t: " + nama);
        System.out.println("Status Dosen\t: " + status_dosen);
        System.out.println("Program Studi\t: " + prodi);
        System.out.println("Password Akun\t: " + password);
    }
}
