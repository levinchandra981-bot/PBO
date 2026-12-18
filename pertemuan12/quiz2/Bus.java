package pertemuan12.quiz2;


class Bus extends Kendaraan {

    Bus() {
        super("Bus", 10000);
    }

    @Override
    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

