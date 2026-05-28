package poker;

/**
 * Excepcion COMPROBABLE (Checked Exception).
 *
 * Se lanza cuando no hay suficientes cartas en el deck
 * para repartir una mano completa de 5 cartas.
 * Extiende Exception para forzar su declaracion y captura.
 */
public class InvalidHandSizeException extends Exception {

    private int cartasDisponibles;
    private int cartasSolicitadas;

    public InvalidHandSizeException(String message,
                                    int cartasDisponibles,
                                    int cartasSolicitadas) {
        super(message);
        this.cartasDisponibles = cartasDisponibles;
        this.cartasSolicitadas = cartasSolicitadas;
    }

    public int getCartasDisponibles() { return cartasDisponibles; }
    public int getCartasSolicitadas() { return cartasSolicitadas; }
}
