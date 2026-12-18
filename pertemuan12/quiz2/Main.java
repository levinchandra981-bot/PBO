package pertemuan12.quiz2;


import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        boolean berhasil = false;

        while (!berhasil) {

            try {
                System.out.println("\n===== PROGRAM BIAYA PARKIR =====");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");

                System.out.print("Pilih jenis kendaraan : ");
                int pilihan = input.nextInt();

                Kendaraan kendaraan;

                if (pilihan == 1) {
                    kendaraan = new Motor();
                } else if (pilihan == 2) {
                    kendaraan = new Mobil();
                } else if (pilihan == 3) {
                    kendaraan = new Bus();
                } else {
                    throw new IllegalArgumentException(
                        "Pilihan kendaraan tidak tersedia."
                    );
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();

                if (jam <= 0) {
                    throw new IllegalArgumentException(
                        "Lama parkir harus lebih dari 0."
                    );
                }

                int total = kendaraan.hitungBiaya(jam);

                System.out.println("\n===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : " +
                        kendaraan.getJenisKendaraan());
                System.out.println("Tarif per jam : Rp" +
                        kendaraan.getTarif());
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + total);

                berhasil = true;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                input.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());

            } finally {
                System.out.println("Proses pengecekan parkir selesai.");
            }

            if (!berhasil) {
                System.out.println("Silakan masukkan kembali data.");
            }
        }

        input.close();
    }
}

