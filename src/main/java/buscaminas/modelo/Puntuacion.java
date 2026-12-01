
package buscaminas.modelo;

import java.io.Serializable;

public class Puntuacion implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final int PUNTOS_POR_NODO = 10;
    private static final int BONIFICACION_VICTORIA = 500;
    private static final int MAXIMO_NODOS = 90;

    private int puntos;
    private int nodosRecuperados;
    private boolean victoriaBonificada;

    public Puntuacion() {

        puntos = 0;
        nodosRecuperados = 0;
        victoriaBonificada = false;
    }

    // Sumar puntos por nodos recuperados.
    public void sumarNodos(int cantidad) {

        if (cantidad < 0) {

            throw new IllegalArgumentException(
                    "La cantidad no puede ser negativa.");
        }

        if (cantidad > MAXIMO_NODOS - nodosRecuperados) {

            throw new IllegalArgumentException(
                    "Se ha superado el limite de nodos.");
        }

        nodosRecuperados += cantidad;
        puntos += cantidad * PUNTOS_POR_NODO;
    }

    // Otorgar bonificacion por victoria.
    public void bonificarVictoria() {

        if (!victoriaBonificada
                && nodosRecuperados == MAXIMO_NODOS) {

            puntos += BONIFICACION_VICTORIA;
            victoriaBonificada = true;
        }
    }

    // Determinar el rango del jugador.
    public String getRango() {

        if (puntos >= 1000) {
            return "Ghost Protocol";

        } else if (puntos >= 700) {
            return "Cyber Elite";

        } else if (puntos >= 400) {
            return "Hacker avanzado";

        } else if (puntos >= 200) {
            return "Operador de red";

        } else {
            return "Novato digital";
        }
    }

    public int getPuntos() {
        return puntos;
    }

    public int getNodosRecuperados() {
        return nodosRecuperados;
    }

    public boolean isVictoriaBonificada() {
        return victoriaBonificada;
    }
}
