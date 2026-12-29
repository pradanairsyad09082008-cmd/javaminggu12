public class Mahasiswa {
    private String nama;
    private double ipk;

    public Mahasiswa(String nama) {
        this.nama = nama;
    }

    // IPK hanya diterima jika berada pada rentang 0 sampai 4.
    public void setIpk(double ipk) {
        if (ipk >= 0 && ipk <= 4) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK ditolak. Nilai harus antara 0 sampai 4.");
        }
    }

    public void tampil() {
        System.out.println("Nama : " + nama);
        System.out.println("IPK  : " + ipk);
    }

    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("Andi");
        mhs.setIpk(3.75);
        mhs.tampil();

        System.out.println("\\nMencoba memasukkan IPK di luar batas:");
        mhs.setIpk(4.5);
        mhs.tampil();
    }
}
