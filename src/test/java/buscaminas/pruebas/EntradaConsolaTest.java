
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Scanner;

import org.junit.jupiter.api.Test;

import buscaminas.controlador.EntradaConsola;
import buscaminas.excepciones.CoordenadaInvalidaException;
import buscaminas.vista.VistaConsola;

public class EntradaConsolaTest {

    private EntradaConsola crearEntrada(String datos) {

        return new EntradaConsola(
                new Scanner(datos),
                new VistaConsola());
    }

    @Test
    void pruebaLeerEntero() {

        EntradaConsola entrada = crearEntrada("5\n");

        assertEquals(5, entrada.leerEntero());
    }

    @Test
    void pruebaEntradaIncorrecta() {

        EntradaConsola entrada =
                crearEntrada("abc\n7\n");

        assertEquals(7, entrada.leerEntero());
    }

    @Test
    void pruebaOpcionFueraDeRango() {

        EntradaConsola entrada =
                crearEntrada("15\n3\n");

        assertEquals(3, entrada.leerOpcion(1, 6));
    }

    @Test
    void pruebaPrimeraCoordenada() throws Exception {

        assertEquals(0,
                EntradaConsola.convertirCoordenada(1, 10));
    }

    @Test
    void pruebaUltimaCoordenada() throws Exception {

        assertEquals(9,
                EntradaConsola.convertirCoordenada(10, 10));
    }

    @Test
    void pruebaCoordenadaInferiorInvalida() {

        assertThrows(
                CoordenadaInvalidaException.class,
                () -> EntradaConsola
                    .convertirCoordenada(0, 10));
    }

    @Test
    void pruebaCoordenadaSuperiorInvalida() {

        assertThrows(
                CoordenadaInvalidaException.class,
                () -> EntradaConsola
                    .convertirCoordenada(11, 10));
    }

    @Test
    void pruebaNombreVacio() {

        EntradaConsola entrada =
                crearEntrada("\nGhost\n");

        assertEquals("Ghost", entrada.leerNombre());
    }

    @Test
    void pruebaConfirmacionPositiva() {

        EntradaConsola entrada = crearEntrada("s\n");

        assertTrue(entrada.confirmar("Continuar"));
    }

    @Test
    void pruebaConfirmacionNegativa() {

        EntradaConsola entrada = crearEntrada("n\n");

        assertFalse(entrada.confirmar("Continuar"));
    }
}
