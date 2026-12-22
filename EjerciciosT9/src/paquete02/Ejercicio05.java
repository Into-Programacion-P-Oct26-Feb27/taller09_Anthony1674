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
public class Ejercicio05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        double[] ventas = new double[5];

        String[] dias = {"Lunes", "Martes", "Miércoles",
            "Jueves", "Viernes"};

        // Ingresar las ventas
        for (int i = 0; i < ventas.length; i++) {

            System.out.printf("Ingrese las ventas del dia %s: ",
                    dias[i]);

            ventas[i] = entrada.nextDouble();

        }

        // Presentar el reporte
        System.out.println("\nREPORTE DE VENTAS");

        for (int i = 0; i < ventas.length; i++) {

            System.out.printf("- %s $%.2f\n",
                    dias[i], ventas[i]);

        }

    }

}

    


