/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author reroes
 */
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String[] productos = {"Café tradicional",
            "Café francés", "Café alemán"};

        double[] precios = {1.5, 2.1, 2.3};

        int opcion;
        int tazas;

        double subtotal;
        double total = 0;

        String cadena = "El usuario ha comprado:\n";
        String respuesta;

        do {

            System.out.println("\nMENU DE CAFES");
            System.out.println("1. Café tradicional");
            System.out.println("2. Café francés");
            System.out.println("3. Café alemán");

            System.out.println("Seleccione un producto:");
            opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= 3) {

                System.out.println("Ingrese el numero de tazas:");
                tazas = entrada.nextInt();

                subtotal = tazas * precios[opcion - 1];

                cadena = String.format("%s\n%s (%d t), valor a cancelar $%.2f",
                        cadena, productos[opcion - 1], tazas, subtotal);

                total = total + subtotal;

            } else {

                System.out.println("Opcion incorrecta");

            }

            System.out.println("\nDesea realizar otra compra? (Si/No)");
            entrada.nextLine();
            respuesta = entrada.nextLine();

        } while (respuesta.equalsIgnoreCase("Si"));

        cadena = String.format("%s\n\nTotal a pagar: $%.2f",
                cadena, total);

        System.out.printf("%s\n", cadena);

    }

}


