package Actividad02;
import java.util.Scanner;
public class Actividad02x04 {
	

	public class OperacionesReales {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);
	        
	        double a, b, suma, resta, mult, div;
	        
	        System.out.print("Número Real A? ");
	        a = teclado.nextDouble();
	        System.out.print("Número Real B? ");
	        b = teclado.nextDouble();
	        
	        suma = a + b;
	        resta = a - b;
	        mult = a * b;
	        div = a / b;
	        
	        System.out.println(a + " + " + b + " = " + suma);
	        System.out.println(a + " - " + b + " = " + resta);
	        System.out.println(a + " * " + b + " = " + mult);
	        System.out.println(a + " / " + b + " = " + div);
	        
	        teclado.close();
	    }
	}
}
