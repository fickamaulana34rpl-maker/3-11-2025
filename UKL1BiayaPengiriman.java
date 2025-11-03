import java.util.Scanner;

public class UKL1BiayaPengiriman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double berat, jarak, panjang, lebar, tinggi, volume, biaya, totalBiaya;
        System.out.println("Masukan berat paket (kg): ");
        berat = input.nextDouble();
        System.out.println("Masukan jarak tempuh (km): ");
        jarak = input.nextDouble();
        System.out.println("Masukan panjang paket (cm): ");
        panjang = input.nextDouble();
        System.out.println("Masukan lebar paket (cm): ");
        lebar = input.nextDouble();
        System.out.println("Masukan tinggi paket (cm): ");
        tinggi = input.nextDouble();
        
        volume = panjang * lebar * tinggi;

        if (jarak <= 10) {
            biaya = 4250 * berat;
        } else {
            biaya = 6000 * berat;

        }
        
        if (volume > 100) {
            totalBiaya = biaya + 50000;
        } else {
            totalBiaya = biaya;
        }

        System.out.println("\n=== RINCIAN BIAYA PENGIRIMAN ===");
        System.out.println("Berat Paket : "+ berat + " kg");
        System.out.println("Jarak Tempuh : "+ jarak +" km");
        System.out.println("Volume Paket : "+ volume + " cm3");
        System.out.println("Total Biaya : Rp " + totalBiaya);

        input.close();
    }
}
