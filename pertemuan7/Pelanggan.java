public class Pelanggan {
    private int iDPelanggan;
    private String nama;
    private String alamat;

    public Pelanggan(){}

    public Pelanggan(String alamat, int iDPelanggan, String nama) {
        this.alamat = alamat;
        this.iDPelanggan = iDPelanggan;
        this.nama = nama;
    }

    public int getiDPelanggan() {
        return iDPelanggan;
    }

    public void setiDPelanggan(int iDPelanggan) {
        this.iDPelanggan = iDPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }


}
