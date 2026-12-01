
package buscaminas.modelo;

public class CasillaSegura extends Casilla {

    private static final long serialVersionUID = 1L;

    private int minasAdyacentes;

    public CasillaSegura() {
        super();
        this.minasAdyacentes = 0;
    }

    @Override
    public boolean esMina() {
        return false;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int minasAdyacentes) {
        this.minasAdyacentes = minasAdyacentes;
    }
}
