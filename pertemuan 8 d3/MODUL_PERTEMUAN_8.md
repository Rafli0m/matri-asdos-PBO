# MODUL PRAKTIKUM PBO — PERTEMUAN 8
## Topik: Kelas Abstrak (Abstract Class), Method Abstrak, Keyword `final`, dan Polimorfisme

---

## 📌 Daftar Isi
1. [Tujuan Pembelajaran](#1-tujuan-pembelajaran)
2. [Konsep Teori Utama](#2-konsep-teori-utama)
   - [Kelas Abstrak (Abstract Class)](#a-kelas-abstrak-abstract-class)
   - [Method Abstrak (Abstract Method)](#b-method-abstrak-abstract-method)
   - [Keyword `final`](#c-keyword-final)
   - [Polimorfisme (Polymorphism)](#d-polimorfisme-polymorphism)
3. [Bedah Kode 1: Latihan 1 (Perhitungan Berat Badan Ideal)](#3-bedah-kode-1-latihan-1-perhitungan-berat-badan-ideal)
4. [Bedah Kode 2: Latihan 2 (Luas & Keliling Bangun Datar)](#4-bedah-kode-2-latihan-2-luas--keliling-bangun-datar)
5. [Bedah Kode 3: Tugas (Ciri-Ciri Makhluk Hidup)](#5-bedah-kode-3-tugas-ciri-ciri-makhluk-hidup)
6. [Struktur Package & Solusi Name Collision di VS Code](#6-struktur-package--solusi-name-collision-di-vs-code)
7. [Catatan Tanya-Jawab untuk Asisten Dosen (FAQ)](#7-catatan-tanya-jawab-untuk-asisten-dosen-faq)

---

## 1. Tujuan Pembelajaran
Setelah menyelesaikan praktikum ini, mahasiswa diharapkan mampu:
1. Memahami konsep serta fungsi **Abstract Class** sebagai kelas induk (*superclass*) dalam hierarki pewarisan (*inheritance*).
2. Mendeklarasikan dan mengimplementasikan **Abstract Method** melalui mekanisme *method overriding* pada subclass.
3. Menggunakan keyword **`final`** pada class dan method untuk membatasi pewarisan dan overriding.
4. Menerapkan konsep **Polimorfisme** menggunakan array bertipe abstract class untuk memproses objek-objek turunannya.

---

## 2. Konsep Teori Utama

### A. Kelas Abstrak (Abstract Class)
* Kelas abstrak adalah kelas yang dideklarasikan dengan kata kunci `abstract`.
* **Karakteristik penting:**
  1. **Tidak dapat diinstansiasi secara langsung** (tidak boleh `new Manusia(...)`).
  2. Berfungsi sebagai **kerangka dasar (blueprint)** bagi kelas-kelas turunannya.
  3. Dapat memiliki atribut variabel, constructor, method konkrit (memiliki implementasi `{}`), dan method abstrak.

### B. Method Abstrak (Abstract Method)
* Method yang dideklarasikan dengan kata kunci `abstract` dan **tidak memiliki body/isi kode** (diakhiri tanda titik koma `;`).
* **Aturan:**
  1. Hanya boleh dibuat di dalam kelas abstrak.
  2. **Wajib dioverride** oleh subclass konkrit pertama yang menurunkannya. Jika subclass tidak mengoverride method ini, subclass tersebut juga harus dideklarasikan sebagai `abstract`.

```java
public abstract double HtgBBI(); // Tanpa kurung kurawal {}
```

### C. Keyword `final`
Digunakan untuk mengunci suatu elemen agar tidak dapat diubah:
1. **Pada Variabel:** Menjadikan nilai variabel konstan (tidak bisa diubah setelah diinisialisasi).
2. **Pada Method:** Mencegah method tersebut di-override oleh kelas turunan di bawahnya.
3. **Pada Class:** Mencegah class tersebut diturunkan / di-extends oleh class lain.

### D. Polimorfisme (Polymorphism)
Kemampuan suatu referensi bertipe kelas induk (*superclass*) untuk menunjuk ke objek dari berbagai kelas turunan (*subclass*).
Contoh:
```java
Manusia[] m = new Manusia[2];
m[0] = new Laki_Laki(170); // Polimorfisme: referensi Manusia menampung objek Laki_Laki
m[1] = new Perempuan(160); // Polimorfisme: referensi Manusia menampung objek Perempuan
```

---

## 3. Bedah Kode 1: Latihan 1 (Perhitungan Berat Badan Ideal)

Lokasi file: `latihan/latihan/Main.java`

```mermaid
classDiagram
    class Manusia {
        <<abstract>>
        -double TinggiBadan
        +Manusia(double TB)
        +getTB() double
        +HtgBBI()* double
    }
    class Laki_Laki {
        +Laki_Laki(double TB)
        +HtgBBI() double
    }
    class Perempuan {
        <<final>>
        +Perempuan(double TB)
        +HtgBBI() double
    }
    Manusia <|-- Laki_Laki : extends
    Manusia <|-- Perempuan : extends
```

### Penjelasan Baris per Baris:

#### Bagian 1: Deklarasi Package & Import
```java
package latihan;
import java.io.*;
```
* `package latihan;`: Menempatkan file ini ke dalam namespace `latihan` agar tidak bentrok dengan class di folder lain.
* `import java.io.*;`: Mengimpor pustaka input/output Java untuk membaca masukan pengguna via `BufferedReader` dan `InputStreamReader`.

#### Bagian 2: Abstract Class `Manusia`
```java
abstract class Manusia {
    private double TinggiBadan;

    public Manusia(double TB) {
        TinggiBadan = TB;
    }

    public double getTB() {
        return TinggiBadan;
    }

    public abstract double HtgBBI();
}
```
* `abstract class Manusia`: Menjadi kelas induk hierarki tertinggi.
* `private double TinggiBadan;`: Menerapkan prinsip enkapsulasi data.
* `public Manusia(double TB)`: Constructor untuk menginisialisasi nilai tinggi badan saat objek dibuat.
* `public double getTB()`: Method getter untuk mengakses nilai `TinggiBadan` secara aman dari luar class.
* `public abstract double HtgBBI();`: Method abstrak perhitungan Berat Badan Ideal. Logika rumus tidak didefinisikan di sini karena rumus pria dan wanita berbeda.

#### Bagian 3: Subclass `Laki_Laki`
```java
class Laki_Laki extends Manusia {
    public Laki_Laki(double TB) {
        super(TB);
    }

    public double HtgBBI() {
        return (super.getTB() - 100) * 0.9;
    }
}
```
* `super(TB);`: Memanggil constructor milik superclass (`Manusia`) untuk mengisi nilai `TinggiBadan`.
* `public double HtgBBI()`: Meng-override method abstrak `HtgBBI()` dengan rumus khusus laki-laki: `(TB - 100) * 0.9`.

#### Bagian 4: Final Subclass `Perempuan`
```java
final class Perempuan extends Manusia {
    public Perempuan(double TB) {
        super(TB);
    }

    public final double HtgBBI() {
        return (super.getTB() - 100) * 0.8;
    }
}
```
* `final class Perempuan`: Menandakan kelas ini tidak boleh memiliki kelas turunan lagi.
* `public final double HtgBBI()`: Meng-override method `HtgBBI()` dengan rumus khusus perempuan: `(TB - 100) * 0.8`. Keyword `final` memastikan method ini terkunci.

#### Bagian 5: Class Driver `Main`
```java
public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Manusia[] m = new Manusia[2];
        int x = 0;

        do {
            System.out.println("User " + (x + 1));
            System.out.print("Masukkan tinggi badan anda (cm) = ");
            double t = Double.parseDouble(br.readLine());
            System.out.print("Masukkan jenis kelamin anda (L/P) = ");
            String jk = br.readLine();

            if (jk.toUpperCase().equals("L")) {
                m[x] = new Laki_Laki(t);
                System.out.println("Berat badan ideal laki-laki ini anda adalah " + m[x].HtgBBI());
                System.out.println();
            } else {
                m[x] = new Perempuan(t);
                System.out.println("Berat badan ideal perempuan ini anda adalah " + m[x].HtgBBI());
                System.out.println();
            }
            x++;
        } while (x < 2);
    }
}
```
* `Manusia[] m = new Manusia[2];`: Membuat array polimorfik bertipe `Manusia`. Array ini mampu menampung objek `Laki_Laki` maupun `Perempuan`.
* `BufferedReader br = ...`: Membaca input teks dari keyboard baris per baris.
* `Double.parseDouble(br.readLine())`: Mengonversi input string angka menjadi tipe data `double`.
* `m[x].HtgBBI()`: Dynamic Method Dispatch — Java secara otomatis memanggil rumus yang tepat sesuai objek riil yang sedang disimpan pada `m[x]`.

---

## 4. Bedah Kode 2: Latihan 2 (Luas & Keliling Bangun Datar)

Lokasi file: `latihan/latihan/Latihan2.java`

Contoh tambahan ini memperlihatkan bahwa sebuah **abstract class** juga boleh memiliki **method konkrit bertipe `final`** (`tampilkanInfo()`) yang langsung memanggil abstract method (`hitungLuas()` dan `hitungKeliling()`), serta memiliki lebih dari satu abstract method yang wajib diimplementasikan oleh masing-masing subclass.

```mermaid
classDiagram
    class BangunDatar {
        <<abstract>>
        -String nama
        +BangunDatar(String nama)
        +getNama() String
        +hitungLuas()* double
        +hitungKeliling()* double
        +tampilkanInfo() void
    }
    class Persegi {
        -double sisi
        +Persegi(double sisi)
        +hitungLuas() double
        +hitungKeliling() double
    }
    class PersegiPanjang {
        -double panjang
        -double lebar
        +PersegiPanjang(double panjang, double lebar)
        +hitungLuas() double
        +hitungKeliling() double
    }
    class Lingkaran {
        <<final>>
        -double jariJari
        +Lingkaran(double jariJari)
        +hitungLuas() double
        +hitungKeliling() double
    }
    BangunDatar <|-- Persegi : extends
    BangunDatar <|-- PersegiPanjang : extends
    BangunDatar <|-- Lingkaran : extends
```

### Penjelasan Baris per Baris:

#### Bagian 1: Abstract Class `BangunDatar`
```java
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
        System.out.printf("Luas     : %.2f%n", hitungLuas());
        System.out.printf("Keliling : %.2f%n%n", hitungKeliling());
    }
}
```
* `package latihan;`: Berada dalam package yang sama dengan `Main.java` tanpa konflik karena seluruh nama class-nya berbeda (`BangunDatar`, `Persegi`, `PersegiPanjang`, `Lingkaran`, `Latihan2`).
* `hitungLuas()` & `hitungKeliling()`: Dua **abstract method** yang wajib diimplementasikan oleh semua turunan konkritnya.
* `public final void tampilkanInfo()`: Method konkrit bertipe **`final`** di dalam abstract class. Subclass tidak boleh mengubah format tampilannya, tetapi hasil perhitungan `hitungLuas()` dan `hitungKeliling()` tetap mengikuti implementasi masing-masing objek saat runtime.

#### Bagian 2: Subclass `Persegi`, `PersegiPanjang`, dan `final class Lingkaran`
```java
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

final class Lingkaran extends BangunDatar {
    private double jariJari;

    public Lingkaran(double jariJari) {
        super("Lingkaran");
        this.jariJari = jariJari;
    }

    @Override
    public final double hitungLuas() {
        return Math.PI * jariJari * jariJari;
    }

    @Override
    public final double hitungKeliling() {
        return 2 * Math.PI * jariJari;
    }
}
```
* `super("Persegi")` / `super("Persegi Panjang")` / `super("Lingkaran")`: Memanggil constructor `BangunDatar` untuk mengisi nama bangun datar secara otomatis.
* `@Override`: Menandai bahwa method tersebut mengimplementasikan ulang method abstrak dari `BangunDatar`.
* `final class Lingkaran` dan `public final double hitungLuas()`: Mengunci class dan method agar tidak dapat diturunkan maupun di-override ulang.

#### Bagian 3: Class Driver `Latihan2`
```java
public class Latihan2 {
    public static void main(String[] args) {
        BangunDatar[] daftarBangun = new BangunDatar[3];
        daftarBangun[0] = new Persegi(5);
        daftarBangun[1] = new PersegiPanjang(8, 4);
        daftarBangun[2] = new Lingkaran(7);

        for (BangunDatar bd : daftarBangun) {
            bd.tampilkanInfo();
        }
    }
}
```
* `BangunDatar[] daftarBangun`: Array polimorfik yang menampung berbagai objek bangun datar (`Persegi`, `PersegiPanjang`, `Lingkaran`), lalu menampilkan seluruh luas dan kelilingnya lewat satu perulangan singkat `bd.tampilkanInfo()`.

---

## 5. Bedah Kode 3: Tugas (Ciri-Ciri Makhluk Hidup)

Lokasi file: `tugas/tugas/Main.java`

```mermaid
classDiagram
    class MakhlukHidup {
        <<abstract>>
        -String nama
        +MakhlukHidup(String nama)
        +getNama() String
        +cetakCiri()* void
    }
    class Manusia {
        +Manusia(String nama)
        +cetakCiri() void
    }
    class Hewan {
        -String alatPernapasan
        -String caraBergerak
        +Hewan(String nama, String pernapasan, String gerak)
        +cetakCiri() void
    }
    class Tumbuhan {
        -boolean berklorofil
        +Tumbuhan(String nama, boolean klorofil)
        +cetakCiri() void
    }
    MakhlukHidup <|-- Manusia : extends
    MakhlukHidup <|-- Hewan : extends
    MakhlukHidup <|-- Tumbuhan : extends
```

### Penjelasan Baris per Baris:

#### Bagian 1: Abstract Class `MakhlukHidup`
```java
package tugas;

abstract class MakhlukHidup {
    private String nama;

    public MakhlukHidup(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public abstract void cetakCiri();
}
```
* Mendefinisikan kontrak umum bahwa setiap makhluk hidup memiliki nama dan wajib memiliki kemampuan `cetakCiri()`.

#### Bagian 2: Subclass `Manusia`
```java
class Manusia extends MakhlukHidup {
    public Manusia(String nama) {
        super(nama);
    }

    public void cetakCiri() {
        System.out.println("=== Ciri-ciri Manusia: " + getNama() + " ===");
        System.out.println("1. Bernapas menggunakan paru-paru.");
        System.out.println("2. Bergerak aktif dengan dua kaki (bipedal).");
        System.out.println("3. Berkembang biak secara vivipar (melahirkan).");
        System.out.println("4. Memiliki akal budi, bahasa verbal, dan kesadaran diri.\n");
    }
}
```
* Mengimplementasikan ciri khas biologis dan intelektual manusia.

#### Bagian 3: Subclass `Hewan`
```java
class Hewan extends MakhlukHidup {
    private String alatPernapasan;
    private String caraBergerak;

    public Hewan(String nama, String alatPernapasan, String caraBergerak) {
        super(nama);
        this.alatPernapasan = alatPernapasan;
        this.caraBergerak = caraBergerak;
    }

    public void cetakCiri() {
        System.out.println("=== Ciri-ciri Hewan: " + getNama() + " ===");
        System.out.println("1. Bernapas menggunakan " + alatPernapasan + ".");
        System.out.println("2. Bergerak secara aktif (" + caraBergerak + ").");
        System.out.println("3. Merupakan organisme heterotrof.\n");
    }
}
```
* Memiliki fleksibilitas atribut dinamis (`alatPernapasan` dan `caraBergerak`) untuk mengakomodasi berbagai jenis hewan (ikan, burung, mamalia).

#### Bagian 4: Subclass `Tumbuhan`
```java
class Tumbuhan extends MakhlukHidup {
    private boolean berklorofil;

    public Tumbuhan(String nama, boolean berklorofil) {
        super(nama);
        this.berklorofil = berklorofil;
    }

    public void cetakCiri() {
        System.out.println("=== Ciri-ciri Tumbuhan: " + getNama() + " ===");
        System.out.println("1. Organisme autotrof yang melakukan fotosintesis" + (berklorofil ? " (memiliki klorofil)." : "."));
        System.out.println("2. Bergerak secara pasif.");
        System.out.println("3. Berkembang biak secara generatif atau vegetatif.\n");
    }
}
```
* Menjelaskan ciri organisme autotrof yang melakukan fotosintesis.

#### Bagian 5: Class Driver `Main`
```java
public class Main {
    public static void main(String[] args) {
        MakhlukHidup[] daftarMakhluk = new MakhlukHidup[3];
        daftarMakhluk[0] = new Manusia("Homo Sapiens");
        daftarMakhluk[1] = new Hewan("Ikan Hiu", "insang", "berenang menggunakan sirip");
        daftarMakhluk[2] = new Tumbuhan("Pohon Beringin", true);

        for (MakhlukHidup mh : daftarMakhluk) {
            mh.cetakCiri();
        }
    }
}
```
* Perulangan `for-each` memanggil `mh.cetakCiri()`. Meskipun tipe array-nya seragam (`MakhlukHidup`), output yang keluar berbeda-beda sesuai objek aslinya (Polimorfisme murni).

---

## 6. Struktur Package & Solusi Name Collision di VS Code

### Masalah Name Collision
Ketika dua folder (`latihan` dan `tugas`) berada di dalam satu workspace yang sama dan keduanya memiliki class bernama `Manusia` **tanpa deklarasi package**, Java Language Server (Eclipse JDT) di VS Code akan menggabungkan keduanya ke dalam satu default package. Akibatnya:
* `class Manusia` milik tugas menimpa `class Manusia` milik latihan.
* Muncul error: `The method HtgBBI() is undefined for the type Manusia`.

### Solusi Praktis
Gunakan deklarasi `package`:
* Pada file latihan: `package latihan;`
* Pada file tugas: `package tugas;`

Dengan cara ini, masing-masing class memiliki nama lengkap yang terisolasi: `latihan.Manusia` dan `tugas.Manusia`.

---

## 7. Catatan Tanya-Jawab untuk Asisten Dosen (FAQ)

| Pertanyaan Praktikan | Jawaban Singkat Asdos |
| :--- | :--- |
| **Kenapa class `Manusia` harus abstrak?** | Karena manusia dalam konteks ini adalah konsep umum. Rumus perhitungan berat badan ideal baru bisa dihitung jika jenis kelaminnya sudah spesifik (Laki-laki atau Perempuan). |
| **Bisakah kita membuat `new Manusia(...)`?** | Tidak bisa. Java melarang instansiasi langsung dari abstract class demi menjaga integritas desain OOP. |
| **Apa bedanya Method Biasa dengan Abstract Method?** | Method biasa memiliki badan kode `{ ... }`. Abstract method hanya berupa deklarasi nama method dan parameter tanpa kurung kurawal, diakhiri dengan titik koma `;`. |
| **Apa fungsi keyword `final` pada class `Perempuan`?** | Mencegah class `Perempuan` dijadikan superclass bagi class lain di masa mendatang. |
| **Kenapa di satu file hanya ada satu `public class`?** | Merupakan aturan sintaksis Java. Compiler Java mengharuskan nama file `.java` persis sama dengan nama `public class` di dalamnya. Class lainnya harus berstatus default/package-private. |
| **Apa keuntungan memakai array `Manusia[]` dibanding membuat variabel terpisah?** | Keuntungannya adalah Polimorfisme. Kita bisa memproses banyak objek yang berbeda jenis dalam satu loop tunggal tanpa perlu banyak percabangan `if-else`. |
