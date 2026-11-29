public class KaryawanTetap extends Karyawan {
    private String NIP;

    public KaryawanTetap(String nama, String pendidikan, String status, int thnMasuk){
        super(nama, pendidikan, status, thnMasuk);
    }

    public void setNIP(String NIP){
        this.NIP = NIP;
    }

    public String getNIP(){
        return NIP;
    }
    public double hitungTunjangan(int thnMasuk){
        int masaKerja = hitungMasaKerja(thnMasuk);
        double tunjangan;
        if (masaKerja >= 10){
            tunjangan = 1000000;
        } else if (masaKerja >= 5){
            tunjangan = 750000;
        } else {
            tunjangan = 500000;
        }
        return tunjangan;
    }
}
