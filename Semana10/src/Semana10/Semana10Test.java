package Semana10;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class Semana10Test {

	@Test
	void busquedaLinealDevuelveLaPosicion() {
		int[] datos = { 8, -5, 3, 7, 4, 1, 9 };
		assertEquals(6, Sem10x1.busquedaLineal(datos, 9));
		assertEquals(-1, Sem10x1.busquedaLineal(datos, 20));
	}

	@Test
	void busquedaLinealDevuelveTodasLasPosiciones() {
		int[] datos = { 8, -5, 8, 3, 8 };
		assertEquals(List.of(0, 2, 4), sem10x2.busquedaLineal(datos, 8));
		assertEquals(List.of(), sem10x2.busquedaLineal(datos, 20));
	}

	@Test
	void busquedaBinariaDevuelveLaPosicion() {
		int[] datos = { -5, 2, 3, 7, 8, 9, 14 };
		assertEquals(3, Sem10x03.busqBinaria(datos, 7));
		assertEquals(-1, Sem10x03.busqBinaria(datos, 20));
	}

	@Test
	void busquedaBinariaDevuelveTodasLasPosiciones() {
		int[] datos = { -5, -1, 2, 3, 3, 3, 7 };
		List<Integer> posiciones = Sem10x02.busqBinariaTodos(datos, 3);
		Collections.sort(posiciones);
		assertEquals(List.of(3, 4, 5), posiciones);
		assertEquals(List.of(), Sem10x02.busqBinariaTodos(datos, 20));
	}
}