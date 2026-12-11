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

    String getKode() {
        return kode;
    }

    String getNama() {
        return nama;
    }

    int getStok() {
        return stok;
    }

    double getHarga() {
        return harga;
    }

    void setStok(int stok) {
        this.stok = stok;
    }

    void setHarga(double harga) {
        this.harga = harga;
    }

    String getDetail() {
        return "Jenis: Barang Umum";
    }
}

class BarangElektronik extends Barang {
    private int garansiBulan;

    BarangElektronik(String k, String n, int s, double h, int g) {
        super(k, n, s, h);
        garansiBulan = g;
    }

    int getGaransiBulan() {
        return garansiBulan;
    }

    @Override
    String getDetail() {
        return "Jenis: Elektronik\nGaransi: " + garansiBulan + " bulan";
    }
}

class Laptop extends BarangElektronik {
    private int ramGB;

    Laptop(String k, String n, int s, double h, int g, int r) {
        super(k, n, s, h, g);
        ramGB = r;
    }

    int getRamGB() {
        return ramGB;
    }

    @Override
    String getDetail() {
        return "Jenis: Laptop\nGaransi: " + getGaransiBulan()
                + " bulan\nRAM: " + ramGB + " GB";
    }
}

class BarangAksesoris extends Barang {
    private String jenisAksesoris;

    BarangAksesoris(String k, String n, int s, double h, String a) {
        super(k, n, s, h);
        jenisAksesoris = a;
    }

    String getJenisAksesoris() {
        return jenisAksesoris;
    }

    @Override
    String getDetail() {
        return "Jenis: Aksesoris\nKategori: " + jenisAksesoris;
    }
}

public class projekPBO {
    static Scanner in = new Scanner(System.in);
    static Barang[] barang = new Barang[50];
    static int jumlah = 0;

    static void tampil() {
        if (jumlah == 0) {
            System.out.println("Belum ada data barang.");
            return;
        }

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nKode: " + barang[i].getKode());
            System.out.println("Nama: " + barang[i].getNama());
            System.out.println("Stok: " + barang[i].getStok());
            System.out.printf("Harga: Rp%.0f%n", barang[i].getHarga());

            System.out.println(barang[i].getDetail());
        }
    }

    static double hitungDiskon(double total, double persen) {
        return total * persen / 100;
    }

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
            System.out.println("\n=== SISTEM DATA BARANG ELEKTRONIK ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Tampilkan Barang");
            System.out.println("3. Jual Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");

            pilih = in.nextInt();
            in.nextLine();

            switch (pilih) {
                case 1:
                    if (jumlah >= barang.length) {
                        System.out.println("Data barang sudah penuh!");
                        break;
                    }

                    System.out.print("Kode: ");
                    String k = in.nextLine();

                    System.out.print("Nama: ");
                    String n = in.nextLine();

                    System.out.print("Stok: ");
                    int s = in.nextInt();

                    System.out.print("Harga: ");
                    double h = in.nextDouble();
                    in.nextLine();

                    System.out.println("Jenis: 1 Laptop, 2 Elektronik, 3 Aksesoris");
                    System.out.print("Pilih jenis: ");
                    int j = in.nextInt();
                    in.nextLine();

                    if (j == 1) {
                        System.out.print("Garansi (bulan): ");
                        int g = in.nextInt();

                        System.out.print("RAM (GB): ");
                        int r = in.nextInt();
                        in.nextLine();

                        barang[jumlah++] = new Laptop(k, n, s, h, g, r);

                    } else if (j == 2) {
                        System.out.print("Garansi (bulan): ");
                        int g = in.nextInt();
                        in.nextLine();

                        barang[jumlah++] = new BarangElektronik(k, n, s, h, g);

                    } else if (j == 3) {
                        System.out.print("Kategori aksesoris: ");
                        String a = in.nextLine();

                        barang[jumlah++] = new BarangAksesoris(k, n, s, h, a);

                    } else {
                        System.out.println("Jenis tidak valid!");
                        break;
                    }

                    System.out.println("Barang berhasil ditambahkan!");
                    break;

                case 2:
                    tampil();
                    break;

                case 3:
                    System.out.print("Kode barang: ");
                    String cari = in.nextLine();

                    int pos = -1;

                    for (int i = 0; i < jumlah; i++) {
                        if (barang[i].getKode().equalsIgnoreCase(cari)) {
                            pos = i;
                            break;
                        }
                    }

                    if (pos >= 0) {
                        System.out.print("Jumlah beli: ");
                        int b = in.nextInt();
                        in.nextLine();

                        if (b > 0 && b <= barang[pos].getStok()) {
                            double total = barang[pos].getHarga() * b;

                            barang[pos].setStok(
                                barang[pos].getStok() - b
                            );

                            System.out.print("Diskon (0-100%): ");
                            double persen = in.nextDouble();
                            in.nextLine();

                            if (persen < 0 || persen > 100) {
                                persen = 0;
                            }

                            cetakStruk(barang[pos], b, total, persen);

                        } else {
                            System.out.println("Stok tidak cukup atau jumlah tidak valid!");
                        }

                    } else {
                        System.out.println("Barang tidak ditemukan.");
                    }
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
