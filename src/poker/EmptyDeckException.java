package poker;

/**
 * Excepcion COMPROBABLE (Checked Exception).
 *
 * Se lanza cuando se intenta realizar una operacion sobre un deck vacio.
 * Al extender Exception (y no RuntimeException) el compilador obliga
 * a declararla con throws y capturarla con try-catch.
 */
public class EmptyDeckException extends Exception {

    private int cartasRestantes;

    public EmptyDeckException(String message, int cartasRestantes) {
        super(message);
        this.cartasRestantes = cartasRestantes;
    }

    public int getCartasRestantes() {
        return cartasRestantes;
    }
}
