package Semana8;

	import java.util.ArrayDeque;
	import java.util.Scanner;

	class Persona {
	    String nombre;
	    int monto;
	    
	    public Persona(String n, int m) {
	        nombre = n;
	        monto = m;
	    }
	}

	public class ColaBanco {
	    public static void main(String[] args) {
	        ArrayDeque<Persona> cola = new ArrayDeque<>();
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.println("=== BANCO DE LA NACIÓN ===");
	        System.out.println("Ingrese: nombre monto (escriba SALIR para terminar)");
	        
	        while (true) {
	            System.out.print("→ ");
	            String nombre = sc.next();
	            if (nombre.equalsIgnoreCase("SALIR")) break;
	            int monto = sc.nextInt();
	            cola.add(new Persona(nombre, monto));
	        }
	        
	        System.out.println("\n=== Atención en orden ===");
	        while (!cola.isEmpty()) {
	            Persona p = cola.poll();
	            System.out.println(p.nombre + " " + p.monto);
	        }
	        sc.close();
	    }
	}
	

