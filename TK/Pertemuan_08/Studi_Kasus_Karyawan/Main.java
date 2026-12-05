public class Main {
    public static void main(String[] args) {
        KaryawanTetap k1 = new KaryawanTetap("Rafli", "S1", "Tetap", 2016);

        k1.setNIP("10767282");
        System.out.println(k1.GajiPokok());
        System.out.println(k1.hitungMasaKerja(k1.getThnMasuk()));
    }
}
