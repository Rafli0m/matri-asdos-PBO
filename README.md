# Materi & Praktikum Pemrograman Berorientasi Objek (PBO)

Repositori ini berisi kumpulan materi, modul panduan, latihan, tugas, kuis, serta studi kasus praktikum **Pemrograman Berorientasi Objek (PBO)** dalam bahasa pemrograman Java. Struktur direktori dipisahkan secara rapi berdasarkan program studi (**D3 Sistem Informasi** dan **Teknik Komputer**), dengan materi fondasi **Pertemuan 1 dan Pertemuan 2** tersedia di masing-masing folder agar setiap kelas memiliki arsip praktikum yang lengkap.

---

## 📑 Daftar Isi

- [Materi & Praktikum Pemrograman Berorientasi Objek (PBO)](#materi--praktikum-pemrograman-berorientasi-objek-pbo)
  - [📑 Daftar Isi](#-daftar-isi)
  - [🗂️ Gambaran Struktur Direktori](#️-gambaran-struktur-direktori)
  - [📂 1. Kelas D3 Sistem Informasi (`D3_SI/`)](#-1-kelas-d3-sistem-informasi-d3_si)
    - [`D3_SI/Pertemuan_01` — Pengenalan Dasar Java](#d3_sipertemuan_01--pengenalan-dasar-java)
    - [`D3_SI/Pertemuan_02` — Variabel, Tipe Data, & Operator](#d3_sipertemuan_02--variabel-tipe-data--operator)
    - [`D3_SI/Pertemuan_03` — Percabangan Lanjutan & Perulangan](#d3_sipertemuan_03--percabangan-lanjutan--perulangan)
    - [`D3_SI/Pertemuan_04` — Studi Kasus Diskon Kasir & Fondasi PBO](#d3_sipertemuan_04--studi-kasus-diskon-kasir--fondasi-pbo)
    - [`D3_SI/Pertemuan_05` — Pemrograman Berorientasi Objek (OOP)](#d3_sipertemuan_05--pemrograman-berorientasi-objek-oop)
    - [`D3_SI/Pertemuan_06` — Enkapsulasi, Access Modifier, Getter & Setter](#d3_sipertemuan_06--enkapsulasi-access-modifier-getter--setter)
    - [`D3_SI/Pertemuan_07` — Pewarisan (Inheritance) & Polimorfisme](#d3_sipertemuan_07--pewarisan-inheritance--polimorfisme)
    - [`D3_SI/Pertemuan_08` — Kelas Abstrak, Keyword `final`, & Polimorfisme](#d3_sipertemuan_08--kelas-abstrak-keyword-final--polimorfisme)
    - [`D3_SI/Pertemuan_09` — Interface dalam OOP](#d3_sipertemuan_09--interface-dalam-oop)
  - [📂 2. Kelas Teknik Komputer (`TK/`)](#-2-kelas-teknik-komputer-tk)
    - [`TK/Pertemuan_01` — Pengenalan Dasar Java](#tkpertemuan_01--pengenalan-dasar-java)
    - [`TK/Pertemuan_02` — Variabel, Tipe Data, & Operator](#tkpertemuan_02--variabel-tipe-data--operator)
    - [`TK/Pertemuan_03` — Scanner & Percabangan Dasar](#tkpertemuan_03--scanner--percabangan-dasar)
    - [`TK/Pertemuan_04` — Studi Kasus Diskon Kasir & Fondasi PBO](#tkpertemuan_04--studi-kasus-diskon-kasir--fondasi-pbo)
    - [`TK/Pertemuan_05` — Perulangan & Pengelolaan Data CRUD](#tkpertemuan_05--perulangan--pengelolaan-data-crud)
    - [`TK/Pertemuan_06` — Operasi File I/O & Array of Objects Karyawan](#tkpertemuan_06--operasi-file-io--array-of-objects-karyawan)
    - [`TK/Responsi_01` — Studi Kasus Kasir Toko (Array of Objects & Perulangan For)](#tkresponsi_01--studi-kasus-kasir-toko-array-of-objects--perulangan-for)
    - [`TK/Pertemuan_08` — Pewarisan (Inheritance) & Access Modifier `protected`](#tkpertemuan_08--pewarisan-inheritance--access-modifier-protected)
    - [`TK/Pertemuan_09` — Eksplorasi & Manipulasi String](#tkpertemuan_09--eksplorasi--manipulasi-string)
  - [🚀 Panduan Menjalankan Program](#-panduan-menjalankan-program)
  - [💡 Tips Praktikum & Prinsip Clean Code](#-tips-praktikum--prinsip-clean-code)

---

## 🗂️ Gambaran Struktur Direktori

```text
PBO/
├── D3_SI/
│   ├── Pertemuan_01/
│   ├── Pertemuan_02/
│   ├── Pertemuan_03/
│   ├── Pertemuan_04/
│   ├── Pertemuan_05/
│   ├── Pertemuan_06/
│   ├── Pertemuan_07/
│   │   └── Polimorfisme/
│   ├── Pertemuan_08/
│   │   ├── latihan/
│   │   └── tugas/
│   └── Pertemuan_09/
├── TK/
│   ├── Pertemuan_01/
│   ├── Pertemuan_02/
│   ├── Pertemuan_03/
│   ├── Pertemuan_04/
│   ├── Pertemuan_05/
│   ├── Pertemuan_06/
│   ├── Pertemuan_08/
│   │   ├── Studi_Kasus_Karyawan/
│   │   └── Studi_Kasus_Kendaraan/
│   ├── Pertemuan_09/
│   └── Responsi_01/
├── .gitignore
└── README.md
```

---

## 📂 1. Kelas D3 Sistem Informasi (`D3_SI/`)

### `D3_SI/Pertemuan_01` — Pengenalan Dasar Java
Fokus: Mengenal lingkungan kerja Java, sintaks dasar, dan alur eksekusi program.
* **`HalloWorld.java`**: Anatomi struktur dasar program Java, fungsi `public class`, `main` method, dan pencetakan pesan teks ke konsol (`System.out.println`).
* **`PerkenalanDiri.java`**: Menampilkan informasi terformat dengan format baris ganda dan karakter escape sequence.
* **`Main.java`**: Template dan kerangka standar penulisan kode Java.

---

### `D3_SI/Pertemuan_02` — Variabel, Tipe Data, & Operator
Fokus: Pengenalan variabel memori, operasi aritmatika, dan pemecahan masalah geometri dasar.
* **`Main.java`**: Mengenal tipe data primitif dan non-primitif (`String`, `int`, `double`) serta teknik penggabungan string (*String Concatenation*).
* **`Oprator.java`**: Implementasi operator aritmatika (`+`, `-`, `*`, `/`, `%`), konsep *Integer Division*, dan konversi tipe data (*Type Casting*).
* **`challenge_lingkaran.java`**: Studi kasus menghitung luas dan keliling lingkaran menggunakan konstanta `Math.PI`.
* **`challenge_segitiga.java`**: Tantangan menghitung luas dan keliling segitiga.
* **`Instruksi_Laporan_Praktikum_Pertemuan_02.pdf`**: Lembar instruksi pengerjaan laporan praktikum pertemuan 2.

---

### `D3_SI/Pertemuan_03` — Percabangan Lanjutan & Perulangan
Fokus: Struktur kendali percabangan bertingkat, menu seleksi `switch-case`, dan dasar loop.
* **`Challenges.java`**: Program menu interaktif bangun datar menggunakan struktur `switch - case`.
* **`Soal_Challenge_Pertemuan_03.pdf`**: Soal dan studi kasus tantangan pertemuan 3.
* **`Discount.java`**: Logika penentuan besaran potongan harga belanja berdasarkan status pelanggan dan total belanja.
* **`Kalkulator.java`**: Implementasi kalkulator interaktif dengan validasi masukan menu.
* **`Percabangan.java`**: Konversi nilai kuantitatif angka ke dalam skala huruf (A, B, C, D, E).
* **`Tess.java`**: Implementasi alternatif kalkulator ringkas.
* **`Tess2.java`**: Perbandingan praktis cara kerja loop `for`, `while`, dan `do-while`.

---

### `D3_SI/Pertemuan_04` — Studi Kasus Diskon Kasir & Fondasi PBO
Fokus: Evaluasi logika percabangan kasir dan pengantar konsep Objek dalam Java.
* **`Kuis.java`**: Solusi kuis penentuan diskon kasir dengan kondisi gabungan boolean (*compound conditions* `&&`).
* **`SistemDiskonKasir.java`**: Solusi alternatif diskon kasir menggunakan konsep percabangan bersarang (*nested if*).
* **`Tess.java`**: Implementasi logika kasir dengan pemisahan proses penentuan diskon dan pencetakan struk.
* **`Main.java`**: Fondasi Pemrograman Berorientasi Objek — pengenalan class, atribut/properti, konstruktor, dan method.
* **`Soal_Kuis_Pertemuan_04.pdf` & `Soal_Kuis_Pertemuan_04.docx`**: Soal dan lembar ujian kuis kelas D3 SI.

---

### `D3_SI/Pertemuan_05` — Pemrograman Berorientasi Objek (OOP)
Fokus: Pendalaman paradigma OOP (Class, Object, Constructor, Method Return & Void, Keyword `this`).
* **`Modul_Praktikum_Pertemuan_05.md`**: Buku panduan lengkap praktikum: analogi cetakan kue vs kue fisik, penjelasan detail *Variable Shadowing*, dan 3 aturan wajib konstruktor.
* **`Main.java`**: Penerapan OOP pada kelas `Mahasiswa` (atribut nama, NIM, nilai UTS/UAS, pemanggilan method return `hitungNilaiAkhir()` dan method void `info()`).
* **`ContohPBO.java`**: Contoh studi kasus interaktif:
  - `KarakterGame`: Interaksi antar-objek (objek menyerang objek lain, kalkulasi damage, dan method boolean `isAlive()`).
  - `EWallet`: Studi kasus dompet digital (fitur top-up saldo, validasi bayar belanja, dan pengecekan saldo mencukupi).
* **`ContohSimple.java`**: Contoh mudah dan aplikatif:
  - `Motor`: Manipulasi state objek lewat aksi `gas()` dan `rem()`.
  - `PersegiPanjang`: Perbandingan kontras penggunaan *method void* vs *method return*.

---

### `D3_SI/Pertemuan_06` — Enkapsulasi, Access Modifier, Getter & Setter
Fokus: Penerapan konsep Enkapsulasi (*Encapsulation*), pembatasan hak akses (*Access Modifier* `public` vs `private`), serta penggunaan method *Getter* dan *Setter*.
* **`Latihan.java`**: Perbandingan akses langsung atribut `public` vs akses terproteksi atribut `private` pada class `Data` menggunakan method `getAngkaprivate()` dan `setAngkaprivate()`.
* **`Main.java`**: Studi kasus enkapsulasi dua atribut bilangan pada class `Angka` beserta operasi penjumlahan menggunakan method Getter dan Setter.
* **`Contoh.java`**: Penerapan enkapsulasi pada bangun datar `persegi_panjang` (atribut `panjang` dan `lebar` bertipe `private double`) untuk menghitung luas persegi panjang.
* **`Luas_Lingkaran.java`**: Penerapan enkapsulasi pada bangun datar lingkaran (`phi` dan jari-jari `r` bertipe `private double`) untuk menghitung luas lingkaran.
* **`Soal_Challenge_Pertemuan_06.pdf`**: Lembar soal tantangan praktikum pertemuan 6.

---

### `D3_SI/Pertemuan_07` — Pewarisan (Inheritance) & Polimorfisme
Fokus: Konsep pewarisan sifat antar-class (*Superclass* ke *Subclass*) menggunakan kata kunci `extends` dan `super`, serta konsep Polimorfisme (*Method Overriding* & *Method Overloading*).
* **`Modul_Praktikum_Pertemuan_07.md`**: Modul panduan praktikum pewarisan (tabel analogi orang tua & anak, aturan dasar `extends`, penggunaan constructor `super(...)`, dan soal latihan mandiri).
* **`Main.java`**: Contoh dasar pewarisan pada class induk `Kendaraan` yang menurunkan atribut dan method ke class anak `Mobil` dan `Motor`.
* **`ContohSuper.java`**: Implementasi pewarisan yang dikombinasikan dengan Constructor menggunakan kata kunci `super(...)` pada studi kasus `Manusia` -> `Mahasiswa`.
* **`Latihan.java`**: Studi kasus dan kunci jawaban latihan mandiri perhitungan total gaji pegawai (`Pegawai` -> `Manager` & `Kasir`).
* **`Challenge.java` & `Soal_Challenge_Produk.pdf`**: Soal challenge dan kunci jawaban pewarisan dasar untuk menghitung total bayar produk diskon (`Produk` -> `ProdukDiskon`).
* **`LatihanGame.java` & `Soal_Challenge_Game.pdf`**: Studi kasus dan soal latihan pewarisan bertema karakter game (`KarakterGame` -> `Warrior` & `Mage`).
* **`LatihanKos.java` & `Soal_Challenge_Kos.pdf`**: Studi kasus dan soal latihan pewarisan perhitungan tagihan kamar kos mahasiswa (`KamarKos` -> `KamarAC` & `KamarSubsidi`).
* **Subfolder `Polimorfisme/`**:
  - **`Modul_Polimorfisme.md`**: Modul panduan konsep "Banyak Bentuk" beserta tabel perbandingan *Method Overriding* vs *Method Overloading*.
  - **`Main.java`**: Implementasi Polimorfisme Dinamis (*Method Overriding* dengan anotasi `@Override`) pada studi kasus suara hewan (`Hewan` -> `Kucing`, `Anjing`, `Sapi`).
  - **`ContohPembayaran.java`**: Implementasi *Method Overriding* pada sistem metode pembayaran kasir (`Pembayaran` -> `EWallet`, `TransferBank`, `Qris`).
  - **`ContohBangunDatar.java`**: Implementasi *Method Overriding* untuk rumus perhitungan luas yang berbeda pada method `hitungLuas()` (`BangunDatar` -> `Persegi`, `PersegiPanjang`, `Segitiga`).
  - **`ContohOverloading.java`**: Implementasi Polimorfisme Statis (*Method Overloading*) pada class `Kalkulator` dengan variasi jumlah dan tipe parameter pada method `tambah()`.

---

### `D3_SI/Pertemuan_08` — Kelas Abstrak, Keyword `final`, & Polimorfisme
Fokus: Penerapan *Abstract Class* dan *Abstract Method*, pembatasan pewarisan dan overriding menggunakan keyword `final`, serta pemanggilan method secara polimorfik melalui array bertipe kelas induk.
* **`Modul_Praktikum_Pertemuan_08.md`**: Modul panduan praktikum Pertemuan 8 (konsep kelas/method abstrak, `final`, polimorfisme, bedah kode Latihan 1, Latihan 2, & Tugas, panduan struktur package di VS Code, serta FAQ Asisten Dosen).
* **`Presentasi_Pertemuan_08_PBO.pptx`**: Slide presentasi materi Pertemuan 8 PBO.
* **Subfolder `latihan/` (`package latihan`)**:
  - **`Main.java`**: Studi kasus Latihan 1 perhitungan Berat Badan Ideal (BBI) menggunakan *abstract class* `Manusia`, *abstract method* `HtgBBI()`, subclass `Laki_Laki`, *final class* & *final method* pada `Perempuan`, input `BufferedReader`, serta array polimorfik `Manusia[]`.
  - **`Latihan2.java`**: Studi kasus Latihan 2 perhitungan luas dan keliling bangun datar menggunakan *abstract class* `BangunDatar`, *abstract method* `hitungLuas()` & `hitungKeliling()`, *final method* `tampilkanInfo()`, serta subclass `Persegi` dan `PersegiPanjang`.
* **Subfolder `tugas/` (`package tugas`)**:
  - **`Main.java`**: Studi kasus Tugas cetak ciri-ciri makhluk hidup menggunakan *abstract class* `MakhlukHidup`, *abstract method* `cetakCiri()`, serta implementasi polimorfik pada subclass `Manusia`, `Hewan`, dan `Tumbuhan`.

---

### `D3_SI/Pertemuan_09` — Interface dalam OOP
Fokus: Pengenalan konsep `interface` dan penerapannya melalui kata kunci `implements` untuk memisahkan kontrak perilaku dari implementasi class.
* **`Presentasi_Pertemuan_09_Interface_Teori.pptx` & `Presentasi_Pertemuan_09_Interface_Sederhana.pptx`**: Slide presentasi teori dan contoh sederhana materi Interface OOP.
* **`Operasi.java`**: Deklarasi `interface Operasi` yang mendefinisikan kontrak method operasi matematika.
* **`Kalkulator.java`**: Implementasi `class Kalkulator implements Operasi` beserta atribut privat, constructor, getter, dan method operasi aritmatika.
* **`Main.java`**: Program driver untuk menerima input bilangan via `BufferedReader` dan menjalankan seluruh operasi pada objek `Kalkulator`.

---

## 📂 2. Kelas Teknik Komputer (`TK/`)

### `TK/Pertemuan_01` — Pengenalan Dasar Java
Fokus: Mengenal lingkungan kerja Java, sintaks dasar, dan alur eksekusi program.
* **`HalloWorld.java`**: Anatomi struktur dasar program Java, fungsi `public class`, `main` method, dan pencetakan pesan teks ke konsol (`System.out.println`).
* **`PerkenalanDiri.java`**: Menampilkan informasi terformat dengan format baris ganda dan karakter escape sequence.
* **`Main.java`**: Template dan kerangka standar penulisan kode Java.

---

### `TK/Pertemuan_02` — Variabel, Tipe Data, & Operator
Fokus: Pengenalan variabel memori, operasi aritmatika, dan pemecahan masalah geometri dasar.
* **`Main.java`**: Mengenal tipe data primitif dan non-primitif (`String`, `int`, `double`) serta teknik penggabungan string (*String Concatenation*).
* **`Oprator.java`**: Implementasi operator aritmatika (`+`, `-`, `*`, `/`, `%`), konsep *Integer Division*, dan konversi tipe data (*Type Casting*).
* **`challenge_lingkaran.java`**: Studi kasus menghitung luas dan keliling lingkaran menggunakan konstanta `Math.PI`.
* **`challenge_segitiga.java`**: Tantangan menghitung luas dan keliling segitiga.
* **`Instruksi_Laporan_Praktikum_Pertemuan_02.pdf`**: Lembar instruksi pengerjaan laporan praktikum pertemuan 2.

---

### `TK/Pertemuan_03` — Scanner & Percabangan Dasar
Fokus: Menangkap masukan pengguna dari terminal serta pengambilan keputusan kondisional.
* **`Nilai.java`**: Input keyboard dengan `Scanner` dan evaluasi kriteria kelulusan (`if - else if - else`).
* **`Ipk.java`**: Evaluasi predikat yudisium kelulusan berdasarkan rentang skala IPK.
* **`Kalkulator.java`**: Aplikasi kalkulator sederhana dengan pemilihan operasi matematika dan validasi pembagian dengan angka nol (*division by zero*).
* **`Instruksi_Laporan_Praktikum_Pertemuan_03.pdf`**: Lembar panduan tugas praktikum pertemuan 3.

---

### `TK/Pertemuan_04` — Studi Kasus Diskon Kasir & Fondasi PBO
Fokus: Evaluasi logika percabangan kasir (operator logika `&&` vs nested if) dan pengantar konsep OOP untuk kelas Teknik Komputer.
* **`Soal_Kuis_Pertemuan_04.pdf` & `Soal_Kuis_Susulan_Pertemuan_04.pdf`**: Lembar instruksi soal kuis reguler dan kuis susulan praktikum PBO (studi kasus sistem kalkulasi diskon member kasir).
* **`Kuis.java`**: Solusi kuis penentuan diskon kasir dengan kondisi gabungan boolean (*compound conditions* `&&`).
* **`SistemDiskonKasir.java`**: Solusi alternatif diskon kasir menggunakan konsep percabangan bersarang (*nested if*).
* **`Tess.java`**: Pengujian alur percabangan diskon kasir dengan blok kalkulasi dan struk langsung per kondisi.
* **`Main.java`**: Fondasi Pemrograman Berorientasi Objek — pengenalan class `Mobil`, atribut, konstruktor, keyword `this`, dan method `tampilkanInfo()`.

---

### `TK/Pertemuan_05` — Perulangan & Pengelolaan Data CRUD
Fokus: Struktur kontrol perulangan tingkat lanjut, navigasi menu terus-menerus, dan manipulasi data array paralel.
* **`Perulangan_for.java`**: Pemahaman konsep *Counted Loop* (inisialisasi, kondisi, iterasi/step).
* **`Perulangan_While.java`**: Pemahaman konsep *Conditional Loop / Entry-Controlled Loop* serta pencegahan masalah *Infinite Loop*.
* **`Kalkulator.java`**: Kalkulator interaktif berbasis menu CLI yang terus berulang menggunakan loop `while` dengan variabel penanda (*flag boolean*) sampai pengguna memilih keluar.
* **`Main.java`**: **Sistem Informasi Karyawan (CRUD Berbasis Konsol)**:
  - Operasi Create, Read, Update, Delete data karyawan.
  - Implementasi konsep **Array Paralel** (nama, tanggal lahir, pendidikan, jenis kelamin).
  - Algoritma **Array Shifting** (pergeseran elemen untuk operasi penghapusan data).
  - Penanganan pembersihan buffer keyboard `scanner.nextLine()` setelah input numerik.
* **`Instruksi_Laporan_Praktikum_Pertemuan_05.pdf`**: Lembar instruksi pengerjaan tugas laporan praktikum pertemuan 5.

---

### `TK/Pertemuan_06` — Operasi File I/O & Array of Objects Karyawan
Fokus: Penanganan berkas (*File Input/Output Stream*), blok penanganan eksepsi (`try-catch`), serta penerapan *Array of Objects* dan enkapsulasi method pada studi kasus penggajian karyawan.
* **`BacaFile.java`**: Membaca isi file teks karakter demi karakter menggunakan `FileInputStream` serta penanganan eksepsi `FileNotFoundException` dan `IOException`.
* **`TulisFile.java`**: Menulis data string ke dalam file eksternal karakter demi karakter menggunakan `FileOutputStream`.
* **`data_mata_kuliah.txt`**: Berkas teks sampel berisi daftar mata kuliah dan bobot SKS yang digunakan sebagai sumber pembacaan pada `BacaFile.java`.
* **`Main.java` & `Latihan.java`**: Studi kasus OOP pengelolaan data `Karyawan` menggunakan *Array of Objects*, konstruktor berparameter, method `private hitungMasaKerja()`, serta kalkulasi `hitungGaji()` dan `hitungTunjangan()` berdasarkan status kerja, pendidikan, dan masa kerja.

---

### `TK/Responsi_01` — Studi Kasus Kasir Toko (Array of Objects & Perulangan For)
Fokus: Evaluasi penerapan materi Pertemuan 5 TK & Pertemuan 6 TK meliputi perulangan `for`, pembuatan class & constructor dengan `this`, method perhitungan, serta pengelolaan *Array of Objects*.
* **`Soal_Responsi_01.pdf`**: Lembar soal dan kriteria penilaian Responsi 1 Praktikum PBO (studi kasus Kasir Toko).
* **`Jawaban_Responsi_01.pdf`**: Kunci jawaban lengkap, rubrik bobot penilaian (total 100 poin), dan penjelasan alur logika program.
* **`Main.java`**: Implementasi solusi lengkap program Kasir Toko dengan class `Barang` (`hitungTotal()`, `hitungDiskon()`, `hitungBayar()`), deklarasi `Barang[]`, serta input/output menggunakan `Scanner` dan perulangan `for`.

---

### `TK/Pertemuan_08` — Pewarisan (Inheritance) & Access Modifier `protected`
Fokus: Implementasi pewarisan antar-class menggunakan `extends` dan constructor `super(...)` serta pemanfaatan access modifier `protected` agar method perhitungan di superclass dapat diakses oleh subclass.
* **`Instruksi_Laporan_Praktikum_Pertemuan_08.pdf`**: Lembar instruksi laporan praktikum pertemuan 8 (studi kasus Sistem Penyewaan Kendaraan).
* **Subfolder `Studi_Kasus_Karyawan/`**:
  - **`Karyawan.java`, `KaryawanTetap.java`, & `Main.java`**: Studi kasus penggajian karyawan (`Karyawan` -> `KaryawanTetap`) dengan method `protected hitungMasaKerja()`, `GajiPokok()`, serta kalkulasi `hitungTunjangan()` dan atribut `NIP`.
* **Subfolder `Studi_Kasus_Kendaraan/`**:
  - **`Kendaraan.java`, `Mobil.java`, & `Main.java`**: Studi kasus penyewaan kendaraan (`Kendaraan` -> `Mobil`) dengan method `protected hitungUsia()`, `hargaSewa()`, atribut `noPlat`, serta perhitungan `hitungDiskon()` berdasarkan usia kendaraan.

---

### `TK/Pertemuan_09` — Eksplorasi & Manipulasi String
Fokus: Pengenalan objek `String` di Java, pengaksesan karakter berbasis indeks, perbandingan teks, penggabungan/perubahan kapitalisasi huruf, serta manipulasi karakter berantai.
* **`Instruksi_Laporan_Praktikum_Pertemuan_09.pdf`**: Lembar instruksi laporan praktikum pertemuan 9 (Eksplorasi & Manipulasi String).
* **`Membaca.java`**: Mengakses karakter pada indeks tertentu dari sebuah `String` menggunakan method `charAt(index)`.
* **`Banding.java`**: Membandingkan dua `String` tanpa memperhatikan perbedaan huruf besar/kecil menggunakan `equalsIgnoreCase()`.
* **`Gabungan.java`**: Menggabungkan string dengan `concat()` serta mengubah huruf menjadi kapital/kecil menggunakan `toUpperCase()` dan `toLowerCase()`.
* **`Latihan.java` & `ManipulasiString.java`**: Memanipulasi karakter teks secara berantai (*method chaining*) menggunakan `.replace()`.

---

## 🚀 Panduan Menjalankan Program

Pastikan Java Development Kit (JDK 8 atau versi lebih baru) sudah terinstal dan terdaftar di PATH komputer Anda.

### 1. Program Tanpa Deklarasi `package`
1. **Buka Terminal / Command Prompt** dan navigasikan ke folder materi yang ingin dijalankan, contoh:
   ```bash
   cd D3_SI/Pertemuan_05
   ```
2. **Kompilasi kode program**:
   ```bash
   javac Main.java
   ```
3. **Jalankan program hasil kompilasi**:
   ```bash
   java Main
   ```
*(Catatan: Jika folder mengandung beberapa file `.java` yang saling terhubung, seperti di `D3_SI/Pertemuan_09` atau `TK/Pertemuan_08/Studi_Kasus_Kendaraan`, kompilasi seluruhnya sekaligus dengan perintah `javac *.java` lalu jalankan `java Main`).*

### 2. Program dengan Deklarasi `package` (`D3_SI/Pertemuan_08`)
1. Navigasikan ke folder induk `D3_SI/Pertemuan_08`:
   ```bash
   cd D3_SI/Pertemuan_08
   ```
2. Kompilasi dan jalankan dengan menyertakan nama package:
   ```bash
   javac latihan/Main.java
   java latihan.Main
   ```
   ```bash
   javac tugas/Main.java
   java tugas.Main
   ```

---

## 💡 Tips Praktikum & Prinsip Clean Code

1. **DRY (Don't Repeat Yourself)**: Hindari menuliskan baris kode atau rumus perhitungan yang identik berulang-ulang di setiap cabang `if-else`. Cukup tentukan nilainya dalam percabangan, lalu lakukan kalkulasi dan pencetakan satu kali di bagian akhir.
2. **Kerapian Indentasi**: Gunakan spasi atau tab secara konsisten agar blok kode mudah ditelusuri.
3. **Pemberian Nama Variabel (Naming Convention)**:
   - Gunakan format `camelCase` untuk nama variabel dan method (contoh: `totalBelanja`, `hitungNilaiAkhir`).
   - Gunakan format `PascalCase` untuk nama class (contoh: `KarakterGame`, `SistemDiskonKasir`).
4. **Membersihkan Buffer Scanner**: Ketika membaca tipe angka (`nextInt()`, `nextDouble()`) sebelum membaca teks (`nextLine()`), selalu panggil `input.nextLine();` ekstra untuk membersihkan sisa enter (*newline character*) di buffer.

---

<div align="center">
  <sub>Dikelola oleh Tim Asisten Dosen (ASDOS) Praktikum Pemrograman Berorientasi Objek.</sub>
</div>
