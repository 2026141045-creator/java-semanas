package Actividad02;
import java.util.Scanner;
public class Actividad02x12 {

public class Cohete {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        double v0, a, t, distancia;
        
        System.out.print("Velocidad Inicial? ");
        v0 = teclado.nextDouble();
        System.out.print("Aceleración? ");
        a = teclado.nextDouble();
        System.out.print("Tiempo? ");
        t = teclado.nextDouble();
        
        distancia = v0 * t + (a * t * t) / 2;
        
        System.out.println("Distancia recorrida: " + distancia + " metros");
        
        teclado.close();
    }
}

}
