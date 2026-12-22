package Sem4;

public class Ejercicio4x3 {
	    public static double celsiusAFahrenheit(double c) {
	        return (9.0 / 5) * c + 32;
	    }

	    public static void main(String[] args) {
	        System.out.println("=== EJERCICIO 3 ===");
	        System.out.println("0°C  → " + celsiusAFahrenheit(0) + " °F");
	        System.out.println("20°C → " + celsiusAFahrenheit(20) + " °F");
	        System.out.println("100°C → " + celsiusAFahrenheit(100) + " °F");
	    }
	}