package Actividad02;
import java.util.Scanner;
public class Actividad02x06 {
	

	public class PorcentajeCurso {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);
	        
	        double chicos, chicas, total, pChicos, pChicas;
	        
	        System.out.print("Número de Chicos? ");
	        chicos = teclado.nextDouble();
	        System.out.print("Número de Chicas? ");
	        chicas = teclado.nextDouble();
	        
	        total = chicos + chicas;
	        pChicos = (chicos / total) * 100;
	        pChicas = (chicas / total) * 100;
	        
	        System.out.println("Porcentaje de Chicos: " + pChicos + "%");
	        System.out.println("Porcentaje de Chicas: " + pChicas + "%");
	        
	        teclado.close();
	    }
	}
}
