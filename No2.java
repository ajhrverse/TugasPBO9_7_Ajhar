
package PBO9_pertemuan7;
class persegi{
    double panjang;
    double lebar;
    double hasil;
    public persegi(){
        panjang = 3;
        lebar = 2;
        
    }
    public double hitung(){
        hasil = 2* (panjang + lebar);
        return hasil;
    }
}
public class No2 {
    public static void main(String[] args) {
        persegi input = new persegi();
        System.out.println("keliling persegi panjng");
        System.out.println("nilai panjang : " + input.panjang);
        System.out.println("nilai lebar : " + input.lebar);
        System.out.println("rumus");
        System.out.println("2 x " + "(" + input.panjang + " + " + input.lebar + ")");
        System.out.println("hasilnya : " + input.hitung());
    }
}
