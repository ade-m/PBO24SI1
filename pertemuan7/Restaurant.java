
import java.util.ArrayList;

public class Restaurant {
    private int iDRestaurant;
    private String nama;
    private String alamat;
    private ArrayList<Menu> menu;

    public Restaurant(){}

    public Restaurant(String alamat, int iDRestaurant, String nama) {
        this.alamat = alamat;
        this.iDRestaurant = iDRestaurant;
        this.nama = nama;
    }


    public int getiDRestaurant() {
        return iDRestaurant;
    }

    public void setiDRestaurant(int iDRestaurant) {
        this.iDRestaurant = iDRestaurant;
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

    public ArrayList<Menu> getMenu() {
        return menu;
    }

    public void setMenu(ArrayList<Menu> menu) {
        this.menu = menu;
    }



}
