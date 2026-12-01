
package buscaminas.persistencia;

import java.io.IOException;
import java.nio.file.Path;

import buscaminas.modelo.Partida;

public class RepositorioPartidaBinario
        implements RepositorioPartida {

    private final Path rutaArchivo;

    public RepositorioPartidaBinario(Path rutaArchivo) {

        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void guardar(Partida partida)
            throws IOException {

        if (partida == null) {

            throw new IllegalArgumentException(
                    "La partida no puede ser nula.");
        }

        boolean estabaActivo =
                partida.getCronometro().isActivo();

        partida.pausar();

        try {

            ArchivoBinario.guardar(
                    rutaArchivo, partida);

        } finally {

            if (estabaActivo) {

                partida.reanudar();
            }
        }
    }

    @Override
    public Partida cargar()
            throws IOException, ClassNotFoundException {

        Partida partida = ArchivoBinario.cargar(
                rutaArchivo, Partida.class);

        partida.pausar();

        return partida;
    }

    @Override
    public boolean existePartida() {

        return ArchivoBinario.existe(rutaArchivo);
    }

    @Override
    public void eliminar() throws IOException {

        ArchivoBinario.eliminar(rutaArchivo);
    }
}
