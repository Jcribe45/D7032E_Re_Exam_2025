package com.boomerang.player;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import java.util.List;

/**
 * Interface for different types of players (human, bot, network).
 * Enables polymorphic player behavior and testing.
 */
public interface IPlayer {
    /**
     * Gets the underlying Player model.
     */
    Player getPlayer();
    
    /**
     * Prompts this player to select a card from their hand.
     * @return The selected card
     */
    Card selectCard();
    
    /**
     * Notifies the player of their current draft.
     */
    void showDraft();
    
    /**
     * Notifies the player of other players' visible cards.
     */
    void showOtherPlayers(List<Player> otherPlayers);
    
    /**
     * Notifies the player of their round scores.
     */
    void showRoundScore(int roundNumber, java.util.Map<String, Integer> scores);
    
    /**
     * Notifies the player of game results.
     */
    void showGameResult(Player winner, int winningScore);
}
