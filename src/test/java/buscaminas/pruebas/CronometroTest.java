
package buscaminas.pruebas;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import buscaminas.modelo.Cronometro;

public class CronometroTest {

    @Test
    void pruebaTiempoInicial() {

        Cronometro cronometro = new Cronometro();

        assertEquals(0, cronometro.getSegundos());
        assertFalse(cronometro.isActivo());
    }

    @Test
    void pruebaIniciarCronometro() {

        Cronometro cronometro = new Cronometro();

        cronometro.iniciar();

        assertTrue(cronometro.isActivo());
    }

    @Test
    void pruebaDetenerCronometro() {

        Cronometro cronometro = new Cronometro();

        cronometro.iniciar();
        cronometro.detener();

        assertFalse(cronometro.isActivo());
    }

    @Test
    void pruebaReiniciarCronometro() {

        Cronometro cronometro = new Cronometro();

        cronometro.iniciar();
        cronometro.detener();
        cronometro.reiniciar();

        assertEquals(0, cronometro.getSegundos());
        assertFalse(cronometro.isActivo());
    }

    @Test
    void pruebaFormatoInicial() {

        Cronometro cronometro = new Cronometro();

        assertEquals("00:00:00",
                cronometro.getTiempoFormateado());
    }

    @Test
    void pruebaReanudarCronometro() {

        Cronometro cronometro = new Cronometro();

        cronometro.iniciar();
        cronometro.detener();
        cronometro.iniciar();

        assertTrue(cronometro.isActivo());
    }

    @Test
    void pruebaFormatoTiempo() {

        assertEquals("01:01:01",
                Cronometro.formatearTiempo(3661));
    }
}
