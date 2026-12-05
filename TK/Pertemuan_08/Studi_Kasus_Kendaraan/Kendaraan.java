public class Kendaraan{
    private String Merk;
    private String Jenis;
    private  int thnProduksi;

    public Kendaraan(String Merk, String Jenis, int thnProduksi){
        this.Merk = Merk;
        this.Jenis = Jenis;
        this.thnProduksi = thnProduksi;
    }
    public String getMerk(){
        return Merk;
    }
    public String getJenis(){
        return Jenis;
    }
    public int getthnProduksi(){
        return thnProduksi;
    }
    protected  int hitungUsia(int thnProduksi){
        return 2026 - thnProduksi;
    }
    public double hargaSewa(){
        double harga;
        if(Jenis.equalsIgnoreCase("Mobil")){
            harga = 350000;
        }else {
            harga = 120000;
        }

        if (thnProduksi >= 2020){
            return harga + 50000;
        }else if(thnProduksi >= 2015){
            return  harga;
        }
        return harga - 50000;
    }
    

}