package Semana8;
import java.util.ArrayDeque;
import java.util.Scanner;

	class Estudiante {
	    String nombre;
	    int nota;
	    
	    public Estudiante(String n, int not) {
	        nombre = n;
	        nota = not;
	    }
	}

	public class PilaTrabajos {
	    public static void main(String[] args) {
	        ArrayDeque<Estudiante> pila = new ArrayDeque<>();
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.println("=== PILA DE TRABAJOS ===");
	        System.out.println("Ingrese: nombre nota (escriba FIN para terminar)");
	        
	        while (true) {
	            System.out.print("→ ");
	            String nombre = sc.next();
	            if (nombre.equalsIgnoreCase("FIN")) break;
	            int nota = sc.nextInt();
	            pila.push(new Estudiante(nombre, nota)); // apilar
	        }
	        
	        System.out.println("\n=== Entrega en orden (último en entrar, primero en salir) ===");
	        while (!pila.isEmpty()) {
	            Estudiante e = pila.pop(); // desapilar
	            System.out.println(e.nombre + " " + e.nota);
	        }
	        sc.close();
	    }
	}

