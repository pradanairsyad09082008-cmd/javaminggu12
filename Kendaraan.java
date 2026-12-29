import java.time.Year;

public class Kendaraan {
    private String merek;
    private int tahunProduksi;

    public Kendaraan(String merek, int tahunProduksi) {
        this.merek = merek;
        this.tahunProduksi = tahunProduksi;
    }

    public int umur(int tahunIni) {
        return Math.max(0, tahunIni - tahunProduksi);
    }

    @Override
    public String toString() {
        return "Merek: " + merek + ", Tahun produksi: " + tahunProduksi;
    }

    public static void main(String[] args) {
        Kendaraan kendaraan = new Kendaraan("Toyota", 2020);
        int tahunIni = Year.now().getValue();

        System.out.println(kendaraan);
        System.out.println("Umur kendaraan: " + kendaraan.umur(tahunIni) + " tahun");
    }
}
