
package PBO9_pertemuan7;

import java.util.Scanner;

class mahasiswa{
    String npm;
    String nama;
    String kelas;
    
    public mahasiswa(String npm, String nama, String kelas){
        this.npm = npm;
        this.nama = nama;
        this.kelas = kelas;
    }
    String tampilkan(){
        return "Nama  : " + nama + "\n" +
               "Kelas : " + kelas + "\n" +
               "NPM   : " + npm + "\n";
                
    }
    
}
public class No7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Nama   : ");
        String nama = input.nextLine();
        System.out.print("Masukan Kelas  : ");
        String kelas = input.nextLine();
        System.out.print("Masukan NPM    : ");
        String npm = input.nextLine();
        
       mahasiswa mhs = new mahasiswa(npm, nama, kelas);
        System.out.println("~~~~Data Mahasiswa~~~~");
        System.out.println(mhs.tampilkan());
        
        input.close();
    }
    
}
