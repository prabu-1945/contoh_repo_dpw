import java.util.Scanner;

public class latihan1 {
    public static void main(String[] args) {
        //KUBUS
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("===PERSEGI===");
        System.out.print("\nMasukkan sisi : ");
        double sisi = scanner.nextDouble();

        double volumekubus = sisi*sisi*sisi;

        System.out.print("\nvolume kubus : " + volumekubus);
        //BALOK
        System.out.print("\n===PERSEGI PANJANG===");
        System.out.print("\nMasukkan panjang : ");
        double panjang = scanner.nextDouble();

        System.out.print("Masukkan lebar : ");
        double lebar = scanner.nextDouble();

        System.out.print("Masukkan tinggi : ");
        double tinggi = scanner.nextDouble();

        double volumebalok = panjang*lebar*tinggi;
    
        System.out.print("\nvolume balok : " + volumebalok);
        //TABUNG
        System.out.print("\n===TABUNG===");
        System.out.print("\nMasukkan jari : ");
        double jari = scanner.nextDouble();

        System.out.print("Masukkan tinggi tabung : ");
        double tinggitabung = scanner.nextDouble();
        double phi = 22.0 / 7.0;

        double volumetabung= phi*jari*tinggitabung;

        System.out.print("\nvolume balok: " + volumetabung);
        
    }
}
