
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import buscaminas.modelo.Tablero;
import buscaminas.modelo.Casilla;
import buscaminas.modelo.CasillaSegura;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CasillaMarcadaException;

public class ExploracionTest {

    @Test
    void pruebaPrimerMovimientoSeguro() throws Exception {

        Tablero tablero = new Tablero();

        // Buscamos una mina para comprobar que
        // el primer movimiento sea siempre seguro.
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {

                if (tablero.getCasilla(f, c).esMina()) {

                    tablero.descubrirCasilla(f, c);

                    assertFalse(
                            tablero.getCasilla(f, c).esMina());

                    assertTrue(
                            tablero.getCasilla(f, c)
                            .isDescubierta());

                    assertEquals(10,
                            tablero.getCantidadMinas());

                    return;
                }
            }
        }

        fail("No se encontraron minas.");
    }

    @Test
    void pruebaCasillaYaDescubierta() throws Exception {

        Tablero tablero = new Tablero();

        tablero.descubrirCasilla(0, 0);

        assertThrows(
                CasillaYaDescubiertaException.class,
                () -> tablero.descubrirCasilla(0, 0));
    }

    @Test
    void pruebaCasillaMarcada() {

        Tablero tablero = new Tablero();

        tablero.getCasilla(0, 0).marcar();

        assertThrows(
                CasillaMarcadaException.class,
                () -> tablero.descubrirCasilla(0, 0));
    }

    @Test
    void pruebaCoordenadaFueraDelTablero() {

        Tablero tablero = new Tablero();

        assertThrows(
                ArrayIndexOutOfBoundsException.class,
                () -> tablero.descubrirCasilla(15, 15));
    }

    @Test
    void pruebaDescubrimientoRecursivo() throws Exception {

        Tablero tablero = new Tablero();

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {

                Casilla casilla = tablero.getCasilla(f, c);

                if (casilla instanceof CasillaSegura segura
                        && segura.getMinasAdyacentes() == 0) {

                    tablero.descubrirCasilla(f, c);

                    assertTrue(
                            tablero.getCasillasDescubiertas() > 1);

                    return;
                }
            }
        }

        fail("No se encontraron nodos vacios.");
    }
}
