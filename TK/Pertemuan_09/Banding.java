public class Banding {
    public static void main(String[] args) {
        String Kata1 = "Yogyakarta";
        String Kata2 = "yogyakarta";

        if(Kata1.equalsIgnoreCase(Kata2)){
            System.out.println(Kata1 +" SAMA DENGAN "+ Kata2);
        }else{
            System.out.println(Kata1+" Tidak Sama Dengan "+ Kata2);
        }
    }
}
