package buku;

public class Buku {
    String judul;
    String penulis;
    double harga;

    // Constructor
    public Buku(String judul, String penulis, double harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    // Method tampil
    void tampil() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.println("Harga   : Rp" + harga);
    }

    // Main method
    public static void main(String[] args) {
        Buku buku1 = new Buku("Pemrograman Java", "Zahri", 75000);

        buku1.tampil();
    }
}