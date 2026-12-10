package src.monopoly;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Deck<E extends Enum<E>> {
    private final List<E> drawPile = new ArrayList<>();
    private final List<E> discardPile = new ArrayList<>();

    public Deck(E[] cards) {
        drawPile.addAll(Arrays.asList(cards));
        shuffle();
    }

    public E draw() {
        if (drawPile.isEmpty()) {
            reshuffle();
        }
        return drawPile.remove(drawPile.size() - 1);
    }

    public void discard(E card) {
        discardPile.add(card);
    }

    private void shuffle() {
        Collections.shuffle(drawPile);
    }

    private void reshuffle() {
        drawPile.addAll(discardPile);
        discardPile.clear();
        shuffle();
    }
}
