package latihan3;

public class PegawaiTetap extends Pegawai {
    private double bonus;

    public PegawaiTetap(String nama, double gajiPokok, double bonus) {
        super(nama, gajiPokok);
        this.bonus = bonus;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Pegawai Tetap: " + nama);
        System.out.println("Gaji Pokok: Rp " + gajiPokok);
        System.out.println("Bonus Tahunan: Rp " + bonus);
        System.out.println("Total Gaji: Rp " + (gajiPokok + bonus));
    }
}
