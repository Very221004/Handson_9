package latihan1;

// Abstract class (tidak bisa dibuat objek langsung)
public abstract class Hewan {
    protected String nama;

    // Constructor
    public Hewan(String nama) {
        this.nama = nama;
    }

    // Abstract method (harus diimplementasikan oleh subclass)
    public abstract void bersuara();

    // Method non-abstract (umum untuk semua hewan)
    public void makan() {
        System.out.println(nama + " sedang makan");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur");
    }
}
