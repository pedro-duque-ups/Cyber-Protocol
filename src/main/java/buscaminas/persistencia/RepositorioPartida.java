
package buscaminas.persistencia;

import java.io.IOException;

import buscaminas.modelo.Partida;

public interface RepositorioPartida {

    void guardar(Partida partida)
            throws IOException;

    Partida cargar()
            throws IOException, ClassNotFoundException;

    boolean existePartida();

    void eliminar() throws IOException;
}
