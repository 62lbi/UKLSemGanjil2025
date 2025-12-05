/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.uklno2;
import java.util.Scanner;
public class UKLno2 {

    public static void main(String[] args) {
        Scanner masukan = new Scanner(System.in);
        System.out.print("masukan angka..");
        int angka = masukan.nextInt();
        for (int a = angka; a >= 1; a--) {
            if (a == 1) {
                System.out.println(a + ". Saya senang");
            } else if (a % 3 == 2) {
                System.out.println(a + ". Saya anak moklet");
            } else if (a % 3 == 1) {
                System.out.println(a +". Saya anak wikusama");
            } else if (a % 3 == 0) {
                System.out.println(a +". Saya angkatan 33");}  
        }
    }
}
