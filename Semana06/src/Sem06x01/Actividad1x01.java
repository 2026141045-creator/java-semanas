
package Sem06x01;

import java.util.Scanner;

public class Actividad1x01 {

    // Procedimiento para leer el vector
    public static void leerVector(int[] vec) {
        Scanner teclado = new Scanner(System.in);

        for (int i = 0; i < vec.length; i++) {
            System.out.print("¿Número Entero " + i + "? ");
            vec[i] = teclado.nextInt();
        }
    }

    // Procedimiento para mostrar el vector
    public static void escribirVector(int[] vec) {
        System.out.print("VECTOR: [");

        for (int i = 0; i < vec.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(vec[i]);
        }

        System.out.println("]");
    }

    // Buscar mínimo, máximo y sus primeras posiciones
    public static int[] buscarMinMax(int[] numeros) {

        if (numeros.length == 0) {
            throw new IllegalArgumentException("El vector no puede estar vacío");
        }

        int min = numeros[0];
        int posMin = 0;
        int max = numeros[0];
        int posMax = 0;

        for (int i = 1; i < numeros.length; i++) {

            if (numeros[i] < min) {
                min = numeros[i];
                posMin = i;
            }

            if (numeros[i] > max) {
                max = numeros[i];
                posMax = i;
            }
        }

        return new int[] {min, posMin, max, posMax};
    }

    // Método principal
    public static void main(String[] args) {

        int[] numeros = new int[10];

        leerVector(numeros);
        escribirVector(numeros);

        int[] resultado = buscarMinMax(numeros);

        System.out.println("Mínimo: " + resultado[0]);
        System.out.println("Primera Posición del Mínimo: " + resultado[1]);
        System.out.println("Máximo: " + resultado[2]);
        System.out.println("Primera Posición del Máximo: " + resultado[3]);
    }
}
