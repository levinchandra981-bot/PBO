package pertemuan12.quiz2;

class Motor extends Kendaraan {

    Motor() {
        super("Motor", 2000);
    }

    @Override
    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}
