package Semana8;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class Semana08Test {

	// Escribe por el teclado, ejecuta el programa y devuelve lo que imprimió
	private String ejecutar(String teclado, Runnable programa) {
		PrintStream original = System.out;
		ByteArrayOutputStream salida = new ByteArrayOutputStream();
		System.setIn(new ByteArrayInputStream(teclado.getBytes()));
		System.setOut(new PrintStream(salida));
		programa.run();
		System.setOut(original);
		return salida.toString().replace("\r", "");
	}

	@Test
	void pilaConDeque() {
		String texto = ejecutar("", () -> Sem08_Pila_Deque.main(null));
		assertEquals("[4, 3, 2, 1]\n[3, 2, 1]\n[2, 1]\n", texto);
	}

	@Test
	void pilaConArrayList() {
		String texto = ejecutar("", () -> Semana08_Pila.main(null));
		assertEquals("[1, 2, 3, 4]\n[1, 2, 3]\n[1, 2]\n", texto);
	}

	@Test
	void colaConQueue() {
		String texto = ejecutar("", () -> Sem08_Pila_Queue.main(null));
		assertEquals("[1, 2, 3, 4]\n[2, 3, 4]\n[3, 4]\n", texto);
	}

	@Test
	void elBancoAtiendeAlPrimeroQueLlega() {
		String texto = ejecutar("Ana 100 Luis 200 SALIR", () -> ColaBanco.main(null));
		assertTrue(texto.contains("Ana 100\nLuis 200"));
	}

	@Test
	void losTrabajosSalenAlReves() {
		String texto = ejecutar("Ana 15 Luis 18 FIN", () -> PilaTrabajos.main(null));
		assertTrue(texto.contains("Luis 18\nAna 15"));
	}

	@Test
	void menuDeCola() {
		String texto = ejecutar("1 7 1 9 2 5", () -> Sem08_Cola_ArrayList.main(null));
		assertTrue(texto.contains("Elemento eliminado: [7]"));
	}

	@Test
	void menuDePila() {
		String texto = ejecutar("1 7 1 9 2 4 5", () -> Sem08_Pila_ArrayList.main(null));
		assertTrue(texto.contains("[7, 9]"));
		assertTrue(texto.contains("[7]"));
	}

	@Test
	void laTinkaSacaSeisNumeros() {
		String texto = ejecutar("", () -> Tinka.main(null));
		String[] numeros = texto.split("Números: ")[1].trim().split(" ");
		assertEquals(6, numeros.length);
		for (String n : numeros) {
			int valor = Integer.parseInt(n);
			assertTrue(valor >= 1 && valor <= 41);
		}
	}
}