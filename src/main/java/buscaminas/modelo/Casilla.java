
package buscaminas.modelo;

import java.io.Serializable;

public abstract class Casilla implements Serializable {

    private static final long serialVersionUID = 1L;

    private boolean descubierta;
    private boolean marcada;

    public Casilla() {
        this.descubierta = false;
        this.marcada = false;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public boolean isMarcada() {
        return marcada;
    }

    public void marcar() {
        if (!descubierta) {
            marcada = true;
        }
    }

    public void desmarcar() {
        marcada = false;
    }

    public void descubrir() {
        if (!marcada) {
            descubierta = true;
        }
    }

    public abstract boolean esMina();
}
