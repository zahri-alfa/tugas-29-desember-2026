package pelanggan;

public class Pelanggan {
    String nama;

    static int jumlahObjek = 0;

    // Constructor
    Pelanggan(String nama) {
        this.nama = nama;
        jumlahObjek++;
    }

    void tampil() {
        System.out.println("Nama Pelanggan: " + nama);
    }

    public static void main(String[] args) {
        Pelanggan p1 = new Pelanggan("Zahri");
        Pelanggan p2 = new Pelanggan("Andi");
        Pelanggan p3 = new Pelanggan("Budi");

        p1.tampil();
        p2.tampil();
        p3.tampil();

        System.out.println("Jumlah Objek: " + jumlahObjek);
    }
}