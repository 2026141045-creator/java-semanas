package Actividad02;
import java.util.Scanner;
public class Actividad02x09 {

public class Cubo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        double lado, area, volumen;
        
        System.out.print("Lado del Cubo? ");
        lado = teclado.nextDouble();
        
        area = 6 * lado * lado;
        volumen = lado * lado * lado;
        
        System.out.println("Área: " + area + " m²");
        System.out.println("Volumen: " + volumen + " m³");
        
        teclado.close();
    }
}

}
