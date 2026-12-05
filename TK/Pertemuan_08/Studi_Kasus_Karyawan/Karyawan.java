public class Karyawan {
    private String nama;
    private String pendidikan;
    private String status;
    private int thnMasuk;

    public Karyawan(String nama, String pendidikan, String status, int thnMasuk) {
        this.nama = nama;
        this.pendidikan = pendidikan;
        this.status = status;
        this.thnMasuk = thnMasuk;
    }

    public String getNama() {
        return nama;
    }

    public String getPendidikan() {
        return pendidikan;
    }

    public String getStatus() {
        return status;
    }

    public int getThnMasuk() {
        return thnMasuk;
    }

    protected int hitungMasaKerja(int thnMasuk) {
        return 2026 - thnMasuk;
    }

    public double GajiPokok() {
        double gajiPokok;
        if (pendidikan.equalsIgnoreCase("S1")) {
            gajiPokok = 5000000;
        } else if (pendidikan.equalsIgnoreCase("D3")) {
            gajiPokok = 4000000;
        } else {
            gajiPokok = 3000000;
        }
        return gajiPokok;
    }
}
