package Sem06x01;
import java.util.Scanner;
public class Actividad1x02 {

	    // Función leerVector: recibe longitud y devuelve el vector lleno
	    public static int[] leerVector(int longitud) {
	        Scanner teclado = new Scanner(System.in);
	        int[] vec = new int[longitud];
	        for(int i = 0; i < longitud; i++) {
	            System.out.print("¿Número Entero " + i + "? ");
	            vec[i] = teclado.nextInt();
	        }
	        return vec;
	    }

	    // Procedimiento para mostrar vector
	    public static void escribirVector(int[] vec) {
	        System.out.print("[");
	        for(int i = 0; i < vec.length; i++) {
	            if(i > 0) System.out.print(", ");
	            System.out.print(vec[i]);
	        }
	        System.out.println("]");
	    }

	    public static void main(String[] args) {
	        int tam = 10;
	        System.out.println("VECTOR A:");
	        int[] a = leerVector(tam);
	        System.out.println("VECTOR B:");
	        int[] b = leerVector(tam);

	        // Crear vectores suma y producto
	        int[] suma = new int[tam];
	        int[] producto = new int[tam];

	        for(int i = 0; i < tam; i++) {
	            suma[i] = a[i] + b[i];
	            producto[i] = a[i] * b[i];
	        }

	        // Mostrar resultados
	        System.out.print("VECTOR A: "); escribirVector(a);
	        System.out.print("VECTOR B: "); escribirVector(b);
	        System.out.print("VECTOR SUMA: "); escribirVector(suma);
	        System.out.print("VECTOR PRODUCTO: "); escribirVector(producto);
	    }
	}

