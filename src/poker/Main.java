package poker;

import java.util.List;

/**
 * Clase principal: demuestra el manejo de excepciones del Deck de Poker.
 *
 * Escenarios cubiertos:
 *   1. Flujo normal (sin excepciones).
 *   2. EmptyDeckException     - Checked: deck vacio en head() y pick().
 *   3. InvalidHandSizeException - Checked: cartas insuficientes en hand().
 *   4. InvalidCardIndexException - Unchecked: indice invalido en pickByIndex().
 */
public class Main {

    public static void main(String[] args) {

        // ─────────────────────────────────────────────────────────────────
        // ESCENARIO 1: Flujo normal
        // ─────────────────────────────────────────────────────────────────
        System.out.println("=".repeat(60));
        System.out.println("ESCENARIO 1: Flujo normal (52 cartas)");
        System.out.println("=".repeat(60));

        Deck deck = new Deck();
        System.out.println("Cartas en el deck: " + deck.size());

        System.out.println("\n--- shuffle() ---");
        deck.shuffle();

        System.out.println("\n--- head() ---");
        try {
            deck.head();
        } catch (EmptyDeckException e) {
            System.out.println("[EXCEPCION Checked] " + e.getMessage());
            System.out.println("Cartas restantes: " + e.getCartasRestantes());
        }

        System.out.println("\n--- pick() ---");
        try {
            deck.pick();
        } catch (EmptyDeckException e) {
            System.out.println("[EXCEPCION Checked] " + e.getMessage());
        }

        System.out.println("\n--- hand() ---");
        try {
            List<Card> mano = deck.hand();
            System.out.println("Mano recibida: " + mano.size() + " cartas.");
        } catch (EmptyDeckException e) {
            System.out.println("[EXCEPCION Checked - EmptyDeck] " + e.getMessage());
        } catch (InvalidHandSizeException e) {
            System.out.println("[EXCEPCION Checked - InvalidHand] " + e.getMessage());
            System.out.println("  Disponibles: " + e.getCartasDisponibles());
            System.out.println("  Solicitadas: " + e.getCartasSolicitadas());
        }

        // ─────────────────────────────────────────────────────────────────
        // ESCENARIO 2: InvalidCardIndexException (Unchecked)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 2: Indice invalido -> InvalidCardIndexException (Unchecked)");
        System.out.println("=".repeat(60));

        System.out.println("\n--- pickByIndex(-1) ---");
        deck.pickByIndex(-1);

        System.out.println("\n--- pickByIndex(9999) ---");
        deck.pickByIndex(9999);

        // ─────────────────────────────────────────────────────────────────
        // ESCENARIO 3: Deck vacio -> EmptyDeckException (Checked)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 3: Deck vacio -> EmptyDeckException (Checked)");
        System.out.println("=".repeat(60));

        // Vaciamos el deck manualmente
        Deck emptyDeck = new Deck();
        try {
            while (emptyDeck.size() > 0) {
                emptyDeck.pick();
            }
        } catch (EmptyDeckException e) {
            System.out.println("[EXCEPCION] " + e.getMessage());
        }
        // Omitimos los finally de cada pick para no saturar la consola;
        // en el bloque siguiente si los veremos.

        System.out.println("\n--- head() en deck vacio ---");
        try {
            emptyDeck.head();
        } catch (EmptyDeckException e) {
            System.out.println("[EXCEPCION Checked] " + e.getMessage());
            System.out.println("Cartas en el deck: " + e.getCartasRestantes());
        }

        System.out.println("\n--- pick() en deck vacio ---");
        try {
            emptyDeck.pick();
        } catch (EmptyDeckException e) {
            System.out.println("[EXCEPCION Checked] " + e.getMessage());
        }

        // ─────────────────────────────────────────────────────────────────
        // ESCENARIO 4: InvalidHandSizeException (Checked)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ESCENARIO 4: Cartas insuficientes -> InvalidHandSizeException (Checked)");
        System.out.println("=".repeat(60));

        Deck smallDeck = new Deck();

        // Dejamos solo 3 cartas
        try {
            while (smallDeck.size() > 3) {
                smallDeck.pick();
            }
        } catch (EmptyDeckException e) {
            System.out.println("[EXCEPCION] " + e.getMessage());
        }

        System.out.println("\nCartas restantes: " + smallDeck.size());
        System.out.println("\n--- hand() con solo 3 cartas ---");
        try {
            smallDeck.hand();
        } catch (EmptyDeckException e) {
            System.out.println("[EXCEPCION Checked - EmptyDeck] " + e.getMessage());
        } catch (InvalidHandSizeException e) {
            System.out.println("[EXCEPCION Checked - InvalidHand] " + e.getMessage());
            System.out.println("  Disponibles : " + e.getCartasDisponibles());
            System.out.println("  Solicitadas : " + e.getCartasSolicitadas());
        }

        // ─────────────────────────────────────────────────────────────────
        // Historial general del deck principal
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n" + "=".repeat(60));
        System.out.println("HISTORIAL DE OPERACIONES (deck principal)");
        System.out.println("=".repeat(60));
        for (String entry : deck.getHistory()) {
            System.out.println("  " + entry);
        }
    }
}
