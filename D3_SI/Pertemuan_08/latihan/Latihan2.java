package latihan;

abstract class BangunDatar {
    private String nama;

    public BangunDatar(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public abstract double hitungLuas();

    public abstract double hitungKeliling();

    public final void tampilkanInfo() {
        System.out.println("=== " + nama + " ===");
        System.out.printf("Luas     : ", hitungLuas());
        System.out.printf("Keliling : ", hitungKeliling());
    }
}

class Persegi extends BangunDatar {
    private double sisi;

    public Persegi(double sisi) {
        super("Persegi");
        this.sisi = sisi;
    }

    @Override
    public double hitungLuas() {
        return sisi * sisi;
    }

    @Override
    public double hitungKeliling() {
        return 4 * sisi;
    }
}

class PersegiPanjang extends BangunDatar {
    private double panjang;
    private double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        super("Persegi Panjang");
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double hitungLuas() {
        return panjang * lebar;
    }

    @Override
    public double hitungKeliling() {
        return 2 * (panjang + lebar);
    }
}


public class Latihan2 {
    public static void main(String[] args) {
        BangunDatar[] daftarBangun = new BangunDatar[2];
        daftarBangun[0] = new Persegi(5);
        daftarBangun[1] = new PersegiPanjang(8, 4);

        for (BangunDatar bd : daftarBangun) {
            bd.tampilkanInfo();
        }
    }
}
