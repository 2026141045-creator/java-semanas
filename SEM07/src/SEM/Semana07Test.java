package SEM;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class Semana07Test {

	@Test
	void muestraElArregloYLaLista() {
		PrintStream original = System.out;
		ByteArrayOutputStream salida = new ByteArrayOutputStream();
		System.setOut(new PrintStream(salida));

		Semana07x01.main(new String[0]);

		System.setOut(original);
		String texto = salida.toString();

		assertTrue(texto.contains("[5, 8, -3, 0, 0, 0, 0, 0, 0, -14]"));
		assertTrue(texto.contains("[9, 30, -3, -8]"));
		assertTrue(texto.contains("[9, -3, -8]"));
	}
}