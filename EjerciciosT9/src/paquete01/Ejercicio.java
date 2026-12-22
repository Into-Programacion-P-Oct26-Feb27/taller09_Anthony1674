/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Locale;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int cantidad;
        int contador = 0;

        String marca;

        System.out.print("Ingrese la cantidad de marcas que desea registrar: ");
        cantidad = entrada.nextInt();
        entrada.nextLine();
        
        String[] marcas = new String[cantidad];

        while (contador < cantidad) {
            System.out.print("Ingrese el nombre de la marca: ");
            marca = entrada.nextLine();
            marca = marca.toUpperCase();
           
            if (marca.toUpperCase().charAt(0) == 'A' || marca.toUpperCase().charAt(0) == 'B'
                    || marca.toUpperCase().charAt(0) == 'C') {
                System.out.println("Marca no permitida, ingrese otra marca.");
            } else {
                marcas[contador] = marca;
               contador = contador + 1;
            }
        }
     
        System.out.println("\nLISTADO DE MARCAS REGISTRADAS");

        for (int i = 0; i < cantidad; i++) {
            System.out.println((i + 1) + ". " + marcas[i]);
        }
    }
}




