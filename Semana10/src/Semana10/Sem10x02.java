package Semana10;
import java.util.Arrays;
import java.util.ArrayList;
public class Sem10x02 {
		public static ArrayList<Integer> busqBinariaTodos(int[] xVector, int origen) {
			ArrayList<Integer> listaIndices = new ArrayList<>();
	        int bajo = 0;
	        int alto = xVector.length - 1;
	        int posicionEncontrada = -1;
	        
	        while (bajo <= alto) {
	            int medio = (bajo + alto) / 2;
	            if (xVector[medio] == origen) {
	            	posicionEncontrada = medio;
	                break;
	            } else if (xVector[medio] < origen) {
	                bajo = medio + 1;
	            } else {
	                alto = medio - 1;
	            }
	        }
	        
	        if(posicionEncontrada == -1) {
	        	return listaIndices;
	        }
	        
	        int i = posicionEncontrada;
	    	while(i >= 0 && xVector[i] == origen) {
	    		listaIndices.add(i);
	    		i--;
	    	}
	    	
	    	i = posicionEncontrada + 1;
	    	while(i < xVector.length && xVector[i] == origen) {
	    		listaIndices.add(i);
	    		i++;
	    	}
	    	
	    	return listaIndices;
		}

	    public static void main(String[] args) {
	    	int[] xA= {-5,-1,2,3,3,3,3,3,7,8,9,14};
	        System.out.println(Arrays.toString(xA));
	        int valorBuscar = 3;
	        
	        ArrayList<Integer> resultado = busqBinariaTodos(xA, valorBuscar);
	        
	        if(resultado.isEmpty()) {
	        	System.out.println("No encontrado");
	        } else {
	        	
	        	for(int j = resultado.size()-1 ; j >=0 ; j--) {
	        		int indice = resultado.get(j);
	        		System.out.println("Encontrado en xA[" + indice + "]");
	        	}
	        }
	    }
	}