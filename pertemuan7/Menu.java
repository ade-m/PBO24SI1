public class Menu {
    private int iDMenu;
    private String namaMenu;
    private Long harga;
    private String deskripsi;

    public Menu(String deskripsi, Long harga, int iDMenu, String namaMenu) {
        this.deskripsi = deskripsi;
        this.harga = harga;
        this.iDMenu = iDMenu;
        this.namaMenu = namaMenu;
    }

    public int getiDMenu() {
        return iDMenu;
    }

    public void setiDMenu(int iDMenu) {
        this.iDMenu = iDMenu;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public void setNamaMenu(String namaMenu) {
        this.namaMenu = namaMenu;
    }

    public Long getHarga() {
        return harga;
    }

    public void setHarga(Long harga) {
        this.harga = harga;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }


}
