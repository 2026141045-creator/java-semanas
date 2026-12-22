package Sem4;

public class Semana4x1 {

	public static void main(String[] args) {
		System.out.println("Ejemplo de Vectores");
		int[] xVector=new int [5];
		xVector[0] =8;
		xVector[1] =23;
		xVector[2] =37;
		xVector[3] =95;
		xVector[4] =201;
		   int[] yVector = new int[] {2, 3, 42, 12, 7};
	        System.out.println("Elemento de xvector: " + xVector[1]);
	        System.out.println("Elemento de yvector: " + yVector[2]);
	        System.out.println("Elemento de yvector: ");
	        for(int i=0;i<5;i++){
	        	System.out.println("   "+xVector[i]+ "   ");
	        }
	        System.out.println("Elemento de yvector: ");
	        for(int i=0;i<5;i++){
	        	System.out.println("   "+yVector[i]+ "   ");
	        }
	}
}