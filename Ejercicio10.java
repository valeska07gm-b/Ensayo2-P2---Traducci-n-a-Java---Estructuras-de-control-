/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio10;

import java.util.Scanner;

/**
 *
 * @author ASUS [Malena Valeska Gordillo Montoya ]
 */
public class Ejercicio10 {

    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in); 
        int numero;
        int suma = 0;
        double promedio;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese el número " + i + ": ");
            numero = sc.nextInt();

            suma = suma + numero;
        }

        promedio = (double) suma / 10;

        System.out.println("\nSuma: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}
