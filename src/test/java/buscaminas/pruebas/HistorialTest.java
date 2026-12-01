
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import buscaminas.modelo.Historial;
import buscaminas.modelo.Partida;
import buscaminas.modelo.RegistroPartida;

public class HistorialTest {

    private Partida crearPartidaGanada(String jugador)
            throws Exception {

        Partida partida = new Partida(jugador);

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

        return partida;
    }

    @Test
    void pruebaHistorialInicial() {

        Historial historial = new Historial();

        assertEquals(0, historial.getCantidad());
    }

    @Test
    void pruebaRegistrarPartida() throws Exception {

        Historial historial = new Historial();

        historial.registrar(
                crearPartidaGanada("Ghost"));

        assertEquals(1, historial.getCantidad());
    }

    @Test
    void pruebaRegistroJugador() throws Exception {

        Historial historial = new Historial();

        historial.registrar(
                crearPartidaGanada("Ghost"));

        assertEquals("Ghost",
                historial.getRegistros()
                    .get(0).getJugador());
    }

    @Test
    void pruebaRegistroPuntuacion() throws Exception {

        Historial historial = new Historial();

        historial.registrar(
                crearPartidaGanada("Ghost"));

        assertEquals(1400,
                historial.getRegistros()
                    .get(0).getPuntos());
    }

    @Test
    void pruebaPartidaSinFinalizar() {

        Historial historial = new Historial();

        Partida partida = new Partida("Ghost");

        assertThrows(
                IllegalArgumentException.class,
                () -> historial.registrar(partida));
    }

    @Test
    void pruebaRegistroVictoria() throws Exception {

        RegistroPartida registro =
                new RegistroPartida(
                        crearPartidaGanada("Ghost"));

        assertTrue(registro.isVictoria());

        assertEquals("VICTORIA",
                registro.getResultado());
    }

    @Test
    void pruebaRanking() throws Exception {

        Historial historial = new Historial();

        historial.registrar(
                crearPartidaGanada("Ghost"));

        historial.registrar(
                crearPartidaGanada("Shadow"));

        assertEquals(2,
                historial.getRanking().size());

        assertTrue(
                historial.getRanking().get(0).getPuntos()
                >= historial.getRanking().get(1).getPuntos());
    }

    @Test
    void pruebaLimpiarHistorial() throws Exception {

        Historial historial = new Historial();

        historial.registrar(
                crearPartidaGanada("Ghost"));

        historial.limpiar();

        assertEquals(0, historial.getCantidad());
    }
}
