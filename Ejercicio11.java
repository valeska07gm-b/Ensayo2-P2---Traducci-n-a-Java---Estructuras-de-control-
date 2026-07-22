/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio11;

import java.util.Scanner;

/**
 *
 * @author ASUS [Malena Valeska Gordillo Montoya ]
 */
public class Ejercicio11 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System .in ); 
        int numero;
        int mayor = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese el número " + i + ": ");
            numero = sc.nextInt();

            if (numero > mayor) {
                mayor = numero;
            }

            if (numero < menor) {
                menor = numero;
            }

        }

        System.out.println("\nNúmero mayor: " + mayor);
        System.out.println("Número menor: " + menor);
    }
}

