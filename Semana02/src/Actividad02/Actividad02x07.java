package Actividad02;
import java.util.Scanner;
public class Actividad02x07 {

public class Rectangulo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        double base, altura, perim, area;
        
        System.out.print("Base del Rectángulo? ");
        base = teclado.nextDouble();
        System.out.print("Altura del Rectángulo? ");
        altura = teclado.nextDouble();
        
        perim = 2 * base + 2 * altura;
        area = base * altura;
        
        System.out.println("Perímetro: " + perim + " metros");
        System.out.println("Área: " + area + " m²");
        
        teclado.close();
    }
}

}
