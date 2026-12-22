package Actividad02;
import java.util.Scanner;
public class Actividad03x01 {
   public static void main(String[]args) {
	Scanner teclado= new Scanner(System.in);
	double dolar, uc,soles;
	System.out.print("Ingrese la cantidad en dolares ");
	dolar=teclado.nextDouble();
	System.out.print("Ingrese la unidad cambiaria ");
	uc=teclado.nextDouble();
	soles=dolar*uc;
	System.out.printf("Ingrese la cantidad en soles es %.2f ", soles);
}
}
