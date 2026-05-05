import java.util.Scanner;

public class ManusiaMain {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA MANUSIA ===");

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = input.nextInt();

        Manusia manusia = new Manusia(nama, umur);

        System.out.println("\n=== OUTPUT ===");
        manusia.tampilkanNama();
        manusia.tampilkanUmur();
        manusia.makan();
        manusia.berjalan();
        manusia.bersuara();

        input.close();
    }
}