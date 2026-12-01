
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import buscaminas.modelo.Tablero;
import buscaminas.modelo.Cortafuegos;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CasillaMarcadaException;

public class CortafuegosTest {

    @Test
    void pruebaCortafuegosIniciales() {

        Cortafuegos cortafuegos = new Cortafuegos();

        assertEquals(10,
                cortafuegos.getDisponibles());
    }

    @Test
    void pruebaMarcarNodo() throws Exception {

        Tablero tablero = new Tablero();
        Cortafuegos cortafuegos = new Cortafuegos();

        cortafuegos.alternar(tablero, 0, 0);

        assertTrue(
                tablero.getCasilla(0, 0).isMarcada());

        assertEquals(9,
                cortafuegos.getDisponibles());
    }

    @Test
    void pruebaDesmarcarNodo() throws Exception {

        Tablero tablero = new Tablero();
        Cortafuegos cortafuegos = new Cortafuegos();

        cortafuegos.alternar(tablero, 0, 0);
        cortafuegos.alternar(tablero, 0, 0);

        assertFalse(
                tablero.getCasilla(0, 0).isMarcada());

        assertEquals(10,
                cortafuegos.getDisponibles());
    }

    @Test
    void pruebaLimiteCortafuegos() throws Exception {

        Tablero tablero = new Tablero();
        Cortafuegos cortafuegos = new Cortafuegos();

        for (int c = 0; c < 10; c++) {

            cortafuegos.alternar(tablero, 0, c);
        }

        assertEquals(0,
                cortafuegos.getDisponibles());

        assertThrows(
                IllegalStateException.class,
                () -> cortafuegos.alternar(
                        tablero, 1, 0));

        assertFalse(
                tablero.getCasilla(1, 0).isMarcada());
    }

    @Test
    void pruebaNodoDescubierto() throws Exception {

        Tablero tablero = new Tablero();
        Cortafuegos cortafuegos = new Cortafuegos();

        tablero.descubrirCasilla(0, 0);

        assertThrows(
                CasillaYaDescubiertaException.class,
                () -> cortafuegos.alternar(
                        tablero, 0, 0));

        assertEquals(10,
                cortafuegos.getDisponibles());
    }

    @Test
    void pruebaCoordenadaInvalida() {

        Tablero tablero = new Tablero();
        Cortafuegos cortafuegos = new Cortafuegos();

        assertThrows(
                ArrayIndexOutOfBoundsException.class,
                () -> cortafuegos.alternar(
                        tablero, 15, 15));

        assertEquals(10,
                cortafuegos.getDisponibles());
    }

    @Test
    void pruebaProteccionDelNodo() throws Exception {

        Tablero tablero = new Tablero();
        Cortafuegos cortafuegos = new Cortafuegos();

        cortafuegos.alternar(tablero, 0, 0);

        assertThrows(
                CasillaMarcadaException.class,
                () -> tablero.descubrirCasilla(0, 0));
    }
}
