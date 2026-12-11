import java.util.Scanner;

class Barang {
    private String kode, nama;
    protected int stok;
    private double harga;
    Barang(String kode, String nama, int stok, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.stok = stok;
        this.harga = harga;
    }
    String getKode() { return kode; }
    String getNama() { return nama; }
    int getStok() { return stok; }
    double getHarga() { return harga; }
    void setStok(int stok) { this.stok = stok; }
    void setHarga(double harga) { this.harga = harga; }
}



public class projekPBO {
    static Scanner in = new Scanner(System.in);
    static Barang[] barang = new Barang[50];
    static int jumlah = 0;

    static void tampil() {
        if (jumlah == 0) { System.out.println("Belum ada data barang."); return; }
        System.out.printf("%-10s %-15s %-8s %s%n", "Kode", "Nama", "Stok", "Harga");
        for (int i = 0; i < jumlah; i++) {
            System.out.printf("%-10s %-15s %-8d Rp%.0f%n",
                    barang[i].getKode(), barang[i].getNama(),
                    barang[i].getStok(), barang[i].getHarga());
        }
    }

    public static void main(String[] args) {
        int pilih;
        do {
            System.out.println("\n=== BARANG ELEKTRONIK ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Tampilkan Barang");
            System.out.println("3. Keluar");
            System.out.print("Pilih: ");
            pilih = in.nextInt();
            in.nextLine();

            switch (pilih) {
                case 1:
                    if (jumlah >= 50) {
                        System.out.println("Data barang sudah penuh!");
                        break;
                    }
                    System.out.print("Kode: "); String k = in.nextLine();
                    System.out.print("Nama: "); String n = in.nextLine();
                    System.out.print("Stok: "); int s = in.nextInt();
                    System.out.print("Harga: "); double h = in.nextDouble();
                    in.nextLine();
                    if (s >= 0 && h > 0 && !k.isEmpty() && !n.isEmpty()) {
                        barang[jumlah++] = new Barang(k, n, s, h);
                        System.out.println("Barang berhasil ditambahkan!");
                    } else System.out.println("Data tidak valid!");
                    break;
                case 2:
                    tampil();
                    break;
                case 3:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan salah!");
            }
        } while (pilih != 3);
        in.close();
    }
}
