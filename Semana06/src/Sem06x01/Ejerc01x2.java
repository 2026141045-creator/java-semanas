package Sem06x01;
import java.util.Random;
public class Ejerc01x2 {
public static void main (String []args) {
	Random rdn=new Random();
	int [][] xB=new int [7][7];
	for(int i =0; i<7;i++)
		for(int j =0; j<7;j++)
			xB[i][j]=rdn.nextInt(10);
	for(int i =0; i<7;i++) {
		for(int j =0; j<7;j++)
			System.out.printf(" %d |", xB[i][j]);
		System.out.println();
		
}
}
}