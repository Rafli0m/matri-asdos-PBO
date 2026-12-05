public class Mobil extends Kendaraan{
    private String noPlat;

    public Mobil(String Merk, String Jenis, int thnProduksi){
        super(Merk, Jenis, thnProduksi);
    }
    public void setNoPlat(String noPlat){
        this.noPlat = noPlat;
    }
    public String getNoPlat(){
        return noPlat;
    }
    public double hitungDiskon(int thnProduksi){
        int usia = hitungUsia(thnProduksi);
        if (usia >= 10){
            return 100000;
        }else if (usia >= 5){
            return  50000;
        }
        return  0;
    }
}
