/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklno7;
import java.util.Scanner;
public class UKLno7 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah paket photobooth: ");
        int jumlahPaket = input.nextInt();
        input.nextLine(); // buang newline

        // Array untuk menyimpan data
        String[] nama = new String[jumlahPaket];
        double[] biayaProduksi = new double[jumlahPaket];
        double[] hargaJual = new double[jumlahPaket];
        int[] jumlahEvent = new int[jumlahPaket];

        double[] totalBiaya = new double[jumlahPaket];
        double[] totalPendapatan = new double[jumlahPaket];
        double[] labaRugi = new double[jumlahPaket];

        double totalKeseluruhan = 0;
        double labaTertinggi = Double.NEGATIVE_INFINITY;
        String paketLabaTertinggi = "";

        // ==============================
        // Input data per paket
        // ==============================
        for (int i = 0; i < jumlahPaket; i++) {
            System.out.println("\nPaket ke-" + (i + 1));

            System.out.print("Nama paket: ");
            nama[i] = input.nextLine();

            System.out.print("Biaya produksi per event: ");
            biayaProduksi[i] = input.nextDouble();

            System.out.print("Harga jual per event: ");
            hargaJual[i] = input.nextDouble();

            System.out.print("Jumlah event terjual: ");
            jumlahEvent[i] = input.nextInt();
            input.nextLine(); // buang newline

            // Perhitungan
            totalBiaya[i] = biayaProduksi[i] * jumlahEvent[i];
            totalPendapatan[i] = hargaJual[i] * jumlahEvent[i];
            labaRugi[i] = totalPendapatan[i] - totalBiaya[i];

            totalKeseluruhan += labaRugi[i];

            // cari laba tertinggi
            if (labaRugi[i] > labaTertinggi) {
                labaTertinggi = labaRugi[i];
                paketLabaTertinggi = nama[i];
            }
        }

        // ==============================
        // Output tabel
        // ==============================
        System.out.println("\n---------------------------------------------------------------------------");
        System.out.println("Nama Paket | Total Biaya | Total Pendapatan | Laba/Rugi | Status");
        System.out.println("---------------------------------------------------------------------------");

        for (int i = 0; i < jumlahPaket; i++) {
            String status;
            if (labaRugi[i] > 0) status = "Laba";
            else if (labaRugi[i] < 0) status = "Rugi";
            else status = "Impas";

            System.out.printf("%s | Rp%.0f | Rp%.0f | Rp%.0f | %s\n",
                    nama[i], totalBiaya[i], totalPendapatan[i], labaRugi[i], status);
        }

        System.out.println("---------------------------------------------------------------------------");
        System.out.printf("Total Laba/Rugi Keseluruhan: Rp%.0f\n", totalKeseluruhan);
        System.out.printf("Paket dengan Laba Tertinggi: %s (Rp%.0f)\n",
                paketLabaTertinggi, labaTertinggi);
    }
}
    

