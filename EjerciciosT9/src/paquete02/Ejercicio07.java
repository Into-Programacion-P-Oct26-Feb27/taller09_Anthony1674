/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double[] numeros = new double[10];

        double suma = 0;
        double promedio;
        double diferencia;

        // Ingresar los 10 numeros
        for (int i = 0; i < numeros.length; i++) {

            System.out.println("Ingrese un numero:");
            numeros[i] = entrada.nextDouble();

            suma = suma + numeros[i];
        }

        // Calcular el promedio
        promedio = suma / numeros.length;

        // Presentar los numeros y sus diferencias
        System.out.printf("Promedio numerico: %.2f\n", promedio);

        for (int i = 0; i < numeros.length; i++) {

            diferencia = numeros[i] - promedio;

            System.out.printf("Numero: %.2f - Diferencia: %.2f\n",
                    numeros[i], diferencia);
        }

    }
}