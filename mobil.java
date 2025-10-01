public class mobil {
    private String warna;
    private int cc,jlhRoda,jlhPintu;
    private String jenis;
    private Pintu pintu;
    public mobil(int cc, String jenis, int jlhPintu, int jlhRoda, String warna) {
        this.cc = cc;
        this.jenis = jenis;
        this.jlhPintu = jlhPintu;
        this.jlhRoda = jlhRoda;
        this.warna = warna;
    }

    public void mobil(){

    }

    public void mobil(String warna,int cc,int jlhRoda,
            int jlhPintu, String jenis){
        this.warna=warna;  
        this.cc=cc;  
        this.jlhRoda=jlhRoda;  
        this.jlhPintu=jlhPintu;  
        this.jenis=jenis;    
    }

    public void maju(){
        System.out.println("Mobil Maju");
    }

    public void mundur(){
        System.out.println("Mobil Mundur");
    }

    public void dim(){
        System.out.println("!!!!!!!!!!!!!");
    }

    public void rem(){
        System.out.println("Mobil Berhenti");
    }
    public void sen(){
        System.out.println("Mobil mau belok");
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public int getJlhRoda() {
        return jlhRoda;
    }

    public void setJlhRoda(int jlhRoda) {
        this.jlhRoda = jlhRoda;
    }

    public int getJlhPintu() {
        return jlhPintu;
    }

    public void setJlhPintu(int jlhPintu) {
        this.jlhPintu = jlhPintu;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }


}

