
package buscaminas.excepciones;

public class EscanerAgotadoException extends Exception {

    private static final long serialVersionUID = 1L;

    public EscanerAgotadoException(String mensaje) {
        super(mensaje);
    }
}
