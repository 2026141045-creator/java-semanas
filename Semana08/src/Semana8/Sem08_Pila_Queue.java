package Semana8;
import java.util.LinkedList;
import java.util.Queue;
public class Sem08_Pila_Queue {
	
		public static void main(String[] args) {
			Queue<Integer> xCola=new LinkedList<>();
			xCola.offer(1);
			xCola.offer(2);
			xCola.offer(3);
			xCola.offer(4);
			System.out.println(xCola);
			xCola.poll();
			System.out.println(xCola);
			xCola.poll();
			System.out.println(xCola);
		}
	}

