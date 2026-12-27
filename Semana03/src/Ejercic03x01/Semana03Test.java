package Ejercic03x01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Semana03Test {

	@Test
	void devuelveElMayor() {
		assertEquals(9, ejercicio03x01.mayorvalor(9, 4));
		assertEquals(9, ejercicio03x01.mayorvalor(4, 9));
	}

	@Test
	void devuelveElValorAbsoluto() {
		assertEquals(7, ejercicio03x01.valorabsoluto(-7));
		assertEquals(7, ejercicio03x01.valorabsoluto(7));
	}

	@Test
	void calculaElFactorial() {
		assertEquals(120, ejercicio03x01.factorial(5));
		assertEquals(1, ejercicio03x01.factorial(0));
	}
}