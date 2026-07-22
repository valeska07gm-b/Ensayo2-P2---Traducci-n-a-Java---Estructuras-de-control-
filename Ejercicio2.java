/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio2;

import java.util.Scanner;

/**
 *
 * @author ASUS[Malena Valeska Gordillo Montoya ]
 */
public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero1;
        int numero2;

        System.out.print("Ingrese el primer número entero: ");
        numero1 = sc.nextInt();

        System.out.print("Ingrese el segundo número entero: ");
        numero2 = sc.nextInt();

        System.out.println("\n====== RESULTADOS ======");
        System.out.println("Suma: " + (numero1 + numero2));
        System.out.println("Resta: " + (numero1 - numero2));
        System.out.println("Multiplicación: " + (numero1 * numero2));
        System.out.println("División: " + (numero1 / numero2));
        System.out.println("Residuo: " + (numero1 % numero2));
    }
}

    

