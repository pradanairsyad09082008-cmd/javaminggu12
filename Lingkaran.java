public class Lingkaran {
    private double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    public double luas() {
        return Math.PI * jariJari * jariJari;
    }

    public double keliling() {
        return 2 * Math.PI * jariJari;
    }

    public static void main(String[] args) {
        Lingkaran lingkaran = new Lingkaran(7);
        System.out.printf("Luas lingkaran     : %.2f%n", lingkaran.luas());
        System.out.printf("Keliling lingkaran : %.2f%n", lingkaran.keliling());
    }
}
