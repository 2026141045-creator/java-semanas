package Activididad04;
import java.util.Scanner;
public class Activididad04x02 {
public static void main( String[ ] args) {
	Scanner  teclado= new Scanner (System.in);
	int xC=1;
	while(xC==1) {
	System.out.print("Ingrese numero entero :");
	int n=teclado.nextInt();
	if (n>0)
		System.out.println("Es positiva");
	else if (n<0)
	    System.out.println("Es negativo");
	else
		System.out.println("Es cero");
	System.out.print("Desea continuar?<1si/2no");
	xC=teclado.nextInt();
}

}
}