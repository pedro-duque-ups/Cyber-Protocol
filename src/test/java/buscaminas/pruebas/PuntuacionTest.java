
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import buscaminas.modelo.Puntuacion;

public class PuntuacionTest {

    @Test
    void pruebaPuntuacionInicial() {

        Puntuacion puntuacion = new Puntuacion();

        assertEquals(0, puntuacion.getPuntos());
    }

    @Test
    void pruebaRecuperarNodo() {

        Puntuacion puntuacion = new Puntuacion();

        puntuacion.sumarNodos(1);

        assertEquals(10, puntuacion.getPuntos());
    }

    @Test
    void pruebaRecuperarVariosNodos() {

        Puntuacion puntuacion = new Puntuacion();

        puntuacion.sumarNodos(5);

        assertEquals(50, puntuacion.getPuntos());
    }

    @Test
    void pruebaBonificacionVictoria() {

        Puntuacion puntuacion = new Puntuacion();

        puntuacion.sumarNodos(90);
        puntuacion.bonificarVictoria();

        assertEquals(1400, puntuacion.getPuntos());
    }

    @Test
    void pruebaBonificacionNoDuplicada() {

        Puntuacion puntuacion = new Puntuacion();

        puntuacion.sumarNodos(90);
        puntuacion.bonificarVictoria();
        puntuacion.bonificarVictoria();

        assertEquals(1400, puntuacion.getPuntos());
    }

    @Test
    void pruebaCantidadNegativa() {

        Puntuacion puntuacion = new Puntuacion();

        assertThrows(
                IllegalArgumentException.class,
                () -> puntuacion.sumarNodos(-5));
    }

    @Test
    void pruebaRangoInicial() {

        Puntuacion puntuacion = new Puntuacion();

        assertEquals("Novato digital",
                puntuacion.getRango());
    }

    @Test
    void pruebaRangoMaximo() {

        Puntuacion puntuacion = new Puntuacion();

        puntuacion.sumarNodos(90);
        puntuacion.bonificarVictoria();

        assertEquals("Ghost Protocol",
                puntuacion.getRango());
    }
}
