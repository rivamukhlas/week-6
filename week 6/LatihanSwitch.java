import java.util.Scanner;

public class LatihanSwitch {
    public static void main(String[] args) {
        
        Scanner ns = new Scanner(System.in);

        System.out.println("Apakah anda manusia");
        String confirm = ns.nextLine();

        if (confirm.toLowerCase().equals("ya")) {
            System.out.println("menu");
            System.out.println("1. Persegi");
            System.out.println("2. Persegi Panjang");
            System.out.println("3. Exit");
            System.out.println("Masukkan Pilihan Anda");
            int pilihan = ns.nextInt();

            switch (pilihan) {
                case 1:
                System.out.println("Menghitung Luas Persegi");
                int sisi, luaspersegi;
                System.out.println("Masukkan sisi");
                sisi = ns.nextInt();

                luaspersegi = sisi * sisi;

                if (luaspersegi > 1000 && luaspersegi < 2000) {
                    System.out.println("Luas Persegi=" + luaspersegi + " Besar");
                } else if (luaspersegi >= 500 && luaspersegi <= 1000){

                    System.out.println("Luas Persegi= " + luaspersegi + "sedang");
                } else if (luaspersegi < 500 && luaspersegi > 0 ) {
                    System.out.println("Luas Persegi= " + luaspersegi + "kecil");   
                } else if (luaspersegi < 0 ) { 
                    System.out.println("ukuran tidak valid");
                } else {
                    System.out.println("Luas Persegi sangat besar");
                }

                    break;
                case 2:
                System.out.println("Menghitung Persegi Panjang");
                int Panjang, lebar, luaspersegiP;
                System.out.println("Masukkan Panjang");
                Panjang = ns.nextInt();

                System.out.println("Masukkan Lebar");
                lebar = ns.nextInt();

                 luaspersegiP = Panjang * lebar;

                System.out.println("Luas Persegi= " + luaspersegiP);
                 break;
            case 3:
                break;
            default:
                System.out.println("Inputan Salah");
                break;
        }
    } else {
        System.out.println("Tidak Ada Akses");
    }
}
}