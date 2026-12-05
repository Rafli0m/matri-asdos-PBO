// Menentukan bahwa file ini berada di dalam package 'latihan' (sesuai nama foldernya)
package latihan;

// Mengimpor semua class di package java.io (seperti BufferedReader & InputStreamReader) untuk membaca input keyboard
import java.io.*;

// ============================================================================
// 1. ABSTRACT CLASS MANUSIA (SUPERCLASS / CLASS INDUK)
// ============================================================================

// 'abstract class' berarti class ini menjadi kerangka dasar dan TIDAK BISA dibuat objeknya langsung (new Manusia(...))
abstract class Manusia {
    // Atribut 'private' (Enkapsulasi): hanya bisa diakses langsung dari dalam class Manusia itu sendiri
    private double TinggiBadan;

    // Constructor Manusia: dipanggil oleh subclass via super(TB) untuk menginisialisasi atribut TinggiBadan
    public Manusia(double TB) {
        // Mengisi atribut TinggiBadan dengan nilai parameter TB (tidak perlu 'this.' karena nama variabelnya berbeda)
        TinggiBadan = TB;
    } // Penutup blok constructor Manusia

    // Method getter (public): agar subclass atau class lain bisa membaca nilai TinggiBadan yang bersifat private
    public double getTB() {
        // Mengembalikan nilai atribut TinggiBadan kepada pemanggil method
        return TinggiBadan;
    } // Penutup blok method getTB()

    // Abstract method (tanpa body '{}'): mewajibkan setiap subclass konkret mendefinisikan rumus hitung BBI masing-masing
    public abstract double HtgBBI();
} // Penutup blok abstract class Manusia

// ============================================================================
// 2. SUBCLASS LAKI_LAKI (INHERITANCE / PEWARISAN)
// ============================================================================

// 'extends Manusia': Laki_Laki mewarisi sifat Manusia dan wajib mengimplementasikan abstract method HtgBBI()
class Laki_Laki extends Manusia {
    // Constructor Laki_Laki yang menerima parameter tinggi badan (TB)
    public Laki_Laki(double TB) {
        // Memanggil constructor superclass Manusia(double TB) di baris pertama untuk menyimpan tinggi badan
        super(TB);
    } // Penutup blok constructor Laki_Laki

    // Meng-override/mengimplementasikan method abstract HtgBBI() dari Manusia khusus untuk laki-laki
    public double HtgBBI() {
        // Menghitung BBI laki-laki: (TB - 100) * 0.9; memanggil super.getTB() untuk membaca TinggiBadan yang private
        return (super.getTB() - 100) * 0.9;
    } // Penutup blok method HtgBBI()
} // Penutup blok class Laki_Laki

// ============================================================================
// 3. FINAL SUBCLASS PEREMPUAN
// ============================================================================

// Keyword 'final' pada class: Perempuan mewarisi Manusia dan TIDAK BISA diwariskan lagi (tidak bisa di-extends)
final class Perempuan extends Manusia {
    // Constructor Perempuan yang menerima parameter tinggi badan (TB)
    public Perempuan(double TB) {
        // Memanggil constructor superclass Manusia(double TB) untuk menyimpan nilai tinggi badan
        super(TB);
    } // Penutup blok constructor Perempuan

    // Keyword 'final' pada method: implementasi rumus BBI perempuan bersifat final dan tidak bisa di-override lagi
    public final double HtgBBI() {
        // Menghitung BBI perempuan: (TB - 100) * 0.8; memanggil super.getTB() untuk mengambil nilai TinggiBadan
        return (super.getTB() - 100) * 0.8;
    } // Penutup blok method HtgBBI()
} // Penutup blok final class Perempuan

// ============================================================================
// 4. CLASS UTAMA / PROGRAM DRIVER (INPUT USER & POLIMORFISME)
// ============================================================================

// 'public class Main': nama public class wajib sama persis dengan nama file (Main.java)
public class Main {
    // Method main sebagai titik awal program; 'throws Exception' meneruskan potensi error I/O (readLine) tanpa try-catch
    public static void main(String[] args) throws Exception {
        // Membuat objek BufferedReader untuk membaca input teks per baris dari keyboard (System.in) via InputStreamReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // Membuat array bertipe induk 'Manusia' berkapasitas 2 elemen untuk menampung objek Laki_Laki/Perempuan (Polimorfisme)
        Manusia[] m = new Manusia[2];
        // Variabel penghitung (counter) sekaligus indeks array, dimulai dari 0 (User 1 = indeks 0, User 2 = indeks 1)
        int x = 0;

        // Perulangan do-while: blok dijalankan minimal 1 kali dulu, baru kondisi diperiksa di akhir blok
        do {
            // Menampilkan nomor user; tanda kurung (x + 1) memastikan penjumlahan angka dilakukan sebelum digabung ke String
            System.out.println("User " + (x + 1));
            // Mencetak teks permintaan input tinggi badan tanpa pindah baris (print)
            System.out.print("Masukkan tinggi badan anda (cm) = ");
            // br.readLine() membaca input sebagai String, lalu Double.parseDouble() mengubahnya menjadi angka desimal double
            double t = Double.parseDouble(br.readLine());
            // Mencetak teks permintaan input jenis kelamin tanpa pindah baris (print)
            System.out.print("Masukkan jenis kelamin anda (L/P) = ");
            // Membaca input teks jenis kelamin dari user sebagai String
            String jk = br.readLine();

            // Mengubah jk ke huruf besar (toUpperCase) lalu membandingkan isinya dengan "L" memakai .equals() (bukan ==)
            if (jk.toUpperCase().equals("L")) {
                // Membuat objek Laki_Laki dengan tinggi t dan menyimpannya ke array Manusia (Polimorfisme)
                m[x] = new Laki_Laki(t);
                // Memanggil m[x].HtgBBI() secara polimorfik (menjalankan rumus Laki_Laki) lalu mencetak hasilnya
                System.out.println("Berat badan ideal laki-laki ini anda adalah " + m[x].HtgBBI());
                // Mencetak 1 baris kosong sebagai pemisah tampilan antar user
                System.out.println();
            // Cabang jika input jenis kelamin bukan "L" / "l" (dianggap perempuan)
            } else {
                // Membuat objek Perempuan dengan tinggi t dan menyimpannya ke array Manusia (Polimorfisme)
                m[x] = new Perempuan(t);
                // Memanggil m[x].HtgBBI() secara polimorfik (menjalankan rumus Perempuan) lalu mencetak hasilnya
                System.out.println("Berat badan ideal perempuan ini anda adalah " + m[x].HtgBBI());
                // Mencetak 1 baris kosong sebagai pemisah tampilan antar user
                System.out.println();
            } // Penutup blok percabangan if-else
            // Menambah nilai counter x sebesar 1 (x = x + 1) untuk lanjut ke indeks & user berikutnya
            x++;
        // Kondisi perulangan: ulangi terus selama x masih kurang dari 2 (berjalan untuk x = 0 dan x = 1)
        } while (x < 2);
    } // Penutup blok method main
} // Penutup blok class Main
