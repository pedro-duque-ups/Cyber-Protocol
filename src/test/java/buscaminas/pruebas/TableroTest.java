
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import buscaminas.modelo.Tablero;
import buscaminas.modelo.Casilla;
import buscaminas.modelo.CasillaSegura;

public class TableroTest {

    @Test
    void pruebaDimensionesTablero() {
        Tablero tablero = new Tablero();

        assertEquals(10, tablero.getFilas());
        assertEquals(10, tablero.getColumnas());
    }

    @Test
    void pruebaCantidadMinas() {
        Tablero tablero = new Tablero();
        int minas = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (tablero.getCasilla(i, j).esMina()) {
                    minas++;
                }
            }
        }

        assertEquals(10, minas);
    }

    @Test
    void pruebaCantidadCasillasSeguras() {
        Tablero tablero = new Tablero();
        int seguras = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (!tablero.getCasilla(i, j).esMina()) {
                    seguras++;
                }
            }
        }

        assertEquals(90, seguras);
    }

    @Test
    void pruebaCasillasCubiertas() {
        Tablero tablero = new Tablero();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                assertFalse(tablero.getCasilla(i, j)
                        .isDescubierta());
            }
        }
    }

    @Test
    void pruebaMinasAdyacentes() {
        Tablero tablero = new Tablero();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {

                Casilla casilla = tablero.getCasilla(i, j);

                if (casilla instanceof CasillaSegura segura) {
                    int esperado = 0;

                    for (int f = i - 1; f <= i + 1; f++) {
                        for (int c = j - 1; c <= j + 1; c++) {

                            if (f >= 0 && f < 10 &&
                                c >= 0 && c < 10 &&
                                tablero.getCasilla(f, c).esMina()) {
                                esperado++;
                            }
                        }
                    }

                    assertEquals(esperado,
                            segura.getMinasAdyacentes());
                }
            }
        }
    }
}
