package pertemuan10.task;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int jumlah;

        System.out.println("================================");
        System.out.println("          DATA HEWAN");
        System.out.println("================================");

        do {
            System.out.print("Masukkan jumlah hewan (minimal 2): ");
            jumlah = input.nextInt();
            input.nextLine();

            if (jumlah < 2) {
                System.out.println("Jumlah hewan minimal 2!");
            }

        } while (jumlah < 2);

        System.out.print("\nMasukkan nama hewan yang dicari: ");
        String cari = input.nextLine();

        boolean ditemukan = false;

        for (int i = 1; i <= jumlah; i++) {

            System.out.println("\n================================");
            System.out.println("DATA HEWAN KE-" + i);
            System.out.println("================================");

            System.out.println("1. Herbivora");
            System.out.println("2. Karnivora");
            System.out.println("3. Omnivora");

            System.out.print("Pilih kategori makanan: ");
            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan < 1 || pilihan > 3) {
                System.out.println("Pilihan tidak tersedia!");
                i--;
                continue;
            }

            System.out.print("Masukkan nama hewan: ");
            String nama = input.nextLine();

            System.out.print("Masukkan umur: ");
            int umur = input.nextInt();
            input.nextLine();

            System.out.print("Masukkan jenis hewan: ");
            String jenis = input.nextLine();

            System.out.print("Masukkan habitat: ");
            String habitat = input.nextLine();

            System.out.print("Masukkan keunikan: ");
            String keunikan = input.nextLine();

            Hewan hewan;

            switch (pilihan) {
                case 1:
                    hewan = new Herbivora(nama, umur, jenis,
                                          habitat, keunikan);
                    break;

                case 2:
                    hewan = new Karnivora(nama, umur, jenis,
                                          habitat, keunikan);
                    break;

                default:
                    hewan = new Omnivora(nama, umur, jenis,
                                         habitat, keunikan);
                    break;
            }

            System.out.println("\n--- INFORMASI HEWAN ---");

            hewan.tampilkanInfo();
            hewan.makanan();

            if (hewan.getNama().equalsIgnoreCase(cari)) {
                ditemukan = true;
            }
        }

        System.out.println("\n================================");
        System.out.println("        HASIL PENCARIAN");
        System.out.println("================================");

        if (ditemukan) {
            System.out.println("Hewan " + cari + " ditemukan!");
        } else {
            System.out.println("Hewan tidak ditemukan!");
        }

        input.close();
    }
}