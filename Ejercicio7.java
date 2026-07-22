/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio7;

import java.util.Scanner;


/**
 *
 * @author ASUS[Malena Valeska Gordillo Montoya ]
 */
public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        int cantidad = 0;
        int suma = 0;

        do {

            System.out.print("Ingrese un número positivo: ");
            numero = sc.nextInt();

            if (numero >= 0) {
                cantidad++;
                suma = suma + numero;
            }

        } while (numero >= 0);

        System.out.println("\nCantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);

    }
}
