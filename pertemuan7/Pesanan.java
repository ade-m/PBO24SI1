import java.util.Date;

public class Pesanan {
    private int iDPesanan;
    private Restaurant restaurant;
    private Pelanggan pelanggan;
    private Date tanggalPesanan;

    public Pesanan(){
        this.restaurant= new Restaurant();
        this.pelanggan= new Pelanggan();
    }

    public Pesanan(int iDPesanan, Date tanggalPesanan) {
        this.iDPesanan = iDPesanan;
        this.restaurant= new Restaurant();
        this.pelanggan= new Pelanggan();
        this.tanggalPesanan = tanggalPesanan;
    }

    public int getiDPesanan() {
        return iDPesanan;
    }

    public void setiDPesanan(int iDPesanan) {
        this.iDPesanan = iDPesanan;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public Date getTanggalPesanan() {
        return tanggalPesanan;
    }

    public void setTanggalPesanan(Date tanggalPesanan) {
        this.tanggalPesanan = tanggalPesanan;
    }



}
