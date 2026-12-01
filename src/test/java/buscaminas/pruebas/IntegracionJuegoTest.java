
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import buscaminas.modelo.*;
import buscaminas.persistencia.*;

public class IntegracionJuegoTest {

    @TempDir
    Path directorioTemporal;

    private void ganarPartida(Partida partida)
            throws Exception {

        partida.explorar(0, 0);

        Tablero tablero = partida.getTablero();

        for (int f = 0; f < tablero.getFilas(); f++) {

            for (int c = 0;
                    c < tablero.getColumnas(); c++) {

                if (partida.haFinalizado()) {
                    return;
                }

                Casilla casilla = tablero.getCasilla(f, c);

                if (!casilla.esMina()
                        && !casilla.isDescubierta()) {

                    partida.explorar(f, c);
                }
            }
        }
    }

    @Test
    void pruebaVictoriaCompleta() throws Exception {

        Partida partida = new Partida("Ghost");

        ganarPartida(partida);

        assertTrue(partida.haFinalizado());

        assertTrue(partida.getTablero().hayVictoria());

        assertEquals(90,
                partida.getTablero()
                    .getCasillasDescubiertas());

        assertEquals(1400,
                partida.getPuntuacion().getPuntos());

        assertEquals("Ghost Protocol",
                partida.getPuntuacion().getRango());

        assertFalse(
                partida.getCronometro().isActivo());
    }

    @Test
    void pruebaGuardarYRecuperarProgreso()
            throws Exception {

        Partida original = new Partida("Ghost");

        original.explorar(0, 0);

        RepositorioPartida repositorio =
                new RepositorioPartidaBinario(
                        directorioTemporal.resolve("partida.dat"));

        repositorio.guardar(original);

        Partida recuperada = repositorio.cargar();

        assertEquals(original.getId(),
                recuperada.getId());

        assertEquals(original.getJugador(),
                recuperada.getJugador());

        assertEquals(
                original.getPuntuacion().getPuntos(),
                recuperada.getPuntuacion().getPuntos());

        assertEquals(
                original.getTablero().getCasillasDescubiertas(),
                recuperada.getTablero().getCasillasDescubiertas());

        for (int f = 0; f < 10; f++) {

            for (int c = 0; c < 10; c++) {

                Casilla a = original.getTablero()
                        .getCasilla(f, c);

                Casilla b = recuperada.getTablero()
                        .getCasilla(f, c);

                assertEquals(a.esMina(), b.esMina());

                assertEquals(a.isDescubierta(),
                        b.isDescubierta());

                assertEquals(a.isMarcada(),
                        b.isMarcada());
            }
        }
    }

    @Test
    void pruebaHistorialPersistente()
            throws Exception {

        Partida partida = new Partida("Ghost");

        ganarPartida(partida);

        Historial historial = new Historial();

        historial.registrar(partida);

        RepositorioHistorial repositorio =
                new RepositorioHistorialBinario(
                        directorioTemporal.resolve("historial.dat"));

        repositorio.guardar(historial);

        Historial recuperado = repositorio.cargar();

        assertEquals(1, recuperado.getCantidad());

        RegistroPartida registro =
                recuperado.getRegistros().get(0);

        assertEquals("Ghost", registro.getJugador());

        assertEquals(1400, registro.getPuntos());

        assertTrue(registro.isVictoria());

        assertEquals(partida.getId(),
                registro.getIdPartida());
    }

    @Test
    void pruebaDuplicadosDespuesDeGuardar()
            throws Exception {

        Partida partida = new Partida("Ghost");

        ganarPartida(partida);

        Historial historial = new Historial();

        historial.registrar(partida);

        RepositorioHistorial repositorio =
                new RepositorioHistorialBinario(
                        directorioTemporal.resolve("historial.dat"));

        repositorio.guardar(historial);

        Historial recuperado = repositorio.cargar();

        recuperado.registrar(partida);

        assertEquals(1, recuperado.getCantidad());
    }

    @Test
    void pruebaBloquearPartidaFinalizada()
            throws Exception {

        Partida partida = new Partida("Ghost");

        ganarPartida(partida);

        assertThrows(
                IllegalStateException.class,
                () -> partida.explorar(0, 0));

        assertThrows(
                IllegalStateException.class,
                () -> partida.marcar(0, 0));

        assertThrows(
                IllegalStateException.class,
                () -> partida.escanear(0, 0));
    }

    @Test
    void pruebaGuardarRecursos()
            throws Exception {

        Partida partida = new Partida("Ghost");

        partida.explorar(0, 0);

        if (!partida.haFinalizado()) {

            partida.escanear(0, 0);

            Tablero tablero = partida.getTablero();

            buscar:
            for (int f = 0; f < 10; f++) {

                for (int c = 0; c < 10; c++) {

                    if (!tablero.getCasilla(f, c)
                            .isDescubierta()) {

                        partida.marcar(f, c);

                        break buscar;
                    }
                }
            }
        }

        RepositorioPartida repositorio =
                new RepositorioPartidaBinario(
                        directorioTemporal.resolve("recursos.dat"));

        repositorio.guardar(partida);

        Partida recuperada = repositorio.cargar();

        assertEquals(
                partida.getEscaner().getUsosRestantes(),
                recuperada.getEscaner().getUsosRestantes());

        assertEquals(
                partida.getCortafuegos().getDisponibles(),
                recuperada.getCortafuegos().getDisponibles());

        assertFalse(
                recuperada.getCronometro().isActivo());
    }
}
