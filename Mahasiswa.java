
import java.text.SimpleDateFormat;
import java.util.Date;

public class Mahasiswa {
    private String studentID;
    private String nama;
    private String jenisKelamin;
    private String tempatLahir;
    private Date tanggalLahir;
    private Date tanggalMasuk;
    private Prodi prodi;

    public Mahasiswa() {
    }

    public Mahasiswa(String jenisKelamin, String nama, Prodi prodi,
     String studentID, Date tanggalLahir, Date tanggalMasuk,
      String tempatLahir) {
        this.jenisKelamin = jenisKelamin;
        this.nama = nama;
        this.prodi = prodi;
        this.studentID = studentID;
        this.tanggalLahir = tanggalLahir;
        this.tanggalMasuk = tanggalMasuk;
        this.tempatLahir = tempatLahir;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getTempatLahir() {
        return tempatLahir;
    }

    public void setTempatLahir(String tempatLahir) {
        this.tempatLahir = tempatLahir;
    }

    public Date getTanggalLahir() {
        return tanggalLahir;
    }

    public void setTanggalLahir(Date tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    public Date getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(Date tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public Prodi getProdi() {
        return prodi;
    }

    public void setProdi(Prodi prodi) {
        this.prodi = prodi;
    }

    @Override
    public String toString() {
        SimpleDateFormat formatter = 
                    new SimpleDateFormat("dd-MM-yyyy");
        return this.getNama()+"\t" + this.getStudentID()+"\t" +
        this.getProdi().getNamaProdi() + "\t" +this.getJenisKelamin() 
        + "\t" +this.getTempatLahir()+"," + 
        formatter.format(this.getTanggalLahir());
    }

    public String toString(String nama){ return "Tidak Ada";}


}
