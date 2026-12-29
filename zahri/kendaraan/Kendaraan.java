package kendaraan;

public class Kendaraan {
    String merk;
    String jenis;
    int tahunProduksi;

    // Constructor
    Kendaraan(String merk, String jenis, int tahunProduksi) {
        this.merk = merk;
        this.jenis = jenis;
        this.tahunProduksi = tahunProduksi;
    }

    int umur(int tahunIni) {
        return tahunIni - tahunProduksi;
    }

    @Override
    public String toString() {
        return "Merk: " + merk +
               ", Jenis: " + jenis +
               ", Tahun Produksi: " + tahunProduksi;
    }

    public static void main(String[] args) {
        Kendaraan kendaraan = new Kendaraan(
            "Toyota", "Mobil", 2020
        );

        System.out.println(kendaraan);
        System.out.println("Umur Kendaraan: " + kendaraan.umur(2026) + " tahun");
    }
}