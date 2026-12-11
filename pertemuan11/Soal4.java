public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        } else if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        } else {
            System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
        }
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
