
package buscaminas.persistencia;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.AtomicMoveNotSupportedException;

public final class ArchivoBinario {

    private ArchivoBinario() {
    }

    public static void guardar(
            Path ruta, Serializable objeto)
            throws IOException {

        if (objeto == null) {

            throw new IllegalArgumentException(
                    "El objeto no puede ser nulo.");
        }

        Path destino = ruta.toAbsolutePath();

        Path directorio = destino.getParent();

        Files.createDirectories(directorio);

        Path temporal = Files.createTempFile(
                directorio, "cyber_", ".tmp");

        try {

            try (ObjectOutputStream salida =
                    new ObjectOutputStream(
                            Files.newOutputStream(temporal))) {

                salida.writeObject(objeto);
            }

            try {

                Files.move(
                        temporal,
                        destino,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);

            } catch (AtomicMoveNotSupportedException e) {

                Files.move(
                        temporal,
                        destino,
                        StandardCopyOption.REPLACE_EXISTING);
            }

        } finally {

            Files.deleteIfExists(temporal);
        }
    }

    public static <T> T cargar(
            Path ruta, Class<T> tipo)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream entrada =
                new ObjectInputStream(
                        Files.newInputStream(ruta))) {

            Object objeto = entrada.readObject();

            if (!tipo.isInstance(objeto)) {

                throw new InvalidObjectException(
                        "El archivo contiene datos incompatibles.");
            }

            return tipo.cast(objeto);
        }
    }

    public static boolean existe(Path ruta) {

        return Files.isRegularFile(ruta);
    }

    public static void eliminar(Path ruta)
            throws IOException {

        Files.deleteIfExists(ruta);
    }
}
