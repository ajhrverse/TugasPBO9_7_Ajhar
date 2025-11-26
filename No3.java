package PBO9_pertemuan7;

import java.util.Scanner;

class tanggalLahir {
    public static int convertMonthToNumber(String bulan) {
        switch (bulan.toLowerCase()) {
            case "januari": return 1;
            case "februari": return 2;
            case "maret": return 3;
            case "april": return 4;
            case "mei": return 5;
            case "juni": return 6;
            case "juli": return 7;
            case "agustus": return 8;
            case "september": return 9;
            case "oktober": return 10;
            case "november": return 11;
            case "desember": return 12;
            default: return -1;
        }
    }

    public static int combineDate(int bulan, int tanggal) {
        return bulan * 100 + tanggal;
    }
}

public class No3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bulan (contoh: Januari): ");
        String bulam = input.nextLine(); // nama variabel benar

        System.out.print("Masukkan tanggal lahir: ");
        int tgl = input.nextInt();

        // pemanggilan method harus pakai nama class
        int bln = tanggalLahir.convertMonthToNumber(bulam);

        if (bln == -1) {
            System.out.println("Nama bulan tidak valid!");
        } else {
            int hasilAkhir = tanggalLahir.combineDate(bln, tgl);
            System.out.println("Hasil akhirnya = " + hasilAkhir);
        }

        input.close();
    }
}
