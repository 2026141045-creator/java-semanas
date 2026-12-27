
package Sem06x01;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Actividad1x01Test {

    @Test
    void pruebaNumerosPositivos() {
        int[] numeros = {5, 3, 8, 1, 2};

        int[] resultado = Actividad1x01.buscarMinMax(numeros);

        assertArrayEquals(new int[]{1, 3, 8, 2}, resultado);
    }

    @Test
    void pruebaNumerosNegativos() {
        int[] numeros = {-5, -2, -9, -1};

        int[] resultado = Actividad1x01.buscarMinMax(numeros);

        assertArrayEquals(new int[]{-9, 2, -1, 3}, resultado);
    }

    @Test
    void pruebaNumerosRepetidos() {
        int[] numeros = {4, 2, 4, 2, 8, 8};

        int[] resultado = Actividad1x01.buscarMinMax(numeros);

        assertArrayEquals(new int[]{2, 1, 8, 4}, resultado);
    }

    @Test
    void pruebaVectorVacio() {
        int[] numeros = {};

        assertThrows(IllegalArgumentException.class,
                () -> Actividad1x01.buscarMinMax(numeros));
    }
}
