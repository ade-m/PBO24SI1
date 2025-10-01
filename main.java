public class main {
    
    public static void main(String[] args) {
        mobil avanza  = new mobil(1500, "Bensin", 4, 
        4, "Hitam");    
        System.out.println("Warna : "+avanza.getWarna());
        avanza.maju();
        avanza.mundur();
        avanza.rem();
        avanza.dim();
        avanza.dim();
        avanza.setWarna("Silver");        
        System.out.println("Warna : "+avanza.getWarna());
    }

}
