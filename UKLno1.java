/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.uklno1;

import java.util.Scanner;

public class UKLno1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("silahkan masukan angkanya");
        int masukan = input.nextInt();
        int a = 1, b = 2; //fibonacci counter
        int ganjil = 0, genap = 0; //ganjil genap counter

        System.out.println("--deretan fibonacci--");
        for (int i = 1; i <= masukan; i++) {
            System.out.print(a + " ");
            if (a % 2 == 0) {
                genap++;
            } else { //(a % 2 == 1)//
                ganjil++;
            }
            int next = a + b;
            a = b;
            b = next;

        }
        //output
        System.out.println("");
        System.out.println("jumlah genap " + genap);
        System.out.println("jumlah ganjil " + ganjil);
    }
}
