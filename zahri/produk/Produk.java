package produk;

public class Produk {
    String nama;
    int stok;

    // Constructor
    Produk(String nama, int stok) {
        this.nama = nama;
        this.stok = stok;
    }

    void kurangiStok(int jumlah) {
        if (jumlah > 0 && jumlah <= stok) {
            stok -= jumlah;
            System.out.println("Stok berhasil dikurangi.");
        } else {
            System.out.println("Stok tidak mencukupi.");
        }
    }

    void tampil() {
        System.out.println("Nama Produk : " + nama);
        System.out.println("Stok        : " + stok);
    }

    public static void main(String[] args) {
        Produk[] daftarProduk = {
            new Produk("Laptop", 10),
            new Produk("Mouse", 20),
            new Produk("Keyboard", 15)
        };

        daftarProduk[0].kurangiStok(3);

        for (Produk p : daftarProduk) {
            p.tampil();
            System.out.println();
        }
    }
}