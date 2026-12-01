
package buscaminas.modelo;

import java.io.Serializable;

import buscaminas.excepciones.EscanerAgotadoException;

public class Escaner implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final int USOS_MAXIMOS = 2;

    private int usosRestantes;

    public Escaner() {
        usosRestantes = USOS_MAXIMOS;
    }

    public int escanear(Tablero tablero, int fila, int columna)
            throws EscanerAgotadoException {

        if (!tablero.esCoordenadaValida(fila, columna)) {

            throw new ArrayIndexOutOfBoundsException(
                    "Coordenada fuera de la red.");
        }

        if (usosRestantes <= 0) {

            throw new EscanerAgotadoException(
                    "Recursos de escaneo agotados.");
        }

        int amenazas = 0;

        for (int f = fila - 1; f <= fila + 1; f++) {

            for (int c = columna - 1;
                    c <= columna + 1; c++) {

                if (tablero.esCoordenadaValida(f, c)) {

                    if (tablero.getCasilla(f, c).esMina()) {
                        amenazas++;
                    }
                }
            }
        }

        usosRestantes--;

        return amenazas;
    }

    public int getUsosRestantes() {
        return usosRestantes;
    }

    public boolean estaDisponible() {
        return usosRestantes > 0;
    }
}
