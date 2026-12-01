
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import buscaminas.modelo.Partida;
import buscaminas.modelo.Historial;
import buscaminas.modelo.Tablero;
import buscaminas.modelo.RegistroPartida;

import buscaminas.persistencia.RepositorioPartidaBinario;

public class IdentificadorPartidaTest {

    @TempDir
    Path directorioTemporal;

    private Partida crearPartidaFinalizada()
            throws Exception {

        Partida partida = new Partida("Ghost");

        partida.explorar(0, 0);

        if (partida.haFinalizado()) {
            return partida;
        }

        Tablero tablero = partida.getTablero();

        for (int f = 0; f < tablero.getFilas(); f++) {

            for (int c = 0;
                    c < tablero.getColumnas(); c++) {

                if (tablero.getCasilla(f, c).esMina()) {

                    partida.explorar(f, c);

                    return partida;
                }
            }
        }

        throw new IllegalStateException(
                "No se encontraron minas.");
    }

    @Test
    void pruebaIdentificadorNoNulo() {

        Partida partida = new Partida("Ghost");

        assertNotNull(partida.getId());
    }

    @Test
    void pruebaIdentificadoresDiferentes() {

        Partida primera = new Partida("Ghost");
        Partida segunda = new Partida("Ghost");

        assertNotEquals(
                primera.getId(),
                segunda.getId());
    }

    @Test
    void pruebaIdentificadorEnRegistro()
            throws Exception {

        Partida partida = crearPartidaFinalizada();

        RegistroPartida registro =
                new RegistroPartida(partida);

        assertEquals(
                partida.getId(),
                registro.getIdPartida());
    }

    @Test
    void pruebaEvitarDuplicados()
            throws Exception {

        Historial historial = new Historial();

        Partida partida = crearPartidaFinalizada();

        historial.registrar(partida);
        historial.registrar(partida);
        historial.registrar(partida);

        assertEquals(1, historial.getCantidad());
    }

    @Test
    void pruebaAceptarPartidasDiferentes()
            throws Exception {

        Historial historial = new Historial();

        historial.registrar(crearPartidaFinalizada());
        historial.registrar(crearPartidaFinalizada());

        assertEquals(2, historial.getCantidad());
    }

    @Test
    void pruebaConservarIdentificadorAlGuardar()
            throws Exception {

        Path archivo =
                directorioTemporal.resolve("partida.dat");

        RepositorioPartidaBinario repositorio =
                new RepositorioPartidaBinario(archivo);

        Partida original = new Partida("Ghost");

        repositorio.guardar(original);

        Partida recuperada = repositorio.cargar();

        assertEquals(
                original.getId(),
                recuperada.getId());
    }
}
