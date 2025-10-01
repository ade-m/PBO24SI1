public class Fakultas {
    private String id;
    private String namaFakultas;
    private String namaDekan;

    private Fakultas(){}

    public Fakultas(String id, String namaDekan, String namaFakultas) {
        this.id = id;
        this.namaDekan = namaDekan;
        this.namaFakultas = namaFakultas;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNamaFakultas() {
        return namaFakultas;
    }

    public void setNamaFakultas(String namaFakultas) {
        this.namaFakultas = namaFakultas;
    }

    public String getNamaDekan() {
        return namaDekan;
    }

    public void setNamaDekan(String namaDekan) {
        this.namaDekan = namaDekan;
    }

}
