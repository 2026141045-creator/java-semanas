package Sem09;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class Semana09Test {

	// Ejecuta el programa y devuelve lo que imprimió
	private String ejecutar(Runnable programa) {
		PrintStream original = System.out;
		ByteArrayOutputStream salida = new ByteArrayOutputStream();
		System.setOut(new PrintStream(salida));
		programa.run();
		System.setOut(original);
		return salida.toString();
	}

	// Cuenta los elementos que están entre [ ]
	private int cuantos(String texto) {
		String lista = texto.substring(texto.indexOf('[') + 1, texto.indexOf(']'));
		return lista.split(", ").length;
	}

	@Test
	void noGuardaUsuariosRepetidos() {
		String texto = ejecutar(() -> Ejerc09x01.main(null));
		assertTrue(texto.contains("true"));
		assertEquals(4, cuantos(texto));
	}

	@Test
	void noGuardaNumerosRepetidos() {
		String texto = ejecutar(() -> Ejerc09x02.main(null));
		assertTrue(texto.contains("true"));
		assertEquals(4, cuantos(texto));
	}

	@Test
	void elEjercicioComentadoNoImprimeNada() {
		String texto = ejecutar(() -> Ejercicio09x1.main(null));
		assertEquals("", texto);
	}
}