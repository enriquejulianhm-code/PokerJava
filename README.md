# Poker Deck – Manejo de Excepciones (Tema 10)

Proyecto Java que combina el Deck de Poker con manejo completo de excepciones.

## Excepciones implementadas

| Clase | Tipo | Cuando se lanza |
|-------|------|-----------------|
| `EmptyDeckException` | **Checked** | `head()`, `pick()` o `hand()` sobre deck vacío |
| `InvalidHandSizeException` | **Checked** | `hand()` con menos de 5 cartas |
| `InvalidCardIndexException` | **Unchecked** | `pickByIndex()` con índice inválido |

## Compilar y ejecutar

```bash
javac -encoding UTF-8 -d out src/poker/*.java
java -Dfile.encoding=UTF-8 -cp out poker.Main
```

## Estructura

```
src/poker/
├── Card.java
├── Deck.java
├── EmptyDeckException.java
├── InvalidHandSizeException.java
├── InvalidCardIndexException.java
└── Main.java
```
