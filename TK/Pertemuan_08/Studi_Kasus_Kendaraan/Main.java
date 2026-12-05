public class Main {
    public static void main(String[] args) {
        Mobil m1 = new Mobil("avanza","Mobil", 2023);

        m1.setNoPlat("B 1234 XY");
        System.out.println("Mobil: "+m1.getMerk()+ "-" + m1.getNoPlat());
        System.out.println(m1.getJenis());
        System.out.println("Harga Sewa: "+m1.hargaSewa());
        System.out.println("Usia Kendaraan: "+m1.hitungUsia(m1.getthnProduksi()));
        System.out.println("Discount: "+ m1.hitungDiskon(m1.getthnProduksi()));

    }
}
