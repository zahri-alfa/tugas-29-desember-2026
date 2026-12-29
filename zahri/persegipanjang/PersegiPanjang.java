package persegipanjang;

public class PersegiPanjang {
    double panjang;
    double lebar;

    // Constructor
    PersegiPanjang(double p, double l) {
        panjang = p;
        lebar = l;
    }

    double luas() {
        return panjang * lebar;
    }

    double keliling() {
        return 2 * (panjang + lebar);
    }

    boolean persegi() {
        return panjang == lebar;
    }

    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang(10, 10);

        System.out.println("Luas     : " + pp.luas());
        System.out.println("Keliling : " + pp.keliling());
        System.out.println("Persegi  : " + pp.persegi());
    }
}