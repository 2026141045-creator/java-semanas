package Semana13;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class Semana13Test {

	private final int[] desordenado = { 5, 2, 8, -1, 9, 2 };
	private final int[] ordenado = { -1, 2, 2, 5, 8, 9 };

	@Test
	void ordenaConBurbuja() {
		Comparac.bubbleSort(desordenado);
		assertArrayEquals(ordenado, desordenado);
	}

	@Test
	void ordenaPorSeleccion() {
		Comparac.selectionSort(desordenado);
		assertArrayEquals(ordenado, desordenado);
	}

	@Test
	void ordenaPorInsercion() {
		Comparac.insertionSort(desordenado);
		assertArrayEquals(ordenado, desordenado);
	}

	@Test
	void ordenaConMergeSort() {
		Comparac.mergesort(desordenado);
		assertArrayEquals(ordenado, desordenado);
	}

	@Test
	void ordenaConQuickSort() {
		Comparac.quicksort(desordenado);
		assertArrayEquals(ordenado, desordenado);
	}

	@Test
	void ordenaConHeapSort() {
		Comparac.heapsort(desordenado);
		assertArrayEquals(ordenado, desordenado);
	}
}