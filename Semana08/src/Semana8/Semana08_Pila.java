package Semana8;
import java.util.Scanner;
import java.util.ArrayList;
public class Semana08_Pila {
	public static void main(String[] args) {
		Scanner teclado=new Scanner (System.in);
		ArrayList<Integer> xPila=new ArrayList<>()	;
		xPila.add(1);
		xPila.add(2);
		xPila.add(3);
		xPila.add(4);
		System.out.println(xPila);
		xPila.removeLast();
		System.out.println(xPila);
		xPila.removeLast();
		System.out.println(xPila);
	}
				}

