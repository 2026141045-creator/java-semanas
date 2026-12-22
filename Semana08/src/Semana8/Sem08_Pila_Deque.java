package Semana8;
import java.util.ArrayDeque;
import java.util.Deque;
public class Sem08_Pila_Deque {
	public static void main(String[] args) {
		Deque<Integer> xPila=new ArrayDeque<>();
		xPila.push(1);
		xPila.push(2);
		xPila.push(3);
		xPila.push(4);
		System.out.println(xPila);
		xPila.pop();
		System.out.println(xPila);
		xPila.pop();
		System.out.println(xPila);
	}
}
