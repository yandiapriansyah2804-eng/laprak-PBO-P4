package pertemuan4;

import java.util.Scanner;

public class KasirSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Apakah memiliki kartu member? (y/n): ");
        char member = input.next().toLowerCase().charAt(0);

        System.out.print("Masukkan total belanja (Rp): ");
        double totalBelanja = input.nextDouble();

        System.out.print("Masukkan uang pembayaran (Rp): ");
        double bayar = input.nextDouble();

        double diskon = 0;

        if (member == 'y') {
            if (totalBelanja > 500000) {
                diskon = 50000;
            } else if (totalBelanja > 100000) {
                diskon = 15000;
            }
        } else {
            if (totalBelanja > 100000) {
                diskon = 10000;
            }
        }

        double totalBayar = totalBelanja - diskon;
        double kembalian = bayar - totalBayar;

        System.out.println("\n--- Struk Kasir ---");
        System.out.println("Total Belanja : Rp" + totalBelanja);
        System.out.println("Diskon        : Rp" + diskon);
        System.out.println("Harus Dibayar : Rp" + totalBayar);
        System.out.println("Uang Bayar    : Rp" + bayar);
        System.out.println("Kembalian     : Rp" + kembalian);
    }
}