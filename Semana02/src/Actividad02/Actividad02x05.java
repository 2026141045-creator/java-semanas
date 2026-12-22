package Actividad02;
import java.util.Scanner;
public class Actividad02x05 {
	

	public class DecimalesDistintos {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);
	        
	        double a, b;
	        
	        System.out.print("Número Real A? ");
	        a = teclado.nextDouble();
	        System.out.print("Número Real B? ");
	        b = teclado.nextDouble();
	        
	        System.out.println("CON 2 DECIMALES:");
	        System.out.printf("A=%.2f%n", a);
	        System.out.printf("B=%.2f%n", b);
	        
	        System.out.println("CON 1 DECIMAL:");
	        System.out.printf("A=%.1f%n", a);
	        System.out.printf("B=%.1f%n", b);
	        
	        System.out.println("SIN DECIMALES:");
	        System.out.printf("A=%.0f%n", a);
	        System.out.printf("B=%.0f%n", b);
	        
	        teclado.close();
	    }
	}

}
