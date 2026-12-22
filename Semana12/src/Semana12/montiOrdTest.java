package Semana12;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class montiOrdTest {

	@Test
	void ordenaNumerosDesordenados() {
		int[] datos = { 12, 4, 7, 1, 9 };
		montiOrd.heapSort(datos);
		assertArrayEquals(new int[] { 1, 4, 7, 9, 12 }, datos);
	}

	@Test
	void ordenaConNegativosYRepetidos() {
		int[] datos = { -8, 5, 0, -8, 3, 5 };
		montiOrd.heapSort(datos);
		assertArrayEquals(new int[] { -8, -8, 0, 3, 5, 5 }, datos);
	}

	@Test
	void arregloVacio() {
		int[] datos = {};
		montiOrd.heapSort(datos);
		assertArrayEquals(new int[] {}, datos);
	}
}