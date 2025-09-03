import java.util.Scanner;
public class pertemuan31 {
    static final double PI = 3.14;
    //lingkaran pi*r^2
    //function luaslingkaran=> nilai pecahan float double
    public static  double getLuasLingkaran(double r){
        double luas = PI*r*r;
        return luas;
    }
        //persegi panjang p*l
    //function luaslingkaran=> nilai pecahan float double
    public static  double getLuasPersegiPanjang(double p,double l){
        double luas = p*l;
        return luas;
    }

    //menu
    public static void getMenu(){
        System.out.println("PROGRAM MENGHITUNG LUAS BANGUN RUANG");
        System.out.println("Menu:");
        System.out.println("1. Menghitung Luas Lingkaran");
        System.out.println("2. Menghitung Luas Persegi Panjang");
        System.out.print("Pilihan (1/2) : ");
    }
    public static void main(String[] args) {
        getMenu();
        int pilihan=0;
        Scanner inputan = new Scanner(System.in);
        pilihan = inputan.nextInt();
        if(pilihan==1){
            double r=0.0;
            double luas=0.0;
            //input
            System.out.print("Input Jari-jari lingkaran : ");
            r= inputan.nextDouble();
            //proses
            luas = getLuasLingkaran(r);
            //output
            System.out.println("Luas Lingkaran \t\t\t: " + luas);
        }else if(pilihan==2){
            double p=0.0;
            double l=0.0;
            double luasPersegi=0.0;
            //input
            System.out.print("Input Panjang Persegi \t: ");
            p= inputan.nextDouble();
            System.out.print("Input Lebar Persegi \t: ");
            l= inputan.nextDouble();
            //proses
            luasPersegi = getLuasPersegiPanjang(p, l);
            //output
            System.out.println("Luas Persegi \t\t: " + luasPersegi);
        }
        else{
            System.out.println("Pilihan tidak ada pada menu");
        }
    }
}
