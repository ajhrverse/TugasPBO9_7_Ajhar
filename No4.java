
package PBO9_pertemuan7;
class sumpahPemuda{
    String teks;
    String isi;
    public sumpahPemuda(){
        teks = "Kami putra dan putri Indonesia,\n";
    }
    public String isi(){
        isi =" mengaku bertumpah darah yang satu,"
             + " tanah air Indonesia.\n"
             + "Kami putra dan putri Indonesia,\n"
             + " mengaku berbangsa yang satu, bangsa Indonesia. \n"
             + "Kami putra dan putri Indonesia, \n"
             + "menjunjung bahasa persatuan, bahasa Indonesia."; 
        return isi ;
    }
}
public class No4 {
    public static void main(String[] args) {
        sumpahPemuda input = new sumpahPemuda();
        System.out.println("Sumpah Pemuda");
        System.out.println("Isinya :");
        System.out.print(input.teks + input.isi());
    }
}
