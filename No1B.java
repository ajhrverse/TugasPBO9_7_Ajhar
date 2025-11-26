
package PBO9_pertemuan7;

public class No1B {
    public static void main(String[] args) {
//mekanisme sebuah kelas menjadi objek
//Tahapan :
//a.compiler membaca class
//program memahami struktur class(atribut,methode).
//b. keywoard new dipanggil
//new memberi intruksi agar memori disiapkan.
//c.alokasi memori dilakukan 
//system menyediakan ruang RAM untuk project baru.
//d.construktor dijalankan
//jika ada constructor, maka dia akan menginisialisasi nilai awal.
//e.object terbentuk
//sekarang objek dapat digunakan -> akses atribut & method.

        bagi input = new bagi();
        System.out.println("nilai x : " + input.x);
        System.out.println("nilai y : " + input.y);
        System.out.println(input.x + " / " + input.y);
        System.out.println("hasilnya : " + input.hitung());
    }
    
}
