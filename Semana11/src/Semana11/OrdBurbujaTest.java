package Semana11;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class OrdBurbujaTest {

	@Test
	void ordenaNumerosDesordenados() {
		int[] datos = { 5, 3, 8, 1, 2 };
		OrdBurbuja.burbuja(datos);
		assertArrayEquals(new int[] { 1, 2, 3, 5, 8 }, datos);
	}

	@Test
	void ordenaConNegativosYRepetidos() {
		int[] datos = { 4, -2, 0, 4, -9 };
		OrdBurbuja.burbuja(datos);
		assertArrayEquals(new int[] { -9, -2, 0, 4, 4 }, datos);
	}

	@Test
	void arregloVacio() {
		int[] datos = {};
		OrdBurbuja.burbuja(datos);
		assertArrayEquals(new int[] {}, datos);
	}
}