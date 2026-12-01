
package buscaminas.modelo;

import java.io.Serializable;

import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.EscanerAgotadoException;
import java.util.UUID;
public class Partida implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String jugador;
    private final Tablero tablero;
    private final Escaner escaner;
    private final Cortafuegos cortafuegos;
    private final Puntuacion puntuacion;
    private final Cronometro cronometro;
    private final UUID id = UUID.randomUUID();

    public Partida(String jugador) {

        if (jugador == null || jugador.isBlank()) {

            throw new IllegalArgumentException(
                    "El nombre del jugador es obligatorio.");
        }

        this.jugador = jugador.trim();

        tablero = new Tablero();
        escaner = new Escaner();
        cortafuegos = new Cortafuegos();
        puntuacion = new Puntuacion();
        cronometro = new Cronometro();
    }

    // Explorar un nodo.
    public void explorar(int fila, int columna)
            throws CasillaYaDescubiertaException,
                   CasillaMarcadaException {

        verificarPartidaActiva();

        int nodosAnteriores =
                tablero.getCasillasDescubiertas();

        tablero.descubrirCasilla(fila, columna);

        cronometro.iniciar();

        int nodosNuevos =
                tablero.getCasillasDescubiertas()
                - nodosAnteriores;

        puntuacion.sumarNodos(nodosNuevos);

        if (tablero.hayVictoria()) {

            puntuacion.bonificarVictoria();
        }

        if (haFinalizado()) {

            cronometro.detener();
        }
    }

    // Colocar o retirar un cortafuegos.
    public void marcar(int fila, int columna)
            throws CasillaYaDescubiertaException {

        verificarPartidaActiva();

        cortafuegos.alternar(tablero, fila, columna);
    }

    // Escanear amenazas cercanas.
    public int escanear(int fila, int columna)
            throws EscanerAgotadoException {

        verificarPartidaActiva();

        if (tablero.isPrimerMovimiento()) {

            throw new IllegalStateException(
                    "Primero debes explorar un nodo.");
        }

        return escaner.escanear(
                tablero, fila, columna);
    }

    // Verificar que la partida no haya terminado.
    private void verificarPartidaActiva() {

        if (haFinalizado()) {

            throw new IllegalStateException(
                    "La operacion ha finalizado.");
        }
    }

    // Comprobar el estado de la partida.
    public boolean haFinalizado() {

        return tablero.hayVictoria()
                || tablero.hayDerrota();
    }

    // Pausar la partida.
    public void pausar() {

        cronometro.detener();
    }

    // Reanudar la partida.
    public void reanudar() {

        if (!haFinalizado()
                && !tablero.isPrimerMovimiento()) {

            cronometro.iniciar();
        }
    }

    public String getJugador() {
        return jugador;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Escaner getEscaner() {
        return escaner;
    }

    public Cortafuegos getCortafuegos() {
        return cortafuegos;
    }

    public Puntuacion getPuntuacion() {
        return puntuacion;
    }

    public Cronometro getCronometro() {
        return cronometro;
    }
    public UUID getId() {
        return id;
    }
}
