package Ejercicio01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class Semana01Test {

	// Ejecuta un main y devuelve lo que imprime en consola
	private String capturar(Runnable programa) {
		PrintStream original = System.out;
		ByteArrayOutputStream salida = new ByteArrayOutputStream();
		System.setOut(new PrintStream(salida));
		try {
			programa.run();
		} finally {
			System.setOut(original);
		}
		return salida.toString();
	}

	@Test
	void ejemplo01ComparaLosNumeros() {
		String texto = capturar(() -> Ejemplo01.main(new String[0]));
		assertTrue(texto.contains("15 es mayor que 38 eso es false"));
		assertTrue(texto.contains("15 es menor que 38 eso es true"));
		assertTrue(texto.contains("15 es igual que 38 eso es false"));
	}

	@Test
	void ejemplo02MuestraLaSuma() {
		String texto = capturar(() -> Ejemplo02.main(new String[0]));
		assertEquals("22.0", texto);
	}

	@Test
	void ejemplo03MuestraLaResta() {
		String texto = capturar(() -> Ejemplo03.main(new String[0]));
		assertEquals("3.0", texto);
	}
}