package poker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/**
 * Clase que representa el deck (mazo) de 52 cartas de poker.
 *
 * Collection Framework:
 *   - LinkedList<Card>   cards   -> almacena y gestiona el orden de las cartas.
 *   - ArrayList<String>  history -> registra el historial de operaciones.
 *
 * Manejo de excepciones (Tema 10):
 *   - EmptyDeckException       -> Checked: deck sin cartas.
 *   - InvalidHandSizeException -> Checked: cartas insuficientes para la mano.
 *   - InvalidCardIndexException-> Unchecked: indice fuera de rango.
 */
public class Deck {

    // Atributo 1 - Collection Framework
    private LinkedList<Card> cards;

    // Atributo 2 - Collection Framework
    private ArrayList<String> history;

    private static final String[] PALOS  = {"Treboles", "Picas", "Corazones", "Diamantes"};
    private static final String[] VALORES = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};
    private static final int HAND_SIZE = 5;

    // ─────────────────────────────────────────────────────────────────────────
    // Constructor
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Inicializa el deck con las 52 cartas de poker.
     */
    public Deck() {
        cards   = new LinkedList<>();
        history = new ArrayList<>();

        for (String palo : PALOS) {
            String color = (palo.equals("Corazones") || palo.equals("Diamantes"))
                           ? "Rojo" : "Negro";
            for (String valor : VALORES) {
                cards.add(new Card(palo, color, valor));
            }
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Metodos del Deck
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Mezcla el deck aleatoriamente.
     * Puede lanzar NullPointerException (Unchecked) si la lista fuese nula,
     * pero se controla en el bloque try-catch.
     */
    public void shuffle() {
        try {
            Collections.shuffle(cards);
            System.out.println("Se mezclo el Deck.");
            history.add("shuffle()");
        } catch (NullPointerException e) {
            // Excepcion no comprobable capturada por precaucion
            System.out.println("[ERROR] No es posible mezclar: el deck es nulo.");
            System.out.println("Detalle: " + e.getMessage());
        } finally {
            System.out.println("[finally] Operacion shuffle() finalizada.");
        }
    }

    /**
     * Extrae la primera carta del deck.
     *
     * @return La primera carta.
     * @throws EmptyDeckException (Checked) si el deck esta vacio.
     */
    public Card head() throws EmptyDeckException {
        try {
            if (cards.isEmpty()) {
                // Lanzamiento intencional de excepcion comprobable
                throw new EmptyDeckException(
                    "No se puede tomar la primera carta: el deck esta vacio.",
                    cards.size()
                );
            }
            Card card = cards.removeFirst();
            history.add("head(): " + card);
            System.out.println(card);
            System.out.println("Quedan " + cards.size());
            return card;

        } finally {
            System.out.println("[finally] Operacion head() finalizada.");
        }
    }

    /**
     * Selecciona y extrae una carta aleatoria del deck.
     *
     * @return Una carta al azar.
     * @throws EmptyDeckException        (Checked)   si el deck esta vacio.
     * @throws InvalidCardIndexException (Unchecked) si el indice generado
     *                                               esta fuera de rango.
     */
    public Card pick() throws EmptyDeckException {
        try {
            if (cards.isEmpty()) {
                throw new EmptyDeckException(
                    "No se puede seleccionar una carta: el deck esta vacio.",
                    cards.size()
                );
            }

            Random random = new Random();
            int index = random.nextInt(cards.size());

            // Validacion extra: excepcion no comprobable si el indice fuera invalido
            if (index < 0 || index >= cards.size()) {
                throw new InvalidCardIndexException(
                    "Indice fuera de rango al intentar pick().",
                    index, cards.size() - 1
                );
            }

            Card card = cards.remove(index);
            history.add("pick(): " + card);
            System.out.println(card);
            System.out.println("Quedan " + cards.size());
            return card;

        } catch (InvalidCardIndexException e) {
            // Captura de la excepcion no comprobable
            System.out.println("[ERROR Unchecked] " + e.getMessage());
            System.out.println("  Indice solicitado : " + e.getIndice());
            System.out.println("  Indice maximo     : " + e.getLimite());
            return null;
        } finally {
            System.out.println("[finally] Operacion pick() finalizada.");
        }
    }

    /**
     * Extrae 5 cartas del deck formando una mano.
     *
     * @return Lista con las 5 cartas de la mano.
     * @throws EmptyDeckException       (Checked) si el deck esta vacio.
     * @throws InvalidHandSizeException (Checked) si hay menos de 5 cartas.
     */
    public List<Card> hand() throws EmptyDeckException, InvalidHandSizeException {
        try {
            if (cards.isEmpty()) {
                throw new EmptyDeckException(
                    "No se puede repartir mano: el deck esta vacio.",
                    cards.size()
                );
            }
            if (cards.size() < HAND_SIZE) {
                throw new InvalidHandSizeException(
                    "No hay suficientes cartas para repartir una mano completa.",
                    cards.size(), HAND_SIZE
                );
            }

            List<Card> hand = new ArrayList<>();
            for (int i = 0; i < HAND_SIZE; i++) {
                Card card = cards.removeFirst();
                hand.add(card);
                System.out.println(card);
            }
            System.out.println("Quedan " + cards.size());
            history.add("hand(): " + hand);
            return hand;

        } finally {
            System.out.println("[finally] Operacion hand() finalizada.");
        }
    }

    /**
     * Extrae una carta por indice especifico.
     * Demuestra el uso de excepcion NO comprobable (Unchecked).
     *
     * @param index Posicion de la carta en el deck (base 0).
     * @return La carta en esa posicion.
     * @throws InvalidCardIndexException (Unchecked) si el indice esta fuera de rango.
     */
    public Card pickByIndex(int index) {
        // No se obliga con throws al ser Unchecked, pero se captura localmente
        try {
            if (index < 0 || index >= cards.size()) {
                throw new InvalidCardIndexException(
                    "El indice " + index + " no es valido para el deck actual.",
                    index, cards.size() - 1
                );
            }
            Card card = cards.remove(index);
            history.add("pickByIndex(" + index + "): " + card);
            System.out.println(card);
            System.out.println("Quedan " + cards.size());
            return card;

        } catch (InvalidCardIndexException e) {
            System.out.println("[ERROR Unchecked] " + e.getMessage());
            System.out.println("  Indice solicitado : " + e.getIndice());
            System.out.println("  Indice maximo     : " + e.getLimite());
            return null;
        } finally {
            System.out.println("[finally] Operacion pickByIndex() finalizada.");
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Utilidades
    // ─────────────────────────────────────────────────────────────────────────

    public int size() { return cards.size(); }

    public ArrayList<String> getHistory() { return history; }
}
