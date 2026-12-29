package lingkaran;

public class Lingkaran {
    double jariJari;

    Lingkaran(double r) {
        jariJari = r;
    }

    double luas() {
        return Math.PI * jariJari * jariJari;
    }

    double keliling() {
        return 2 * Math.PI * jariJari;
    }

    public static void main(String[] args) {
        Lingkaran lingkaran = new Lingkaran(7);

        System.out.println("Luas: " + lingkaran.luas());
        System.out.println("Keliling: " + lingkaran.keliling());
    }
}