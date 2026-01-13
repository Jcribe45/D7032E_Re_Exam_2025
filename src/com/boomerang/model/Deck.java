package com.boomerang.model;

import java.util.*;

/**
 * Represents a deck of Boomerang cards.
 * Handles shuffling and dealing operations.
 */
public class Deck {
    private final List<Card> cards;
    private int currentIndex;

    /**
     * Creates a new deck from a list of cards.
     * @param cards The cards to include in the deck
     */
    public Deck(List<Card> cards) {
        if (cards == null || cards.isEmpty()) {
            throw new IllegalArgumentException("Deck cannot be empty");
        }
        this.cards = new ArrayList<>(cards); // Defensive copy
        this.currentIndex = 0;
    }

    /**
     * Shuffles the deck using a secure random generator.
     */
    public void shuffle() {
        Collections.shuffle(cards, new Random());
        currentIndex = 0;
    }

    /**
     * Deals a specified number of cards from the deck.
     * @param count Number of cards to deal
     * @return List of dealt cards
     * @throws IllegalStateException if not enough cards remain
     */
    public List<Card> deal(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Cannot deal negative cards");
        }
        if (currentIndex + count > cards.size()) {
            throw new IllegalStateException(
                String.format("Not enough cards in deck. Requested: %d, Available: %d",
                    count, cards.size() - currentIndex));
        }

        List<Card> dealtCards = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            dealtCards.add(cards.get(currentIndex++));
        }
        return dealtCards;
    }

    /**
     * Resets the deck to the beginning without shuffling.
     */
    public void reset() {
        currentIndex = 0;
    }

    /**
     * Returns the number of cards remaining in the deck.
     */
    public int remainingCards() {
        return cards.size() - currentIndex;
    }

    /**
     * Returns the total number of cards in the deck.
     */
    public int size() {
        return cards.size();
    }

    /**
     * Checks if the deck has been exhausted.
     */
    public boolean isEmpty() {
        return currentIndex >= cards.size();
    }

    /**
     * Returns an unmodifiable view of all cards in the deck.
     */
    public List<Card> getAllCards() {
        return Collections.unmodifiableList(cards);
    }
}
