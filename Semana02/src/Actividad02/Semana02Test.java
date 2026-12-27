package Actividad02;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Locale;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class Semana02Test {

	@BeforeAll
	static void usarPuntoDecimal() {
		Locale.setDefault(Locale.US);
	}

	// Simula el teclado, ejecuta el programa y devuelve lo que imprime
	private String ejecutar(String teclado, Runnable programa) {
		PrintStream original = System.out;
		ByteArrayOutputStream salida = new ByteArrayOutputStream();
		System.setIn(new ByteArrayInputStream(teclado.getBytes()));
		System.setOut(new PrintStream(salida));
		try {
			programa.run();
		} finally {
			System.setOut(original);
		}
		return salida.toString();
	}

	@Test
	void muestraTresNumeros() {
		String s = ejecutar("1 2 3", () -> Activididad02.Actividad02x01.main(null));
		assertTrue(s.contains("1 2 3"));
	}

	@Test
	void intercambiaDosNumeros() {
		String s = ejecutar("4 9", () -> Actividad02x03.Intercambiar.main(null));
		assertTrue(s.contains("A=9 y B=4"));
	}

	@Test
	void operacionesConReales() {
		String s = ejecutar("10 4", () -> Actividad02x04.OperacionesReales.main(null));
		assertTrue(s.contains("10.0 + 4.0 = 14.0"));
		assertTrue(s.contains("10.0 / 4.0 = 2.5"));
	}

	@Test
	void muestraDecimales() {
		String s = ejecutar("3.14159 2", () -> Actividad02x05.DecimalesDistintos.main(null));
		assertTrue(s.contains("A=3.14"));
		assertTrue(s.contains("B=2.0"));
	}

	@Test
	void calculaPorcentajes() {
		String s = ejecutar("30 10", () -> Actividad02x06.PorcentajeCurso.main(null));
		assertTrue(s.contains("Chicos: 75.0%"));
		assertTrue(s.contains("Chicas: 25.0%"));
	}

	@Test
	void calculaRectangulo() {
		String s = ejecutar("5 3", () -> Actividad02x07.Rectangulo.main(null));
		assertTrue(s.contains("16.0 metros"));
		assertTrue(s.contains("15.0 m"));
	}

	@Test
	void calculaCirculo() {
		String s = ejecutar("1", () -> Actividad02x08.Circulo.main(null));
		assertTrue(s.contains("6.28318"));
		assertTrue(s.contains("3.14159"));
	}

	@Test
	void calculaCubo() {
		String s = ejecutar("2", () -> Actividad02x09.Cubo.main(null));
		assertTrue(s.contains("24.0"));
		assertTrue(s.contains("8.0"));
	}

	@Test
	void calculaCilindro() {
		String s = ejecutar("1 2", () -> Actividad02x10.Cilindro.main(null));
		assertTrue(s.contains("18.849"));
		assertTrue(s.contains("6.283"));
	}

	@Test
	void calculaEsfera() {
		String s = ejecutar("3", () -> Actividad02x11.Esfera.main(null));
		assertTrue(s.contains("113.097"));
	}

	@Test
	void calculaDistanciaDelCohete() {
		String s = ejecutar("10 2 3", () -> Actividad02x12.Cohete.main(null));
		assertTrue(s.contains("39.0 metros"));
	}

	@Test
	void convierteDolaresASoles() {
		String s = ejecutar("10 3.5", () -> Actividad03x01.main(null));
		assertTrue(s.contains("35.00"));
	}

	@Test
	void formateaNumeros() {
		String s = ejecutar("", () -> Ejercicio01.Ejercicio01.main(null));
		assertTrue(s.contains("005"));
		assertTrue(s.contains("6.28"));
	}

	@Test
	void diceSiEsImpar() {
		String s = ejecutar("", () -> Ejercicio03.Ejercicio03x01.main(null));
		assertTrue(s.contains("Es IMPAR"));
	}

	@Test
	void muestraLaVocal() {
		String s = ejecutar("3", () -> Ejercicio03.Ejercicio03x02.main(null));
		assertTrue(s.contains("i" + System.lineSeparator()));
	}

	@Test
	void muestraElMes() {
		String s = ejecutar("12", () -> Activididad04.Activididad04x01.main(null));
		assertTrue(s.contains("diciembre"));
	}

	@Test
	void diceElSignoDelNumero() {
		String s = ejecutar("-5 2", () -> Activididad04.Activididad04x02.main(null));
		assertTrue(s.contains("Es negativo"));
	}
}