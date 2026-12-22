package Actividad02;
import java.util.Scanner;
public class Actividad02x10 {

public class Cilindro {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        double radio, altura, area, volumen;
        final double PI = 3.14159265359;
        
        System.out.print("Radio del Cilindro? ");
        radio = teclado.nextDouble();
        System.out.print("Altura del Cilindro? ");
        altura = teclado.nextDouble();
        
        area = 2 * PI * radio * (altura + radio);
        volumen = PI * radio * radio * altura;
        
        System.out.println("Área: " + area + " m²");
        System.out.println("Volumen: " + volumen + " m³");
        
        teclado.close();
    }
}

}
