
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import buscaminas.modelo.Partida;
import buscaminas.excepciones.CasillaMarcadaException;

public class PartidaTest {

    @Test
    void pruebaJugador() {

        Partida partida = new Partida("Ghost");

        assertEquals("Ghost", partida.getJugador());
    }

    @Test
    void pruebaJugadorInvalido() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Partida(" "));
    }

    @Test
    void pruebaEstadoInicial() {

        Partida partida = new Partida("Ghost");

        assertFalse(partida.haFinalizado());

        assertEquals(0,
                partida.getPuntuacion().getPuntos());

        assertFalse(
                partida.getCronometro().isActivo());
    }

    @Test
    void pruebaExplorarNodo() throws Exception {

        Partida partida = new Partida("Ghost");

        partida.explorar(0, 0);

        assertTrue(partida.getTablero()
                .getCasilla(0, 0).isDescubierta());
    }

    @Test
    void pruebaPuntuacionAutomatica() throws Exception {

        Partida partida = new Partida("Ghost");

        partida.explorar(0, 0);

        int nodos = partida.getTablero()
                .getCasillasDescubiertas();

        int esperado = nodos * 10;

        if (partida.getTablero().hayVictoria()) {
            esperado += 500;
        }

        assertEquals(esperado,
                partida.getPuntuacion().getPuntos());
    }

    @Test
    void pruebaMarcarNodo() throws Exception {

        Partida partida = new Partida("Ghost");

        partida.marcar(0, 0);

        assertTrue(partida.getTablero()
                .getCasilla(0, 0).isMarcada());

        assertEquals(9, partida.getCortafuegos()
                .getDisponibles());
    }

    @Test
    void pruebaExploracionBloqueada() throws Exception {

        Partida partida = new Partida("Ghost");

        partida.marcar(0, 0);

        assertThrows(
                CasillaMarcadaException.class,
                () -> partida.explorar(0, 0));

        assertEquals(0,
                partida.getPuntuacion().getPuntos());

        assertFalse(
                partida.getCronometro().isActivo());
    }

    @Test
    void pruebaEscaneoAntesDeExplorar() {

        Partida partida = new Partida("Ghost");

        assertThrows(
                IllegalStateException.class,
                () -> partida.escanear(4, 4));

        assertEquals(2, partida.getEscaner()
                .getUsosRestantes());
    }

    @Test
    void pruebaVictoria() throws Exception {

        Partida partida = new Partida("Ghost");

        partida.explorar(0, 0);

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {

                if (!partida.haFinalizado()
                        && !partida.getTablero()
                                .getCasilla(f, c).esMina()
                        && !partida.getTablero()
                                .getCasilla(f, c)
                                .isDescubierta()) {

                    partida.explorar(f, c);
                }
            }
        }

        assertTrue(partida.getTablero().hayVictoria());

        assertTrue(partida.haFinalizado());

        assertEquals(1400,
                partida.getPuntuacion().getPuntos());

        assertFalse(
                partida.getCronometro().isActivo());
    }

    @Test
    void pruebaDerrota() throws Exception {

        Partida partida = new Partida("Ghost");

        partida.explorar(0, 0);

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {

                if (partida.getTablero()
                        .getCasilla(f, c).esMina()) {

                    partida.explorar(f, c);

                    assertTrue(partida.getTablero()
                            .hayDerrota());

                    assertTrue(partida.haFinalizado());

                    assertFalse(partida.getCronometro()
                            .isActivo());

                    return;
                }
            }
        }

        fail("No se encontraron virus.");
    }
}
