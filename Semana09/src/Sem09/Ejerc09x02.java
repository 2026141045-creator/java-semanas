
package Sem09;
import java.util.HashSet;
import java.util.Set;
public class Ejerc09x02 {
	public static void main(String[] args) {
		        Set<Integer> numerosUnicos = new HashSet<>(); 
		        numerosUnicos.add(10);
		        numerosUnicos.add(25);
		        numerosUnicos.add(10); 
		        numerosUnicos.add(7);
		        numerosUnicos.add(42);
		        numerosUnicos.add(10);
		        numerosUnicos.add(25);
		        numerosUnicos.add(10);
		        
		        System.out.println("¿Contiene al 10?: " + numerosUnicos.contains(10)); 
		      
		        System.out.println("Números registrados: " + numerosUnicos);   
			}
	}