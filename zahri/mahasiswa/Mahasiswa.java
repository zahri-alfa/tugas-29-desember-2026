package mahasiswa;

public class Mahasiswa {
    private double ipk;

    // Setter
    public void setIpk(double nilai) {
        if (nilai >= 0 && nilai <= 4) {
            ipk = nilai;
            System.out.println("IPK berhasil disimpan.");
        } else {
            System.out.println("IPK harus antara 0 sampai 4!");
        }
    }

    // Getter
    public double getIpk() {
        return ipk;
    }

    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa();

        mhs.setIpk(3.75);
        System.out.println("IPK Mahasiswa: " + mhs.getIpk());

        mhs.setIpk(5.5);
    }
}