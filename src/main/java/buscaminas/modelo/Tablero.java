
package buscaminas.modelo;

import java.io.Serializable;
import java.util.Random;

import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CasillaMarcadaException;

public class Tablero implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final int FILAS = 10;
    private static final int COLUMNAS = 10;
    private static final int MINAS = 10;

    private final Casilla[][] casillas;

    private boolean primerMovimiento;
    private boolean derrota;
    private int casillasDescubiertas;

    public Tablero() {

        casillas = new Casilla[FILAS][COLUMNAS];

        primerMovimiento = true;
        derrota = false;
        casillasDescubiertas = 0;

        inicializarTablero();
        colocarMinas();
        calcularMinasAdyacentes();
    }

    // Inicializar los nodos de la red.
    private void inicializarTablero() {

        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0;
                    columna < COLUMNAS; columna++) {

                casillas[fila][columna] =
                        new CasillaSegura();
            }
        }
    }

    // Distribuir las amenazas.
    private void colocarMinas() {

        Random random = new Random();
        int colocadas = 0;

        while (colocadas < MINAS) {

            int fila = random.nextInt(FILAS);
            int columna = random.nextInt(COLUMNAS);

            if (!casillas[fila][columna].esMina()) {

                casillas[fila][columna] =
                        new CasillaMina();

                colocadas++;
            }
        }
    }

    // Calcular las amenazas adyacentes.
    private void calcularMinasAdyacentes() {

        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0;
                    columna < COLUMNAS; columna++) {

                Casilla casilla = casillas[fila][columna];

                if (casilla instanceof CasillaSegura segura) {

                    segura.setMinasAdyacentes(
                            contarMinasAdyacentes(
                                    fila, columna));
                }
            }
        }
    }

    private int contarMinasAdyacentes(
            int fila, int columna) {

        int cantidad = 0;

        for (int f = fila - 1; f <= fila + 1; f++) {
            for (int c = columna - 1;
                    c <= columna + 1; c++) {

                if (f == fila && c == columna) {
                    continue;
                }

                if (esCoordenadaValida(f, c)
                        && casillas[f][c].esMina()) {

                    cantidad++;
                }
            }
        }

        return cantidad;
    }

    // Validar las coordenadas.
    public boolean esCoordenadaValida(
            int fila, int columna) {

        return fila >= 0 && fila < FILAS
                && columna >= 0
                && columna < COLUMNAS;
    }

    public Casilla getCasilla(int fila, int columna) {

        if (!esCoordenadaValida(fila, columna)) {

            throw new ArrayIndexOutOfBoundsException(
                    "Coordenada fuera de la red.");
        }

        return casillas[fila][columna];
    }

    // Proteccion del primer movimiento.
    private void reubicarMina(int fila, int columna) {

        Random random = new Random();

        int nuevaFila;
        int nuevaColumna;

        do {

            nuevaFila = random.nextInt(FILAS);
            nuevaColumna = random.nextInt(COLUMNAS);

        } while (casillas[nuevaFila][nuevaColumna].esMina());

        boolean estabaMarcada =
                casillas[nuevaFila][nuevaColumna].isMarcada();

        casillas[nuevaFila][nuevaColumna] =
                new CasillaMina();

        if (estabaMarcada) {
            casillas[nuevaFila][nuevaColumna].marcar();
        }

        casillas[fila][columna] = new CasillaSegura();

        calcularMinasAdyacentes();
    }

    // Explorar un nodo de la red.
    public void descubrirCasilla(int fila, int columna)
            throws CasillaYaDescubiertaException,
                   CasillaMarcadaException {

        Casilla casilla = getCasilla(fila, columna);

        if (derrota || hayVictoria()) {

            throw new IllegalStateException(
                    "La operacion ha finalizado.");
        }

        if (casilla.isDescubierta()) {

            throw new CasillaYaDescubiertaException(
                    "Nodo previamente recuperado.");
        }

        if (casilla.isMarcada()) {

            throw new CasillaMarcadaException(
                    "Nodo protegido por cortafuegos.");
        }

        if (primerMovimiento) {

            if (casilla.esMina()) {
                reubicarMina(fila, columna);
            }

            primerMovimiento = false;

            casilla = getCasilla(fila, columna);
        }

        if (casilla.esMina()) {

            casilla.descubrir();
            derrota = true;

            return;
        }

        descubrirRecursivamente(fila, columna);
    }

    // Recuperacion automatica de nodos seguros.
    private void descubrirRecursivamente(
            int fila, int columna) {

        if (!esCoordenadaValida(fila, columna)) {
            return;
        }

        Casilla casilla = casillas[fila][columna];

        if (casilla.isDescubierta()
                || casilla.isMarcada()
                || casilla.esMina()) {

            return;
        }

        casilla.descubrir();
        casillasDescubiertas++;

        if (casilla instanceof CasillaSegura segura
                && segura.getMinasAdyacentes() == 0) {

            for (int f = fila - 1; f <= fila + 1; f++) {

                for (int c = columna - 1;
                        c <= columna + 1; c++) {

                    if (f != fila || c != columna) {

                        descubrirRecursivamente(f, c);
                    }
                }
            }
        }
    }

    // Comprobar victoria.
    public boolean hayVictoria() {

        return !derrota &&
                casillasDescubiertas ==
                (FILAS * COLUMNAS) - MINAS;
    }

    // Comprobar derrota.
    public boolean hayDerrota() {
        return derrota;
    }

    public boolean isPrimerMovimiento() {
        return primerMovimiento;
    }

    public int getCasillasDescubiertas() {
        return casillasDescubiertas;
    }

    public int getFilas() {
        return FILAS;
    }

    public int getColumnas() {
        return COLUMNAS;
    }

    public int getCantidadMinas() {
        return MINAS;
    }
}
