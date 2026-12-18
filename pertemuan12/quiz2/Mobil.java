package pertemuan12.quiz2;

class Mobil extends Kendaraan {

    Mobil() {
        super("Mobil", 5000);
    }

    @Override
    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

