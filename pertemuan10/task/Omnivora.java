package pertemuan10.task;

public class Omnivora extends Hewan {

    public Omnivora(String nama, int umur, String jenis,
                    String habitat, String keunikan) {

        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public void makanan() {
        System.out.println("Kategori   : Omnivora");
        System.out.println(getNama() + " memakan tumbuhan dan daging.");
    }

    @Override
    protected void tampilkanPerilaku() {
        System.out.println("Perilaku   : Memakan tumbuhan dan hewan.");
    }
}