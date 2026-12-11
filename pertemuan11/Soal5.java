import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = scanner.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = scanner.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harap masukkan bilangan bulat.");
                scanner.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Error matematika! Pembagi (b) tidak boleh bernilai 0.");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        scanner.close();
    }
}
