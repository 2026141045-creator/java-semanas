package Sem06x01;
import java.util.Scanner;

public class Actividad1x01 {

	public static void main(String[] args) {

		
		    // Procedimiento para leer el vector
		    public static void leerVector(int[] vec) {
		        Scanner teclado = new Scanner(System.in);
		        for(int i = 0; i < vec.length; i++) {
		            System.out.print("¿Número Entero " + i + "? ");
		            vec[i] = teclado.nextInt();
		        }
		    }

		    // Procedimiento para mostrar el vector
		    public static void escribirVector(int[] vec) {
		        System.out.print("VECTOR: [");
		        for(int i = 0; i < vec.length; i++) {
		            if(i > 0) System.out.print(", ");
		            System.out.print(vec[i]);
		        }
		        System.out.println("]");
		    }

		    public static void main(String[] args) {
		        int[] numeros = new int[10];
		        leerVector(numeros);
		        escribirVector(numeros);

		        // Buscar mínimo y su primera posición
		        int min = numeros[0];
		        int posMin = 0;
		        int max = numeros[0];
		        int posMax = 0;

		        for(int i = 1; i < numeros.length; i++) {
		            if(numeros[i] < min) {
		                min = numeros[i];
		                posMin = i;
		            }
		            if(numeros[i] > max) {
		                max = numeros[i];
		                posMax = i;
		            }
		        }

		        System.out.println("Mínimo: " + min);
		        System.out.println("Primera Posición del Mínimo: " + posMin);
		        System.out.println("Máximo: " + max);
		        System.out.println("Primera Posición del Máximo: " + posMax);
		    }
		}

	
