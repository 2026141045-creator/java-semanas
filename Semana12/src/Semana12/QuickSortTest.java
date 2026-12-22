package Semana12;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class QuickSortTest {

	@Test
	void ordenaNumerosDesordenados() {
		int[] datos = { 5, 2, 8, 1, 9 };
		QuickSort.quickSort(datos, 0, datos.length - 1);
		assertArrayEquals(new int[] { 1, 2, 5, 8, 9 }, datos);
	}

	@Test
	void ordenaConNegativosYRepetidos() {
		int[] datos = { 3, -5, 7, -5, 0, 3 };
		QuickSort.quickSort(datos, 0, datos.length - 1);
		assertArrayEquals(new int[] { -5, -5, 0, 3, 3, 7 }, datos);
	}

	@Test
	void arregloVacio() {
		int[] datos = {};
		QuickSort.quickSort(datos, 0, datos.length - 1);
		assertArrayEquals(new int[] {}, datos);
	}
}
