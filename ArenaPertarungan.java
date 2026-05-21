
import java.util.Scanner;

public class ArenaPertarungan {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            Musuh monster1 = new slime();
            Musuh monster2 = new Naga();

            System.out.println("====");
            System.out.println("Selamat datang di Arena RPG 2D");
            System.out.println("====\n");

            boolean gameRunning = true;
            while (gameRunning) {
                System.out.println("\n--- MENU UTAMA ---");
                System.out.println("1. Serang slime");
                System.out.println("2. Serang Naga");
                System.out.println("3. Kabur (Keluar)");
                System.out.print("Pilih target serangan (1/2/3):");
                int pilihanTarget= input.nextInt();
                
                if (pilihanTarget == 3) {
                    System.out.println("\nAnda melarikan diri dari pertarungan...");
                    gameRunning = false;
                    continue;
                }
                System.out.print("Masukkan kekuatan serangan Anda (10-100): ");
                int power = input.nextInt();

                if (power < 10 || power > 100) {
                    throw new SeranganTidakValidException("Kekuatan serangan harus antara 10 dan 100. Nilai yang dimasukkan: " + power);
                }

                System.out.println("\nPilih tipe balasan monster:");
                System.out.println("1. Serangan Fisik");
                System.out.println("2. Serangan Sihir");
                System.out.println("pilihan (1/2):");
                int tipeBalasan = input.nextInt();
                
            }
        } catch (SeranganTidakValidException e) {
            System.out.println("Kesalahan: " + e.getMessage());
        }
    }
}