package Actividad02;
import java.util.Scanner;
public class Actividad02x08 {

public class Circulo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        double radio, perim, area;
        final double PI = 3.14159265359;
        
        System.out.print("Radio del Círculo? ");
        radio = teclado.nextDouble();
        
        perim = 2 * PI * radio;
        area = PI * radio * radio;
        
        System.out.println("Perímetro: " + perim + " metros");
        System.out.println("Área: " + area + " m²");
        
        teclado.close();
    }
}

}
