
package PBO9_pertemuan7;
class civitas {
    String nama; 
    String status;
    public civitas(String nama, String status){
        this.nama = nama;
        this.status = status;
    }
    
    void tampilkan(){
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
        System.out.println("``````````````````````````````");
    }
}

class dosen extends civitas{
    public dosen(String nama){
    super(nama, "dosen fakultas teknik");
        }
    }

class mhs extends civitas {
    public mhs(String nama) {
        super(nama, "Mahasiswa Fakultas Teknik");
    }
}

class staff extends civitas {
    public staff(String nama) {
        super(nama, "Staff Fakultas Teknik");
    }
}

public class No6 {
    public static void main(String[] args) {
        
        civitas c1 = new dosen("Bpk.Sutono");
        civitas c2 = new mhs("M.Ajhar");
        civitas c3 = new staff("Ibu Siti");

        System.out.println("=== DATA CIVITAS AKADEMIKA FAKULTAS TEKNIK ===");
        c1.tampilkan();
        c2.tampilkan();
        c3.tampilkan();
    }
}
