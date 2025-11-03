package latihan1;

// Contoh class tanpa abstraction
public class HewanBiasa {
    protected String nama;

    public HewanBiasa(String nama) {
        this.nama = nama;
    }

    public void bersuara() {
        System.out.println(nama + " mengeluarkan suara umum (tidak spesifik)");
    }
}
