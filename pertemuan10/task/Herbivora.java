package pertemuan10.task;

public class Herbivora extends Hewan {

    public Herbivora(String nama, int umur, String jenis,
                     String habitat, String keunikan) {

        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public void makanan() {
        System.out.println("Kategori   : Herbivora");
        System.out.println(getNama() + " memakan tumbuhan.");
    }

    @Override
    protected void tampilkanPerilaku() {
        System.out.println("Perilaku   : Memakan rumput atau tumbuhan.");
    }
}