package latihan1;

public class IntroToAbstractionPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to Abstraction
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * konsep abstraction dan abstract class.
         */

        // ===== TANPA ABSTRACTION: CARA BIASA =====
        System.out.println("=== TANPA ABSTRACTION ===");

        // Contoh class tanpa abstraction
        HewanBiasa hewan = new HewanBiasa("Hewan Umum");
        hewan.bersuara(); // Output: Hewan Umum mengeluarkan suara umum (tidak spesifik)

        // ===== DENGAN ABSTRACTION: MENGGUNAKAN ABSTRACT CLASS =====
        System.out.println("\n=== DENGAN ABSTRACTION ===");

        // Membuat object Kucing
        Kucing kucing = new Kucing("Kitty");
        kucing.bersuara();
        kucing.makan();
        kucing.tidur();

        // Membuat object Anjing
        Anjing anjing = new Anjing("Bobby");
        anjing.bersuara();
        anjing.makan();
        anjing.tidur();

        // Membuat object Burung
        Burung burung = new Burung("Tweety");
        burung.bersuara();
        burung.makan();
        burung.tidur();

        // ===== DEMONSTRASI ABSTRACTION =====
        System.out.println("\n=== DEMONSTRASI ABSTRACTION ===");

        // Polymorphic array berisi berbagai jenis hewan
        Hewan[] hewanArray = new Hewan[3];
        hewanArray[0] = new Kucing("Kitty");
        hewanArray[1] = new Anjing("Bobby");
        hewanArray[2] = new Burung("Tweety");

        for (Hewan h : hewanArray) {
            h.bersuara();
        }

        // ===== KEUNTUNGAN ABSTRACTION =====
        System.out.println("\n=== KEUNTUNGAN ABSTRACTION ===");
        System.out.println("1. Mencegah pembuatan objek dari class yang terlalu umum.");
        System.out.println("2. Memastikan subclass mengimplementasikan perilaku penting.");
        System.out.println("3. Mempermudah pengelolaan kode dengan konsep kerangka dasar class.");
        System.out.println("4. Mendukung Polymorphism dan code reusability.");
        System.out.println("5. Memperjelas struktur program dan mengurangi duplikasi kode.");
    }
}
