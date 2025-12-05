/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.uklno6;

import java.util.Scanner;

public class UKLno6 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("-- Penghitung total tagihan listrik bulanan --");
        //spasi//
        System.out.print("Silahkan ketik nama anda.. ");
        String username = input.nextLine();
        System.out.println("Silahkan pilih golongan listrik anda.. ");
        System.out.println("Golongan A (Rp 1.200 per kWh) -- Golongan B (Rp 1.500 per kWh) -- Golongan C (Rp 1.800 per kWh)");
        System.out.print("");
        String golongan = input.nextLine();
        System.out.println("Silahkan input total penggunaan kWh");
        System.out.print("");
        int kWh = input.nextInt();
        int tarif = 0;
        switch (golongan) {
            case "A":
                tarif = 1200;
                break;
            case "B":
                tarif = 1500;
                break;
            case "C":
                tarif = 1800;
                break;
            default:
                System.out.println("tidak invalid");
                return;
        }
        int total = kWh * tarif;
        if (kWh > 500) {
            total += total * 0.10;
        }
        //output
        System.out.println("===result===");
        System.out.println("Nama: " + username);
        System.out.println("Golongan listrik: " + golongan);
        System.out.println("Pemakaian Listrik: " + kWh);
        System.out.println("Tarif per kWh: " + "Rp" + tarif);
        System.out.println("Total tagihan: " + "Rp" + total);

    }

}
