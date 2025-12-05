/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklno5;

/**
 *
 * @author albih
 */
public class UKLno5 {

    public static void main(String[] args) {
 int[] array = {1, 2, 2, 3, 3, 3, 4};

        System.out.println("-- Frekuensi Setiap Elemen --");

        // array untuk menandai elemen yang sudah dihitung
        boolean[] sudahDihitung = new boolean[array.length];

        for (int i = 0; i < array.length; i++) {

            // jika sudah dihitung, skip
            if (sudahDihitung[i]) {
                continue;
            }

            int count = 1; // minimal muncul 1 kali

            // cek elemen setelahnya
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    count++;
                    sudahDihitung[j] = true; // tandai sudah dihitung
                }
            }

            System.out.println(array[i] + " muncul " + count + " kali");
    }
}
}
