
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import buscaminas.modelo.Historial;
import buscaminas.modelo.Partida;
import buscaminas.persistencia.RepositorioHistorial;
import buscaminas.persistencia.RepositorioHistorialBinario;

public class RepositorioHistorialTest {

    @TempDir
    Path directorioTemporal;

    private RepositorioHistorial crearRepositorio() {

        return new RepositorioHistorialBinario(
                directorioTemporal.resolve("historial.dat"));
    }

    private Partida crearPartidaGanada()
            throws Exception {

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

        return partida;
    }

    @Test
    void pruebaArchivoInicial() {

        RepositorioHistorial repositorio =
                crearRepositorio();

        assertFalse(repositorio.existeHistorial());
    }

    @Test
    void pruebaGuardarHistorial() throws Exception {

        RepositorioHistorial repositorio =
                crearRepositorio();

        repositorio.guardar(new Historial());

        assertTrue(repositorio.existeHistorial());
    }

    @Test
    void pruebaCargarHistorial() throws Exception {

        RepositorioHistorial repositorio =
                crearRepositorio();

        Historial historial = new Historial();

        historial.registrar(crearPartidaGanada());

        repositorio.guardar(historial);

        Historial recuperado = repositorio.cargar();

        assertEquals(1, recuperado.getCantidad());
    }

    @Test
    void pruebaConservarJugador() throws Exception {

        RepositorioHistorial repositorio =
                crearRepositorio();

        Historial historial = new Historial();

        historial.registrar(crearPartidaGanada());

        repositorio.guardar(historial);

        Historial recuperado = repositorio.cargar();

        assertEquals("Ghost",
                recuperado.getRegistros()
                    .get(0).getJugador());
    }

    @Test
    void pruebaConservarPuntuacion() throws Exception {

        RepositorioHistorial repositorio =
                crearRepositorio();

        Historial historial = new Historial();

        historial.registrar(crearPartidaGanada());

        repositorio.guardar(historial);

        Historial recuperado = repositorio.cargar();

        assertEquals(1400,
                recuperado.getRegistros()
                    .get(0).getPuntos());
    }

    @Test
    void pruebaEliminarHistorial() throws Exception {

        RepositorioHistorial repositorio =
                crearRepositorio();

        repositorio.guardar(new Historial());

        repositorio.eliminar();

        assertFalse(repositorio.existeHistorial());
    }

    @Test
    void pruebaCargarHistorialInexistente()
            throws Exception {

        RepositorioHistorial repositorio =
                crearRepositorio();

        Historial historial = repositorio.cargar();

        assertNotNull(historial);

        assertEquals(0, historial.getCantidad());
    }
}
