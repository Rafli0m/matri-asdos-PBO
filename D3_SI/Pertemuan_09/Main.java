import java.io.*;
class Main
{
    public static void main (String [] args) throws Exception
    {
        BufferedReader br = new BufferedReader (new InputStreamReader (System.in));

        //instance of class
        Kalkulator k = new Kalkulator();

        //input
        System.out.print("Masukan bilangan pertama : ");
        double a= Double.parseDouble(br.readLine());
        System.out.print("Masukan bilangan Kedua : ");
        double b= Double.parseDouble(br.readLine());

        k= new Kalkulator (a,b);

        System.out.println();

        //output
        System.out.print ("Hasil Penjumlahan = ");
        k.Penjumlahan();

        System.out.print ("Hasil Pengurangan = ");
        k.Pengurangan();

        System.out.println("Hasil Perkalian = "+k.Perkalian());

        System.out.println("Hasil Pembagian = "+k.Pembagian());
    }
}
