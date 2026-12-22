package Semana11;

public class OrdBurbuja {
	public static void burbuja(int []xVector) {
		int n= xVector.length;
		int i , j;
		for(i=0;i <n-1;i++) {
			for(j=i+1;j < n;j++) {
				if (xVector[i]> xVector[j]) {
				int temp= xVector[i];
				xVector[i]=xVector[j];
				xVector[j]= temp;
				}
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
