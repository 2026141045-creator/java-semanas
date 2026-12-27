package Sem4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Semana04x01Test {

	@Test
	void verificaElSigno() {
		assertEquals('P', Ejercicio4x1.verificarSigno(8));
		assertEquals('N', Ejercicio4x1.verificarSigno(-5));
		assertEquals('N', Ejercicio4x1.verificarSigno(0));
	}

	@Test
	void verificaSiDivide() {
		assertTrue(Ejercicio4x2.divideA(3, 12));
		assertFalse(Ejercicio4x2.divideA(5, 23));
		assertFalse(Ejercicio4x2.divideA(0, 7));
	}

	@Test
	void convierteCelsiusAFahrenheit() {
		assertEquals(32.0, Ejercicio4x3.celsiusAFahrenheit(0), 0.001);
		assertEquals(68.0, Ejercicio4x3.celsiusAFahrenheit(20), 0.001);
		assertEquals(212.0, Ejercicio4x3.celsiusAFahrenheit(100), 0.001);
	}

	@Test
	void cuentaLasOperaciones() {
		int[] datos = new int[8];
		assertEquals(3, Actividad04.ejecucionLogaritmica(datos, 2));
		assertEquals(8, Actividad04.ejecucionLineal(datos));
		assertEquals(64, Actividad04.ejecucionCuadratica(datos));
	}
}