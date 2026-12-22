
package Semana10;
import java.util.ArrayList;
public class sem10x2 {

		    public static ArrayList<Integer> busquedaLineal(int[] xVector, int origen) {
		        ArrayList<Integer> listaIndices = new ArrayList<>();
		        for(int i=0; i < xVector.length; i++) {
		            if(xVector[i]==origen) {
		                listaIndices.add(i); 
		            }
		        }
		        return listaIndices;
		    }

		    public static void main(String[] args) {
		        int[] xA = {8,-5,8,3,8,7,4,8,1,8,9,8};
		        int x = 8; 

		        ArrayList<Integer> resultado = busquedaLineal(xA,x);

		        if(resultado.isEmpty()) {
		            System.out.println("No encontrado");
		        } else {
		            System.out.print("Encontrado en los indices: ");
		            System.out.println(resultado);
		        }
		    }
		}
	