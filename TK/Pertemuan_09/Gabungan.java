public class Gabungan {
    public static void main(String[] args) {
        String Kalimat1 = "Modul Praktikum";
        String Kalimat2 = "Pemrograman Berorientasi Objek";

        String gabung = Kalimat1.concat(Kalimat2);
        System.out.println(gabung);

        String kapital = Kalimat1.toUpperCase();
        String kecil = Kalimat2.toLowerCase();

        System.out.println(kapital);
        System.out.println(kecil);

        String G = kapital.concat(" "+kecil);
        System.out.println(G);
    }
}
