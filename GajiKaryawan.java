package pertemuan4;

import java.util.Scanner;

public class GajiKaryawan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("NIK              : ");
        String nik = input.nextLine();
        System.out.print("Nama             : ");
        String nama = input.nextLine();
        System.out.print("Kode Golongan    : ");
        int gol = input.nextInt();
        input.nextLine();
        System.out.print("Status Pernikahan: ");
        String status = input.nextLine();
        System.out.print("Jumlah Anak      : ");
        int jumlahAnak = input.nextInt();

        double gajiPokok = 0;
        switch (gol) {
            case 1:
                gajiPokok = 1200000;
                break;
            case 2:
                gajiPokok = 1500000;
                break;
            case 3:
                gajiPokok = 1750000;
                break;
            case 4:
                gajiPokok = 2000000;
                break;
            default:
                System.out.println("Kode golongan tidak valid!");
                return;
        }

        double tunjanganPasangan = (gol == 1 || gol == 4) ? 0.10 * gajiPokok : 0;
        double tunjanganAnak = (gol == 4 && jumlahAnak > 0) ? (0.05 * gajiPokok) * jumlahAnak : 0;
        double tunjangan = tunjanganPasangan + tunjanganAnak;
        double gajiBersih = gajiPokok + tunjangan;

        System.out.println("\n--- Rincian Gaji ---");
        System.out.println("NIK                : " + nik);
        System.out.println("Nama               : " + nama);
        System.out.println("Status             : " + status);
        System.out.println("Gaji Pokok         : Rp" + gajiPokok);
        System.out.println("Tunjangan Pasangan : Rp" + tunjanganPasangan);
        System.out.println("Tunjangan Anak     : Rp" + tunjanganAnak);
        System.out.println("Total Tunjangan    : Rp" + tunjangan);
        System.out.println("Gaji Bersih        : Rp" + gajiBersih);
    }
}