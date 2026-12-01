
package buscaminas.persistencia;

import java.io.IOException;

import buscaminas.modelo.Historial;

public interface RepositorioHistorial {

    void guardar(Historial historial)
            throws IOException;

    Historial cargar()
            throws IOException, ClassNotFoundException;

    boolean existeHistorial();

    void eliminar() throws IOException;
}
