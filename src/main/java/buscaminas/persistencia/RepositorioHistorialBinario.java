
package buscaminas.persistencia;

import java.io.IOException;
import java.nio.file.Path;

import buscaminas.modelo.Historial;

public class RepositorioHistorialBinario
        implements RepositorioHistorial {

    private final Path rutaArchivo;

    public RepositorioHistorialBinario(Path rutaArchivo) {

        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void guardar(Historial historial)
            throws IOException {

        ArchivoBinario.guardar(
                rutaArchivo, historial);
    }

    @Override
    public Historial cargar()
            throws IOException, ClassNotFoundException {

        if (!existeHistorial()) {

            return new Historial();
        }

        return ArchivoBinario.cargar(
                rutaArchivo, Historial.class);
    }

    @Override
    public boolean existeHistorial() {

        return ArchivoBinario.existe(rutaArchivo);
    }

    @Override
    public void eliminar() throws IOException {

        ArchivoBinario.eliminar(rutaArchivo);
    }
}
