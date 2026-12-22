package Actividad02;
import java.util.Scanner;
public class Actividad02x03 {
	

	public class Intercambiar {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);
	        
	        int a, b, temp;
	        
	        System.out.print("Número Entero A? ");
	        a = teclado.nextInt();
	        System.out.print("Número Entero B? ");
	        b = teclado.nextInt();
	        
	        System.out.println("ANTES DEL INTERCAMBIO: A=" + a + " y B=" + b);
	        
	        temp = a;
	        a = b;
	        b = temp;
	        
	        System.out.println("DESPUÉS DEL INTERCAMBIO: A=" + a + " y B=" + b);
	        
	        teclado.close();
	    }
	}
}
