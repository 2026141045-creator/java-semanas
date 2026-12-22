package Sem4;

public class Ejercicio4x2 {
	
	    public static boolean divideA(int a, int b) {
	        if (a == 0) {
	            return false;
	        }
	        return b % a == 0;
	    }

	    public static void main(String[] args) {
	        System.out.println("=== EJERCICIO 2 ===");
	        System.out.println("¿3 divide a 12? " + divideA(3, 12));
	        System.out.println("¿5 divide a 23? " + divideA(5, 23));
	        System.out.println("¿0 divide a 7? " + divideA(0, 7));
	    }
	}

