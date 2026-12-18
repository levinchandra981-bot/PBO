package pertemuan12.quiz2;


class Kendaraan {
    protected String jenisKendaraan;
    protected int tarif;

    Kendaraan(String jenisKendaraan, int tarif) {
        this.jenisKendaraan = jenisKendaraan;
        this.tarif = tarif;
    }

    int hitungBiaya(int jam) {
        return tarif * jam;
    }

    String getJenisKendaraan() {
        return jenisKendaraan;
    }

    int getTarif() {
        return tarif;
    }
}

