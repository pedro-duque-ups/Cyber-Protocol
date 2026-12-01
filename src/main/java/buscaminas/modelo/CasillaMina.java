
package buscaminas.modelo;

public class CasillaMina extends Casilla {

    private static final long serialVersionUID = 1L;

    public CasillaMina() {
        super();
    }

    @Override
    public boolean esMina() {
        return true;
    }
}
