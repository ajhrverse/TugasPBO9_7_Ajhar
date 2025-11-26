
package PBO9_pertemuan7;
import java.util.Scanner;
class faktorial{
    int n;
    int faktorial(int n){
        if(n==0){
            return 1;
        }else{
            return n * faktorial(n-1);
        }
    }
}
public class No5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan angka faktorial : ");
        int angka = input.nextInt();
        faktorial fk = new faktorial();
        System.out.println("faktorial "+ angka + " adalah : " + fk.faktorial(angka));
        
    }
}
