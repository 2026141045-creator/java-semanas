package Activididad02;
import java.util.Scanner;
public class Actividad02x01 {
           public static void main(String[]args) {
        	   
        	           Scanner teclado = new Scanner(System.in);
        	           
        	           int a, b, c;
        	           
        	           System.out.print("Número Entero A? ");
        	           a = teclado.nextInt();
        	           System.out.print("Número Entero B? ");
        	           b = teclado.nextInt();
        	           System.out.print("Número Entero C? ");
        	           c = teclado.nextInt();
        	           
        	           System.out.println(a + " " + b + " " + c);
        	           
        	           teclado.close();
        	       }
        	   
}
