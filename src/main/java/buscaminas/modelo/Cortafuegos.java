
package buscaminas.modelo;

import java.io.Serializable;

import buscaminas.excepciones.CasillaYaDescubiertaException;

public class Cortafuegos implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final int LIMITE = 10;

    private int disponibles;

    public Cortafuegos() {
        disponibles = LIMITE;
    }

    // Colocar o retirar un cortafuegos.
    public void alternar(Tablero tablero, int fila, int columna)
            throws CasillaYaDescubiertaException {

        Casilla casilla = tablero.getCasilla(fila, columna);

        if (casilla.isDescubierta()) {

            throw new CasillaYaDescubiertaException(
                    "No se puede proteger un nodo recuperado.");
        }

        if (casilla.isMarcada()) {

            casilla.desmarcar();
            disponibles++;

        } else {

            if (disponibles <= 0) {

                throw new IllegalStateException(
                        "No quedan cortafuegos disponibles.");
            }

            casilla.marcar();
            disponibles--;
        }
    }

    public int getDisponibles() {
        return disponibles;
    }

    public int getUtilizados() {
        return LIMITE - disponibles;
    }

    public int getLimite() {
        return LIMITE;
    }
}
