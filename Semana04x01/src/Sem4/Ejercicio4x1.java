package Sem4;

public class Ejercicio4x1 {

		    public static char verificarSigno(int numero) {
		        if (numero > 0) {
		            return 'P';
		        } else {
		            return 'N';
		        }
		    }

		    public static void main(String[] args) {
		        System.out.println("=== EJERCICIO 1 ===");
		        System.out.println(" 8 → " + verificarSigno(8));
		        System.out.println(" 0 → " + verificarSigno(0));
		        System.out.println("-5 → " + verificarSigno(-5));
		    }
		}

	