
import java.util.Date;

public class SIAK {
    public static void main(String[] args) {
        Fakultas fti = new Fakultas("1", 
        "Bapak",
         "Fakultas Teknologi Informasi");
        Prodi si = new Prodi(fti, "1", 
        "Jefri Junifer Pangaribuan, S.Kom., M.Kom", 
        "Sistem Informasi");

        Mahasiswa mhs1 = new Mahasiswa("Laki-laki", 
        "Joshua", 
        si, "03081240001", 
        new Date(2006, 12, 12), 
        new Date(2024, 6, 01), 
        "Medan");

        System.out.println(mhs1.toString());
        System.out.println(mhs1.toString(" ").toString());
        System.out.println("Nama :" + mhs1.getNama());
        System.out.println(
            mhs1.getProdi().getNamaProdi());
        System.out.println(
            mhs1.getProdi()
            .getFakultas()
            .getNamaFakultas());    

    }
}
