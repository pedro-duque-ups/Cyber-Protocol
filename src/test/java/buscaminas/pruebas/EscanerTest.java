
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import buscaminas.modelo.Tablero;
import buscaminas.modelo.Escaner;
import buscaminas.excepciones.EscanerAgotadoException;

public class EscanerTest {

    @Test
    void pruebaEscaneosIniciales() {

        Escaner escaner = new Escaner();

        assertEquals(2, escaner.getUsosRestantes());
    }

    @Test
    void pruebaConsumirEscaneo() throws Exception {

        Tablero tablero = new Tablero();
        Escaner escaner = new Escaner();

        escaner.escanear(tablero, 4, 4);

        assertEquals(1, escaner.getUsosRestantes());
    }

    @Test
    void pruebaEscanerAgotado() throws Exception {

        Tablero tablero = new Tablero();
        Escaner escaner = new Escaner();

        escaner.escanear(tablero, 4, 4);
        escaner.escanear(tablero, 5, 5);

        assertEquals(0, escaner.getUsosRestantes());

        assertThrows(
                EscanerAgotadoException.class,
                () -> escaner.escanear(tablero, 6, 6));
    }

    @Test
    void pruebaDetectarAmenazas() throws Exception {

        Tablero tablero = new Tablero();
        Escaner escaner = new Escaner();

        int esperado = 0;

        for (int f = 3; f <= 5; f++) {
            for (int c = 3; c <= 5; c++) {

                if (tablero.getCasilla(f, c).esMina()) {
                    esperado++;
                }
            }
        }

        assertEquals(esperado,
                escaner.escanear(tablero, 4, 4));
    }

    @Test
    void pruebaEscaneoSinDescubrir() throws Exception {

        Tablero tablero = new Tablero();
        Escaner escaner = new Escaner();

        escaner.escanear(tablero, 4, 4);

        assertEquals(0,
                tablero.getCasillasDescubiertas());
    }

    @Test
    void pruebaEscaneoEnEsquina() throws Exception {

        Tablero tablero = new Tablero();
        Escaner escaner = new Escaner();

        int esperado = 0;

        for (int f = 0; f <= 1; f++) {
            for (int c = 0; c <= 1; c++) {

                if (tablero.getCasilla(f, c).esMina()) {
                    esperado++;
                }
            }
        }

        assertEquals(esperado,
                escaner.escanear(tablero, 0, 0));
    }

    @Test
    void pruebaEscaneoInvalido() {

        Tablero tablero = new Tablero();
        Escaner escaner = new Escaner();

        assertThrows(
                ArrayIndexOutOfBoundsException.class,
                () -> escaner.escanear(tablero, 15, 15));

        assertEquals(2, escaner.getUsosRestantes());
    }
}
