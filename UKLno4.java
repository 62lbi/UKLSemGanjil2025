/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.uklno4;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

public class UKLno4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int angkaBenar = rand.nextInt(100) + 1;
        ArrayList<Integer> daftarTebakan = new ArrayList<>();
        int tebakan = 0;

        System.out.println("---number guess game---");
        System.out.print("how many tries?");
        int tries = input.nextInt();
        for (int i = 0; tries > i; i++) {
            System.out.print("guess?");
            tebakan = input.nextInt();

            daftarTebakan.add(tebakan);

            if (tebakan < angkaBenar) {
                System.out.println("Jawaban terlalu rendah");
            } else if (tebakan > angkaBenar) {
                System.out.println("Jawaban terlalu tinggi");
            } else {
                System.out.println("Jawaban anda benar");
            }
        }

    }
}
