import java.util.Scanner;

// [BAGIAN 1: Class & Atribut - Bobot 15 Poin]
class Barang {
    String namaBarang;
    double harga;
    int jumlah;

    // [BAGIAN 2: Constructor Berparameter - Bobot 15 Poin]
    public Barang(String namaBarang, double harga, int jumlah) {
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    // [BAGIAN 3: Method Perhitungan - Total Bobot 35 Poin]
    // 3a. Method hitungTotal() - (10 Poin)
    public double hitungTotal() {
        return harga * jumlah;
    }

    // 3b. Method hitungDiskon() - (15 Poin)
    public double hitungDiskon() {
        if (jumlah >= 5) {
            return 0.10 * hitungTotal();
        } else {
            return 0;
        }
    }

    // 3c. Method hitungBayar() - (10 Poin)
    public double hitungBayar() {
        return hitungTotal() - hitungDiskon();
    }
}

// [BAGIAN 4: Program Utama / Method main - Total Bobot 35 Poin]
public class Main {
    public static void main(String[] args) {
        // 4a. Deklarasi Array of Objects & Scanner - (10 Poin)
        Barang[] daftarBarang = new Barang[2];
        String namaBarang;
        double harga;
        int jumlah;

        Scanner scanner = new Scanner(System.in);

        // 4b. Perulangan for untuk input data & instansiasi objek - (15 Poin)
        for (int i = 0; i < 2; i++) {
            System.out.println("Masukkan data barang ke-" + (i + 1));
            System.out.print("Nama Barang : ");
            namaBarang = scanner.nextLine();
            System.out.print("Harga       : ");
            harga = scanner.nextDouble();
            System.out.print("Jumlah Beli : ");
            jumlah = scanner.nextInt();
            scanner.nextLine(); // Membersihkan sisa Enter (buffer)
            System.out.println();

            daftarBarang[i] = new Barang(namaBarang, harga, jumlah);
        }

        // 4c. Perulangan for untuk menampilkan data & hasil method - (10 Poin)
        System.out.println("=== RINCIAN PEMBELIAN BARANG ===");
        for (int i = 0; i < 2; i++) {
            System.out.println("Nama Barang : " + daftarBarang[i].namaBarang);
            System.out.println("Harga       : " + daftarBarang[i].harga);
            System.out.println("Jumlah Beli : " + daftarBarang[i].jumlah);
            System.out.println("Total Harga : " + daftarBarang[i].hitungTotal());
            System.out.println("Diskon      : " + daftarBarang[i].hitungDiskon());
            System.out.println("Total Bayar : " + daftarBarang[i].hitungBayar());
            System.out.println("================================");
        }

        scanner.close();
    }
}
