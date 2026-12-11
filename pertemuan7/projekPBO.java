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

    // PERTEMUAN 7: SIMPLE VARIABLES
    static double hitungDiskon(double total, double persen) {
        return total * persen / 100;
    }

    // PERTEMUAN 7: REFERENCE VARIABLES DAN CALLING SEQUENCE
    static void cetakStruk(Barang data, int banyak, double total, double persen) {
        double diskon = hitungDiskon(total, persen);
        System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println(data.getNama() + " x " + banyak);
        System.out.printf("Total: Rp%.0f%n", total);
        System.out.printf("Diskon: Rp%.0f%n", diskon);
        System.out.printf("Bayar: Rp%.0f%n", total - diskon);
    }


    public static void main(String[] args) {
        int pilih;
        do {
            System.out.println("\n=== BARANG ELEKTRONIK ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Tampilkan Barang");
            System.out.println("3. Ubah Stok");
            System.out.println("4. Keluar");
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
                    System.out.print("Kode barang: ");
                    String c = in.nextLine();
                    boolean ketemu = false;
                    for (int i = 0; i < jumlah; i++) {
                        if (barang[i].getKode().equalsIgnoreCase(c)) {
                            System.out.print("Stok baru: ");
                            int st = in.nextInt(); in.nextLine();
                            if (st >= 0) { barang[i].setStok(st); System.out.println("Stok diubah."); }
                            else System.out.println("Stok tidak valid.");
                            ketemu = true; break;
                        }
                    }
                    if (!ketemu) System.out.println("Barang tidak ditemukan.");
                    break;
                case 4:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan salah!");
            }
        } while (pilih != 4);
        in.close();
    }
}
