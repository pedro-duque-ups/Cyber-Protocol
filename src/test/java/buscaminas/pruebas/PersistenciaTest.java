
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import buscaminas.modelo.Partida;
import buscaminas.persistencia.RepositorioPartida;
import buscaminas.persistencia.RepositorioPartidaBinario;

public class PersistenciaTest {

    @TempDir
    Path directorioTemporal;

    private RepositorioPartida crearRepositorio() {

        return new RepositorioPartidaBinario(
                directorioTemporal.resolve("partida.dat"));
    }

    @Test
    void pruebaArchivoInicial() {

        RepositorioPartida repositorio =
                crearRepositorio();

        assertFalse(repositorio.existePartida());
    }

    @Test
    void pruebaGuardarPartida() throws Exception {

        RepositorioPartida repositorio =
                crearRepositorio();

        Partida partida = new Partida("Ghost");

        repositorio.guardar(partida);

        assertTrue(repositorio.existePartida());
    }

    @Test
    void pruebaCargarJugador() throws Exception {

        RepositorioPartida repositorio =
                crearRepositorio();

        Partida partida = new Partida("Ghost");

        repositorio.guardar(partida);

        Partida recuperada = repositorio.cargar();

        assertEquals("Ghost",
                recuperada.getJugador());
    }

    @Test
    void pruebaConservarTablero() throws Exception {

        RepositorioPartida repositorio =
                crearRepositorio();

        Partida partida = new Partida("Ghost");

        partida.explorar(0, 0);

        repositorio.guardar(partida);

        Partida recuperada = repositorio.cargar();

        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {

                assertEquals(
                    partida.getTablero()
                        .getCasilla(f, c).esMina(),
                    recuperada.getTablero()
                        .getCasilla(f, c).esMina());

                assertEquals(
                    partida.getTablero()
                        .getCasilla(f, c).isDescubierta(),
                    recuperada.getTablero()
                        .getCasilla(f, c).isDescubierta());

                assertEquals(
                    partida.getTablero()
                        .getCasilla(f, c).isMarcada(),
                    recuperada.getTablero()
                        .getCasilla(f, c).isMarcada());
            }
        }
    }

    @Test
    void pruebaConservarPuntuacion() throws Exception {

        RepositorioPartida repositorio =
                crearRepositorio();

        Partida partida = new Partida("Ghost");

        partida.explorar(0, 0);

        repositorio.guardar(partida);

        Partida recuperada = repositorio.cargar();

        assertEquals(
                partida.getPuntuacion().getPuntos(),
                recuperada.getPuntuacion().getPuntos());
    }

    @Test
    void pruebaConservarCortafuegos() throws Exception {

        RepositorioPartida repositorio =
                crearRepositorio();

        Partida partida = new Partida("Ghost");

        partida.marcar(0, 0);

        repositorio.guardar(partida);

        Partida recuperada = repositorio.cargar();

        assertTrue(recuperada.getTablero()
                .getCasilla(0, 0).isMarcada());

        assertEquals(9, recuperada.getCortafuegos()
                .getDisponibles());
    }

    @Test
    void pruebaEliminarPartida() throws Exception {

        RepositorioPartida repositorio =
                crearRepositorio();

        repositorio.guardar(new Partida("Ghost"));

        repositorio.eliminar();

        assertFalse(repositorio.existePartida());
    }

    @Test
    void pruebaCargarArchivoInexistente() {

        RepositorioPartida repositorio =
                crearRepositorio();

        assertThrows(
                java.io.IOException.class,
                () -> repositorio.cargar());
    }
}
