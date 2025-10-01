public class Prodi {
    private String id;
    private String namaProdi;
    private String kaprodi;
    private Fakultas fakultas;

    public Prodi() {
    }

    public Prodi(Fakultas fakultas, String id, String kaprodi, String namaProdi) {
        this.fakultas = fakultas;
        this.id = id;
        this.kaprodi = kaprodi;
        this.namaProdi = namaProdi;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNamaProdi() {
        return namaProdi;
    }

    public void setNamaProdi(String namaProdi) {
        this.namaProdi = namaProdi;
    }

    public String getKaprodi() {
        return kaprodi;
    }

    public void setKaprodi(String kaprodi) {
        this.kaprodi = kaprodi;
    }

    public Fakultas getFakultas() {
        return fakultas;
    }

    public void setFakultas(Fakultas fakultas) {
        this.fakultas = fakultas;
    }



}
