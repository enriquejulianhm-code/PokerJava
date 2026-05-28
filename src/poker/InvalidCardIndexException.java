package poker;

/**
 * Excepcion NO COMPROBABLE (Unchecked Exception).
 *
 * Se lanza cuando se solicita una carta en un indice fuera
 * del rango valido del deck.
 * Extiende RuntimeException: no obliga al compilador a
 * declararla ni capturarla, pero se recomienda manejarla.
 */
public class InvalidCardIndexException extends RuntimeException {

    private int indice;
    private int limite;

    public InvalidCardIndexException(String message, int indice, int limite) {
        super(message);
        this.indice = indice;
        this.limite = limite;
    }

    public int getIndice() { return indice; }
    public int getLimite() { return limite; }
}
