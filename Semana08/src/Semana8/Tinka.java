package Semana8;
import java.util.ArrayDeque;
import java.util.Random;

public class Tinka {
	
	    public static void main(String[] args) {
	        ArrayDeque<Integer> bolas = new ArrayDeque<>();
	        Random random = new Random();
	        
	        // Cargar 6 números aleatorios del 1 al 41
	        System.out.println("=== TINKA: Números sorteados ===");
	        for (int i = 0; i < 6; i++) {
	            int numero = random.nextInt(41) + 1;
	            bolas.add(numero); // encolar
	        }
	        
	        // Mostrar los resultados
	        System.out.print("Números: ");
	        while (!bolas.isEmpty()) {
	            System.out.print(bolas.poll() + " "); // desencolar
	        }
	    }
	}

