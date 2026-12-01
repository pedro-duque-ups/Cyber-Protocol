
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import buscaminas.modelo.Casilla;
import buscaminas.modelo.CasillaSegura;
import buscaminas.modelo.CasillaMina;

public class CasillaTest {

    @Test
    void pruebaCasillaInicialmenteCubierta() {
        Casilla casilla = new CasillaSegura();

        assertFalse(casilla.isDescubierta());
        assertFalse(casilla.isMarcada());
    }

    @Test
    void pruebaCasillaSegura() {
        Casilla casilla = new CasillaSegura();

        assertFalse(casilla.esMina());
    }

    @Test
    void pruebaCasillaMina() {
        Casilla casilla = new CasillaMina();

        assertTrue(casilla.esMina());
    }

    @Test
    void pruebaMarcarCasilla() {
        Casilla casilla = new CasillaSegura();

        casilla.marcar();

        assertTrue(casilla.isMarcada());
    }

    @Test
    void pruebaDesmarcarCasilla() {
        Casilla casilla = new CasillaSegura();

        casilla.marcar();
        casilla.desmarcar();

        assertFalse(casilla.isMarcada());
    }

    @Test
    void pruebaDescubrirCasilla() throws Exception {
        Casilla casilla = new CasillaSegura();

        casilla.descubrir();

        assertTrue(casilla.isDescubierta());
    }
}
