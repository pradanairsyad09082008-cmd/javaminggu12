public class Buku {
    private String judul;
    private String penulis;
    private double harga;

    public Buku(String judul, String penulis, double harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    public void tampil() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.printf("Harga   : Rp%.2f%n", harga);
    }

    public static void main(String[] args) {
        Buku buku1 = new Buku("Laskar Pelangi", "Andrea Hirata", 85000);
        buku1.tampil();
    }
}
