public class ManipulasiString {
    public static void main(String[] args) {
        String teks = "Analisis Algoritma";
        System.out.println("Input: "+ teks);

        String hasil = teks
                .replace('A', '4')
                .replace('a', '@')
                .replace('i', '1')
                .replace('I', '1')
                .replace('j', '7')
                .replace('J', '7')
                .replace('g', '6')
                .replace('B', '8')
                .replace('s', '5')
                .replace('S', '5');

        System.out.println("Output: " + hasil);
    }
}
