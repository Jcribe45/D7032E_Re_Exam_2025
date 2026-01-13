package com.boomerang.model;

import java.util.*;

/**
 * Represents a player in the Boomerang Australia game.
 * Manages player's hand, draft, and score sheet.
 */
public class Player {
    private final int playerId;
    private final String name;
    private final List<Card> hand;
    private final List<Card> draft;
    private final ScoreSheet scoreSheet;

    public Player(int playerId, String name) {
        if (playerId < 0) {
            throw new IllegalArgumentException("Player ID must be non-negative");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be empty");
        }
        
        this.playerId = playerId;
        this.name = name.trim();
        this.hand = new ArrayList<>();
        this.draft = new ArrayList<>();
        this.scoreSheet = new ScoreSheet();
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getName() {
        return name;
    }

    /**
     * Gets an unmodifiable view of the player's current hand.
     */
    public List<Card> getHand() {
        return Collections.unmodifiableList(hand);
    }

    /**
     * Gets an unmodifiable view of the player's draft.
     */
    public List<Card> getDraft() {
        return Collections.unmodifiableList(draft);
    }

    /**
     * Gets the player's score sheet.
     */
    public ScoreSheet getScoreSheet() {
        return scoreSheet;
    }

    /**
     * Adds cards to the player's hand.
     */
    public void addToHand(List<Card> cards) {
        hand.addAll(cards);
    }

    /**
     * Adds a single card to the player's hand.
     */
    public void addToHand(Card card) {
        hand.add(card);
    }

    /**
     * Removes a card from hand and adds it to draft.
     * @return true if card was found and moved, false otherwise
     */
    public boolean draftCard(Card card) {
        if (hand.remove(card)) {
            draft.add(card);
            return true;
        }
        return false;
    }

    /**
     * Removes a card from hand by letter.
     * @return the removed card, or null if not found
     */
    public Card draftCardByLetter(String letter) {
        for (Card card : hand) {
            if (card.getLetter().equalsIgnoreCase(letter)) {
                hand.remove(card);
                draft.add(card);
                return card;
            }
        }
        return null;
    }

    /**
     * Clears the player's hand.
     */
    public void clearHand() {
        hand.clear();
    }

    /**
     * Clears the player's draft.
     */
    public void clearDraft() {
        draft.clear();
    }

    /**
     * Checks if player's hand is empty.
     */
    public boolean hasEmptyHand() {
        return hand.isEmpty();
    }

    /**
     * Gets the number of cards in hand.
     */
    public int getHandSize() {
        return hand.size();
    }

    /**
     * Gets the number of cards in draft.
     */
    public int getDraftSize() {
        return draft.size();
    }

    @Override
    public String toString() {
        return String.format("Player %d: %s (Score: %d)", 
            playerId, name, scoreSheet.getTotalScore());
    }
}
