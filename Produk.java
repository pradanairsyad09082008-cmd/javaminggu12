public class Produk {
    private String nama;
    private int stok;

    public Produk(String nama, int stok) {
        this.nama = nama;
        this.stok = Math.max(0, stok);
    }

    public void kurangiStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pengurangan harus lebih dari 0.");
        } else if (jumlah > stok) {
            System.out.println("Stok " + nama + " tidak mencukupi.");
        } else {
            stok -= jumlah;
            System.out.println("Stok " + nama + " berhasil dikurangi.");
        }
    }

    public void tampil() {
        System.out.println(nama + " | Stok: " + stok);
    }

    public static void main(String[] args) {
        Produk[] daftarProduk = {
            new Produk("Buku Tulis", 20),
            new Produk("Pulpen", 15),
            new Produk("Penghapus", 10)
        };

        System.out.println("Stok awal:");
        for (Produk produk : daftarProduk) {
            produk.tampil();
        }

        daftarProduk[0].kurangiStok(5);
        daftarProduk[1].kurangiStok(3);

        System.out.println("\\nStok setelah dikurangi:");
        for (Produk produk : daftarProduk) {
            produk.tampil();
        }
    }
}
