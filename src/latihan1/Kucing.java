package latihan1;

// Subclass dari Hewan
public class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " berkata: Meong!");
    }
}
