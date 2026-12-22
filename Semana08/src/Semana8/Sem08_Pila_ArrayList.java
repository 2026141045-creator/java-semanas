package Semana8;
import java.util.ArrayList;
import java.util.Scanner;

public class Sem08_Pila_ArrayList {

	public static void menu() {
		System.out.println("Menu de Opciones PILAS");
		System.out.println("==== == ======== =====");
		System.out.println("1. Agregar elemento a la Pila");
		System.out.println("2. Eliminar elemento de la Pila");
		System.out.println("3. Mostrar Elemento de la Pila");
		System.out.println("4. Mostrar Toda la Pila");		
		System.out.println("5. Salir");		
		System.out.print("Elija opcion <1-5> ");		
	}
	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		ArrayList<Integer> xPila=new ArrayList<>();
		int opc,xelem;
		do {
			menu();
			opc=teclado.nextInt();
			switch(opc) {
			case 1:
				System.out.println("Ingrese elemento ");
				xelem=teclado.nextInt();
				xPila.add(xelem);
				System.out.println(xPila);
				break;
			case 2:
				if (xPila.isEmpty()) {
				    System.out.println("La pila está vacía, no se puede eliminar.");
				} else {
				    xPila.remove(xPila.size() - 1);
				}
				System.out.println(xPila.get(xPila.size() - 1));
				break;
			case 3:
			    if (!xPila.isEmpty()) {
			        System.out.println(xPila.get(xPila.size() - 1));
			    } else {
			        System.out.println("La pila está vacía");
			    }
			    break;
			case 4:
				System.out.println(xPila);
				break;
			default:
				System.out.println(xPila);
				System.out.println("Opción no permitida ");
			}
		}while (opc!=5);
	}
}

