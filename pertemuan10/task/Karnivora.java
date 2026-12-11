package pertemuan10.task;

public class Karnivora extends Hewan {

    public Karnivora(String nama, int umur, String jenis,
                     String habitat, String keunikan) {

        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public void makanan() {
        System.out.println("Kategori   : Karnivora");
        System.out.println(getNama() + " memakan daging.");
    }

    @Override
    protected void tampilkanPerilaku() {
        System.out.println("Perilaku   : Berburu hewan lain.");
    }
}