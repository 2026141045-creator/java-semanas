package Semana10;

public class Sem10x1 {
	
	public static int busquedaLineal(int[] xVector, int origen) {
		for(int i=0;i<xVector.length; i++) {
			if(xVector[i]==origen)
				return i;
		}
		return -1;
	}
	public static void main(String[] args) {
		int[] xA= {8,-5,3,7,4,1,9};
		int x;
		x=busquedaLineal(xA,9);
		if(x!=-1)
			System.out.println("Encontrado en xA["+x+"]");
		else
			System.out.println("No encontrado");
					
	}
}