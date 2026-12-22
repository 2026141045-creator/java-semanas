package Ejercicio01;

public class Ejemplo01{
	public static void main(String [] args) {
		int n1 , n2;
		boolean may, men, igu;
		n1=15;
		n2= 38;
		may=n1>n2;
		men=n1<n2;
		igu=n1==n2;
		
		System.out.println("Comparamos "+n1+" y "+n2);
		System.out.println(n1+" es mayor que "+n2+" eso es "+may);
		System.out.println(n1+" es menor que "+n2+" eso es "+men);
		System.out.println(n1+" es igual que "+n2+" eso es "+igu);
		
		
	}
}