# Materi & Praktikum Pemrograman Berorientasi Objek (PBO)

Repositori ini berisi kumpulan materi, modul panduan, latihan, tugas, serta studi kasus praktikum **Pemrograman Berorientasi Objek (PBO)** dalam bahasa pemrograman Java. Seluruh kode program dirancang secara terstruktur dan dilengkapi dengan komentar penjelasan langkah demi langkah (*clean code & educational comments*) untuk membantu mahasiswa dan praktikan memahami konsep pemrograman mulai dari tingkat dasar hingga penerapan konsep OOP riil.

---

## 📑 Daftar Isi

- [Materi & Praktikum Pemrograman Berorientasi Objek (PBO)](#materi--praktikum-pemrograman-berorientasi-objek-pbo)
  - [📑 Daftar Isi](#-daftar-isi)
  - [📂 Struktur Direktori Materi](#-struktur-direktori-materi)
    - [1. `PERTEMUAN 1` — Pengenalan Dasar Java](#1-pertemuan-1--pengenalan-dasar-java)
    - [2. `pertemuan 2` — Variabel, Tipe Data, & Operator](#2-pertemuan-2--variabel-tipe-data--operator)
    - [3. `pertemuan 3` — Scanner & Percabangan Dasar (TK)](#3-pertemuan-3--scanner--percabangan-dasar-tk)
    - [4. `Pertemuan 3 d3` — Percabangan Lanjutan & Perulangan (D3)](#4-pertemuan-3-d3--percabangan-lanjutan--perulangan-d3)
    - [5. `pert 4 d3` — Studi Kasus Diskon Kasir & Fondasi PBO (D3)](#5-pert-4-d3--studi-kasus-diskon-kasir--fondasi-pbo-d3)
    - [6. `pertemuan 4 tk` — Studi Kasus Diskon Kasir & Fondasi PBO (TK)](#6-pertemuan-4-tk--studi-kasus-diskon-kasir--fondasi-pbo-tk)
    - [7. `pertemuan 5 d3` — Pemrograman Berorientasi Objek / OOP (D3)](#7-pertemuan-5-d3--pemrograman-berorientasi-objek--oop-d3)
    - [8. `Pertemuan 5 tk` — Perulangan & Pengelolaan Data CRUD (TK)](#8-pertemuan-5-tk--perulangan--pengelolaan-data-crud-tk)
    - [9. `pertmuan 6 d3 si` — Enkapsulasi, Access Modifier, Getter & Setter (D3 SI)](#9-pertmuan-6-d3-si--enkapsulasi-access-modifier-getter--setter-d3-si)
    - [10. `Pertemuan 6tk` — Operasi File I/O & Array of Objects Karyawan (TK)](#10-pertemuan-6tk--operasi-file-io--array-of-objects-karyawan-tk)
    - [11. `pertemuan 7 d3` — Pewarisan (Inheritance) & Polimorfisme (D3)](#11-pertemuan-7-d3--pewarisan-inheritance--polimorfisme-d3)
    - [12. `pertemuan 8 d3` — Kelas Abstrak, Keyword `final`, & Polimorfisme (D3)](#12-pertemuan-8-d3--kelas-abstrak-keyword-final--polimorfisme-d3)
    - [13. `pertemuan 8 tk` — Pewarisan (Inheritance) & Access Modifier `protected` (TK)](#13-pertemuan-8-tk--pewarisan-inheritance--access-modifier-protected-tk)
    - [14. `responsi 1` — Studi Kasus Kasir Toko (Array of Objects & Perulangan For)](#14-responsi-1--studi-kasus-kasir-toko-array-of-objects--perulangan-for)
  - [🚀 Panduan Menjalankan Program](#-panduan-menjalankan-program)
  - [💡 Tips Praktikum & Prinsip Clean Code](#-tips-praktikum--prinsip-clean-code)

---

## 📂 Struktur Direktori Materi

### 1. `PERTEMUAN 1` — Pengenalan Dasar Java
Fokus: Mengenal lingkungan kerja Java, sintaks dasar, dan alur eksekusi program.
* **`HalloWorld.java`**: Anatomi struktur dasar program Java, fungsi `public class`, `main` method, dan pencetakan pesan teks ke konsol (`System.out.println`).
* **`PerkenalanDiri.java`**: Menampilkan informasi terformat dengan format baris ganda dan karakter escape sequence.
* **`Main.java`**: Template dan kerangka standar penulisan kode Java.

---

### 2. `pertemuan 2` — Variabel, Tipe Data, & Operator
Fokus: Pengenalan variabel memori, operasi aritmatika, dan pemecahan masalah geometri dasar.
* **`Main.java`**: Mengenal tipe data primitif dan non-primitif (`String`, `int`, `double`) serta teknik penggabungan string (*String Concatenation*).
* **`Oprator.java`**: Implementasi operator aritmatika (`+`, `-`, `*`, `/`, `%`), konsep *Integer Division*, dan konversi tipe data (*Type Casting*).
* **`challenge_lingkaran.java`**: Studi kasus menghitung luas dan keliling lingkaran menggunakan konstanta `Math.PI`.
* **`challenge_segitiga.java`**: Tantangan menghitung luas dan keliling segitiga.
* **`Instruksi Tugas Laporan Praktikum.pdf`**: Lembar instruksi pengerjaan laporan praktikum 2.

---

### 3. `pertemuan 3` — Scanner & Percabangan Dasar (TK)
Fokus: Menangkap masukan pengguna dari terminal serta pengambilan keputusan kondisional.
* **`Nilai.java`**: Input keyboard dengan `Scanner` dan evaluasi kriteria kelulusan (`if - else if - else`).
* **`Ipk.java`**: Evaluasi predikat yudisium kelulusan berdasarkan rentang skala IPK.
* **`Kalkulator.java`**: Aplikasi kalkulator sederhana dengan pemilihan operasi matematika dan validasi pembagian dengan angka nol (*division by zero*).
* **`INSTRUKSI TUGAS LAPORAN PRAKTIKUM.pdf`**: Lembar panduan tugas praktikum 3.

---

### 4. `Pertemuan 3 d3` — Percabangan Lanjutan & Perulangan (D3)
Fokus: Struktur kendali percabangan bertingkat, menu seleksi `switch-case`, dan dasar loop.
* **`Challenges.java`**: Program menu interaktif bangun datar menggunakan struktur `switch - case`.
* **`Challenges.pdf`**: Soal dan studi kasus tantangan pertemuan 3.
* **`Discount.java`**: Logika penentuan besaran potongan harga belanja berdasarkan status pelanggan dan total belanja.
* **`Kalkulator.java`**: Implementasi kalkulator interaktif dengan validasi masukan menu.
* **`percabangan.java`**: Konversi nilai kuantitatif angka ke dalam skala huruf (A, B, C, D, E).
* **`Tess.java`**: Implementasi alternatif kalkulator ringkas.
* **`Tess2.java`**: Perbandingan praktis cara kerja loop `for`, `while`, dan `do-while`.

---

### 5. `pert 4 d3` — Studi Kasus Diskon Kasir & Fondasi PBO (D3)
Fokus: Evaluasi logika percabangan kasir dan pengantar konsep Objek dalam Java.
* **`Kuis.java`**: Solusi kuis penentuan diskon kasir dengan kondisi gabungan boolean (*compound conditions* `&&`).
* **`SistemDiskonKasir.java`**: Solusi alternatif diskon kasir menggunakan konsep percabangan bersarang (*nested if*).
* **`Tess.java`**: Implementasi logika kasir dengan pemisahan proses penentuan diskon dan pencetakan struk.
* **`Main.java`**: Fondasi Pemrograman Berorientasi Objek — pengenalan class, atribut/properti, konstruktor, dan method.
* **`kuis pbo kamis.pdf` & `kuis pbo kamis.docx`**: Soal dan lembar ujian kuis kelas D3.

---

### 6. `pertemuan 4 tk` — Studi Kasus Diskon Kasir & Fondasi PBO (TK)
Fokus: Evaluasi logika percabangan kasir (operator logika `&&` vs nested if) dan pengantar konsep OOP untuk kelas Teknik Komputer.
* **`kuis pbo Jumat.pdf` & `kuis susulan TK.pdf`**: Lembar instruksi soal kuis reguler dan kuis susulan praktikum PBO (studi kasus sistem kalkulasi diskon member kasir).
* **`Kuis.java`**: Solusi kuis penentuan diskon kasir dengan kondisi gabungan boolean (*compound conditions* `&&`).
* **`SistemDiskonKasir.java`**: Solusi alternatif diskon kasir menggunakan konsep percabangan bersarang (*nested if*).
* **`Tess.java`**: Pengujian alur percabangan diskon kasir dengan blok kalkulasi dan struk langsung per kondisi.
* **`Main.java`**: Fondasi Pemrograman Berorientasi Objek — pengenalan class `Mobil`, atribut, konstruktor, keyword `this`, dan method `tampilkanInfo()`.

---

### 7. `pertemuan 5 d3` — Pemrograman Berorientasi Objek / OOP (D3)
Fokus: Pendalaman mendalam paradigma OOP (Class, Object, Constructor, Method Return & Void, Keyword `this`).
* **`Modul_Praktikum_Pertemuan5.md`**: Buku panduan lengkap praktikum: analogi cetakan kue vs kue fisik, penjelasan detail *Variable Shadowing*, dan 3 aturan wajib konstruktor.
* **`Main.java`**: Penerapan OOP pada kelas `Mahasiswa` (atribut nama, NIM, nilai UTS/UAS, pemanggilan method return `hitungNilaiAkhir()` dan method void `info()`).
* **`ContohPBO.java`**: Contoh studi kasus interaktif:
  - `KarakterGame`: Interaksi antar-objek (objek menyerang objek lain, damage kalkulasi, dan method boolean `isAlive()`).
  - `EWallet`: Studi kasus dompet digital (fitur top-up saldo, validasi bayar belanja, dan pengecekan saldo mencukupi).
* **`ContohSimple.java`**: Contoh mudah dan aplikatif:
  - `Motor`: Manipulasi state objek lewat aksi `gas()` dan `rem()`.
  - `PersegiPanjang`: Perbandingan kontras penggunaan *method void* vs *method return*.

---

### 8. `Pertemuan 5 tk` — Perulangan & Pengelolaan Data CRUD (TK)
Fokus: Struktur kontrol perulangan tingkat lanjut, navigasi menu terus-menerus, dan manipulasi data array paralel.
* **`Perulangan_for.java`**: Pemahaman konsep *Counted Loop* (inisialisasi, kondisi, iterasi/step).
* **`Perulangan_While.java`**: Pemahaman konsep *Conditional Loop / Entry-Controlled Loop* serta pencegahan masalah *Infinite Loop*.
* **`Kalkulator.java`**: Kalkulator interaktif berbasis menu CLI yang terus berulang menggunakan loop `while` dengan variabel penanda (*flag boolean*) sampai pengguna memilih keluar.
* **`Main.java`**: **Sistem Informasi Karyawan (CRUD Berbasis Konsol)**:
  - Operasi Create, Read, Update, Delete data karyawan.
  - Implementasi konsep **Array Paralel** (nama, tanggal lahir, pendidikan, jenis kelamin).
  - Algoritma **Array Shifting** (pergeseran elemen untuk operasi penghapusan data).
  - Penanganan pembersihan buffer keyboard `scanner.nextLine()` setelah input numerik.
* **`TUGAS LAPORAN PRAKTIKUM PERT 5.pdf`**: Lembar instruksi pengerjaan tugas laporan praktikum pertemuan 5.

---

### 9. `pertmuan 6 d3 si` — Enkapsulasi, Access Modifier, Getter & Setter (D3 SI)
Fokus: Penerapan konsep Enkapsulasi (*Encapsulation*), pembatasan hak akses (*Access Modifier* `public` vs `private`), serta penggunaan method *Getter* dan *Setter*.
* **`Latihan.java`**: Perbandingan akses langsung atribut `public` vs akses terproteksi atribut `private` pada class `Data` menggunakan method `getAngkaprivate()` dan `setAngkaprivate()`.
* **`Main.java`**: Studi kasus enkapsulasi dua atribut bilangan pada class `Angka` beserta operasi penjumlahan menggunakan method Getter dan Setter.
* **`Contoh.java`**: Penerapan enkapsulasi pada bangun datar `persegi_panjang` (atribut `panjang` dan `lebar` bertipe `private double`) untuk menghitung luas persegi panjang.
* **`Luas_Lingkaran.java`**: Penerapan enkapsulasi pada bangun datar lingkaran (`phi` dan jari-jari `r` bertipe `private double`) untuk menghitung luas lingkaran.
* **`Challenge.pdf`**: Lembar soal tantangan praktikum pertemuan 6.

---

### 10. `Pertemuan 6tk` — Operasi File I/O & Array of Objects Karyawan (TK)
Fokus: Penanganan berkas (*File Input/Output Stream*), blok penanganan eksepsi (`try-catch`), serta penerapan *Array of Objects* dan enkapsulasi method pada studi kasus penggajian karyawan.
* **`BacaFile.java`**: Membaca isi file teks karakter demi karakter menggunakan `FileInputStream` serta penanganan eksepsi `FileNotFoundException` dan `IOException`.
* **`TulisFile.java`**: Menulis data string ke dalam file eksternal karakter demi karakter menggunakan `FileOutputStream`.
* **`data_mata_kuliah.txt`**: Berkas teks sampel berisi daftar mata kuliah dan bobot SKS yang digunakan sebagai sumber pembacaan pada `BacaFile.java`.
* **`Main.java` & `Latihan.java`**: Studi kasus OOP pengelolaan data `Karyawan` menggunakan *Array of Objects*, konstruktor berparameter, method `private hitungMasaKerja()`, serta kalkulasi `hitungGaji()` dan `hitungTunjangan()` berdasarkan status kerja, pendidikan, dan masa kerja.

---

### 11. `pertemuan 7 d3` — Pewarisan (Inheritance) & Polimorfisme (D3)
Fokus: Konsep pewarisan sifat antar-class (*Superclass* ke *Subclass*) menggunakan kata kunci `extends` dan `super`, serta konsep Polimorfisme (*Method Overriding* & *Method Overloading*).
* **`Modul_Praktikum_Pertemuan7.md`**: Modul panduan praktikum pewarisan (tabel analogi orang tua & anak, aturan dasar `extends`, penggunaan constructor `super(...)`, dan soal latihan mandiri).
* **`Main.java`**: Contoh dasar pewarisan pada class induk `Kendaraan` yang menurunkan atribut dan method ke class anak `Mobil` dan `Motor`.
* **`ContohSuper.java`**: Implementasi pewarisan yang dikombinasikan dengan Constructor menggunakan kata kunci `super(...)` pada studi kasus `Manusia` $\rightarrow$ `Mahasiswa`.
* **`Latihan.java`**: Studi kasus dan kunci jawaban latihan mandiri perhitungan total gaji pegawai (`Pegawai` $\rightarrow$ `Manager` & `Kasir`).
* **`Challenge.java` & `Challenge.pdf`**: Soal challenge dan kunci jawaban pewarisan dasar untuk menghitung total bayar produk diskon (`Produk` $\rightarrow$ `ProdukDiskon`).
* **`LatihanGame.java` & `Challenge_Game.pdf`**: Studi kasus dan soal latihan pewarisan bertema karakter game (`KarakterGame` $\rightarrow$ `Warrior` & `Mage` dengan atribut `hp`, `attackPoint`, `defense`, dan `mana`).
* **`LatihanKos.java` & `Challenge_Kos.pdf`**: Studi kasus dan soal latihan pewarisan perhitungan tagihan kamar kos mahasiswa (`KamarKos` $\rightarrow$ `KamarAC` & `KamarSubsidi`).
* **Subfolder `polimorfisme/`**:
  - **`Modul_Polimorfisme.md`**: Modul panduan konsep "Banyak Bentuk" beserta tabel perbandingan *Method Overriding* vs *Method Overloading*.
  - **`Main.java`**: Implementasi Polimorfisme Dinamis (*Method Overriding* dengan anotasi `@Override`) pada studi kasus suara hewan (`Hewan` $\rightarrow$ `Kucing`, `Anjing`, `Sapi`).
  - **`ContohPembayaran.java`**: Implementasi *Method Overriding* pada sistem metode pembayaran kasir (`Pembayaran` $\rightarrow$ `EWallet`, `TransferBank`, `Qris`).
  - **`ContohBangunDatar.java`**: Implementasi *Method Overriding* untuk rumus perhitungan luas yang berbeda pada method `hitungLuas()` (`BangunDatar` $\rightarrow$ `Persegi`, `PersegiPanjang`, `Segitiga`).
  - **`ContohOverloading.java`**: Implementasi Polimorfisme Statis (*Method Overloading*) pada class `Kalkulator` dengan variasi jumlah dan tipe parameter pada method `tambah()`.

---

### 12. `pertemuan 8 d3` — Kelas Abstrak, Keyword `final`, & Polimorfisme (D3)
Fokus: Penerapan *Abstract Class* dan *Abstract Method*, pembatasan pewarisan dan overriding menggunakan keyword `final`, serta pemanggilan method secara polimorfik melalui array bertipe kelas induk.
* **`MODUL_PERTEMUAN_8.md`**: Modul panduan praktikum Pertemuan 8 (konsep kelas/method abstrak, `final`, polimorfisme, bedah kode Latihan 1, Latihan 2, & Tugas, panduan struktur package di VS Code, serta FAQ Asisten Dosen).
* **`Presentasi_Modul_8_PBO.pptx`**: Slide presentasi materi Pertemuan 8 PBO.
* **Subfolder `latihan/latihan/` (package `latihan`)**:
  - **`Main.java`**: Studi kasus Latihan 1 perhitungan Berat Badan Ideal (BBI) menggunakan *abstract class* `Manusia`, *abstract method* `HtgBBI()`, subclass `Laki_Laki`, *final class* & *final method* pada `Perempuan`, input `BufferedReader`, serta array polimorfik `Manusia[]`.
  - **`Latihan2.java`**: Studi kasus Latihan 2 perhitungan luas dan keliling bangun datar menggunakan *abstract class* `BangunDatar`, *abstract method* `hitungLuas()` & `hitungKeliling()`, *final method* `tampilkanInfo()`, serta subclass `Persegi` dan `PersegiPanjang`.
* **Subfolder `tugas/tugas/` (package `tugas`)**:
  - **`Main.java`**: Studi kasus Tugas cetak ciri-ciri makhluk hidup menggunakan *abstract class* `MakhlukHidup`, *abstract method* `cetakCiri()`, serta implementasi polimorfik pada subclass `Manusia`, `Hewan`, dan `Tumbuhan`.

---

### 13. `pertemuan 8 tk` — Pewarisan (Inheritance) & Access Modifier `protected` (TK)
Fokus: Implementasi pewarisan antar-class menggunakan `extends` dan constructor `super(...)` serta pemanfaatan access modifier `protected` agar method perhitungan di superclass dapat diakses oleh subclass.
* **`Karyawan.java`, `KaryawanTetap.java`, & `Main.java`**: Studi kasus penggajian karyawan (`Karyawan` $\rightarrow$ `KaryawanTetap`) dengan method `protected hitungMasaKerja()`, `GajiPokok()`, serta kalkulasi `hitungTunjangan()` dan atribut `NIP`.
* **Subfolder `Pertemuan 8/`**:
  - **`Kendaraan.java`, `Mobil.java`, & `Main.java`**: Studi kasus penyewaan kendaraan (`Kendaraan` $\rightarrow$ `Mobil`) dengan method `protected hitungUsia()`, `hargaSewa()`, atribut `noPlat`, serta perhitungan `hitungDiskon()` berdasarkan usia kendaraan.

---

### 14. `responsi 1` — Studi Kasus Kasir Toko (Array of Objects & Perulangan For)
Fokus: Evaluasi penerapan materi Pertemuan 5 TK & Pertemuan 6 TK meliputi perulangan `for`, pembuatan class & constructor dengan `this`, method perhitungan, serta pengelolaan *Array of Objects*.
* **`Soal_Responsi_1.pdf`**: Lembar soal dan kriteria penilaian Responsi 1 Praktikum PBO (studi kasus Kasir Toko).
* **`Jawaban_Responsi_1.pdf`**: Kunci jawaban lengkap, rubrik bobot penilaian (total 100 poin), dan penjelasan alur logika program.
* **`Main.java`**: Implementasi solusi lengkap program Kasir Toko dengan class `Barang` (`hitungTotal()`, `hitungDiskon()`, `hitungBayar()`), deklarasi `Barang[]`, serta input/output menggunakan `Scanner` dan perulangan `for`.

---

## 🚀 Panduan Menjalankan Program

Pastikan Java Development Kit (JDK 8 atau versi lebih baru) sudah terinstal dan terdaftar di PATH komputer Anda.

1. **Buka Terminal / Command Prompt** dan navigasikan ke folder materi yang ingin dijalankan, contoh:
   ```bash
   cd "pertemuan 5 d3"
   ```

2. **Kompilasi kode program**:
   ```bash
   javac Main.java
   ```

3. **Jalankan program hasil kompilasi**:
   ```bash
   java Main
   ```

*(Catatan: Jika folder mengandung beberapa file `.java` yang saling terhubung, Anda dapat mengompilasi seluruhnya secara sekaligus menggunakan perintah `javac *.java`).*

---

## 💡 Tips Praktikum & Prinsip Clean Code

1. **DRY (Don't Repeat Yourself)**: Hindari menuliskan baris kode atau rumus perhitungan yang identik berulang-ulang di setiap cabang `if-else`. Cukup tentukan nilainya dalam percabangan, lalu lakukan kalkulasi dan pencetakan satu kali di bagian akhir.
2. **Kerapian Indentasi**: Gunakan spasi atau tab secara konsisten agar blok kode mudah ditelusuri.
3. **Pemberian Nama Variabel (Naming Convention)**:
   - Gunakan format `camelCase` untuk nama variabel dan method (contoh: `totalBelanja`, `hitungNilaiAkhir`).
   - Gunakan format `PascalCase` untuk nama class (contoh: `KarakterGame`, `Perulangan_While`).
4. **Membersihkan Buffer Scanner**: Ketika membaca tipe angka (`nextInt()`, `nextDouble()`) sebelum membaca teks (`nextLine()`), selalu panggil `input.nextLine();` ekstra untuk membersihkan sisa enter (*newline character*) di buffer.

---

<div align="center">
  <sub>Dikelola oleh Tim Asisten Dosen (ASDOS) Praktikum Pemrograman Berorientasi Objek.</sub>
</div>
