/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklno3;
import java.util.Scanner;
public class UKLno3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan: ");
        int n = input.nextInt();
        long faktorial = 1;
        System.out.print("\n" + n + "!=");

        for (int i = 1 ; i <= n; i++) {
            System.out.print(i);
            if (i < n) {
                System.out.print("x");
            } 
            faktorial *= i;
        }
        System.out.println("");
        System.out.println("Faktorial dari " + n + " adalah: " + faktorial);
    }
}
