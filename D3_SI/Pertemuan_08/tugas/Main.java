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
