package pertemuan10.task;

public abstract class Hewan {

    private String nama;
    private int umur;
    private String jenis;
    private String habitat;
    private String keunikan;

    public Hewan(String nama, int umur, String jenis,
                 String habitat, String keunikan) {

        this.nama = nama;
        this.umur = umur;
        this.jenis = jenis;
        this.habitat = habitat;
        this.keunikan = keunikan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public String getKeunikan() {
        return keunikan;
    }

    public void setKeunikan(String keunikan) {
        this.keunikan = keunikan;
    }

    public void tampilkanInfo() {
        System.out.println("Nama       : " + getNama());
        System.out.println("Umur       : " + getUmur() + " tahun");
        System.out.println("Jenis      : " + getJenis());
        System.out.println("Habitat    : " + getHabitat());
        System.out.println("Keunikan   : " + getKeunikan());

        tampilkanPerilaku();
    }

    protected void tampilkanPerilaku() {
        System.out.println("Perilaku   : Hewan memiliki kebiasaan makan.");
    }

    public abstract void makanan();
}