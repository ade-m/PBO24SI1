
import java.util.ArrayList;
import java.util.Date;

public class Main {
    
    public static void main(String[] args) {
        Pelanggan budi = new Pelanggan("Medan", 
        1, "Budi");
        Menu bakso = new Menu("Bakso kuah sapi nikmat enak sekali", 
                new Long(30000), 1, "Bakso Sapi");
        Menu bakso2 = new Menu("Bakso kuah ayam nikmat enak sekali", 
                new Long(30000), 2, "Bakso Ayam");
        ArrayList<Menu> menu = new ArrayList<>();
        menu.add(bakso);
        menu.add(bakso2);

        Restaurant restaurant = new Restaurant("Juanda", 
                            1, "Bakso Amat");
        restaurant.setMenu(menu);

        Pesanan pesanan = new Pesanan(1, new Date());
        pesanan.setRestaurant(restaurant);
        pesanan.setPelanggan(budi);
    }
}
