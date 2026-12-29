public class Pelanggan {
    private static int jumlahObjek = 0;
    private String nama;

    public Pelanggan(String nama) {
        this.nama = nama;
        jumlahObjek++;
    }

    public static int getJumlahObjek() {
        return jumlahObjek;
    }

    public void tampil() {
        System.out.println("Nama pelanggan: " + nama);
    }

    public static void main(String[] args) {
        Pelanggan p1 = new Pelanggan("Rina");
        Pelanggan p2 = new Pelanggan("Budi");
        Pelanggan p3 = new Pelanggan("Siti");

        p1.tampil();
        p2.tampil();
        p3.tampil();

        System.out.println("Jumlah objek Pelanggan: " + Pelanggan.getJumlahObjek());
    }
}
