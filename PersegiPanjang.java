public class PersegiPanjang {
    private double panjang;
    private double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double luas() {
        return panjang * lebar;
    }

    public double keliling() {
        return 2 * (panjang + lebar);
    }

    public boolean persegi() {
        return panjang == lebar;
    }

    public static void main(String[] args) {
        PersegiPanjang bangun = new PersegiPanjang(8, 8);
        System.out.println("Luas      : " + bangun.luas());
        System.out.println("Keliling  : " + bangun.keliling());
        System.out.println("Persegi?  : " + (bangun.persegi() ? "Ya" : "Tidak"));
    }
}
