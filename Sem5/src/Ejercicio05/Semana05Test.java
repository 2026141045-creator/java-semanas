package Ejercicio05;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Semana05Test {

	@Test
	void calculaFibonacci() {
		assertEquals(0, Ejercicio5x1.fib(0));
		assertEquals(1, Ejercicio5x1.fib(1));
		assertEquals(8, Ejercicio5x1.fib(6));
		assertEquals(55, Ejercicio5x1.fib(10));
	}

	@Test
	void calculaFactorial() {
		assertEquals(1, Ejercicio5x1.factorialR(0));
		assertEquals(1, Ejercicio5x1.factorialR(1));
		assertEquals(120, Ejercicio5x1.factorialR(5));
	}
}