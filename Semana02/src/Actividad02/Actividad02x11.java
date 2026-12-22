package Actividad02;
import java.util.Scanner;
public class Actividad02x11 {

public class Esfera {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        double radio, area, volumen;
        final double PI = 3.14159265359;
        
        System.out.print("Radio de la Esfera? ");
        radio = teclado.nextDouble();
        
        area = 4 * PI * radio * radio;
        volumen = (4.0/3) * PI * radio * radio * radio;
        
        System.out.println("Área: " + area + " m²");
        System.out.println("Volumen: " + volumen + " m³");
        
        teclado.close();
    }
}

}
