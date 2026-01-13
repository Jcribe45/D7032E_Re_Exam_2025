package com.boomerang.player;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Bot player implementation with simple random card selection.
 */
public class BotPlayer implements IPlayer {
    private final Player player;
    private final Random random;
    
    public BotPlayer(Player player) {
        this.player = player;
        this.random = new Random();
    }
    
    /**
     * For testing with controlled randomness.
     */
    public BotPlayer(Player player, Random random) {
        this.player = player;
        this.random = random;
    }
    
    @Override
    public Player getPlayer() {
        return player;
    }
    
    @Override
    public Card selectCard() {
        List<Card> hand = player.getHand();
        
        if (hand.isEmpty()) {
            throw new IllegalStateException("Bot has no cards to select");
        }
        
        // Simple strategy: select random card
        int index = random.nextInt(hand.size());
        Card selected = hand.get(index);
        player.draftCard(selected);
        
        return selected;
    }
    
    @Override
    public void showDraft() {
        // Bots don't need to see their draft
    }
    
    @Override
    public void showOtherPlayers(List<Player> otherPlayers) {
        // Bots don't need to see other players
    }
    
    @Override
    public void showRoundScore(int roundNumber, Map<String, Integer> scores) {
        // Bots don't need score notifications
    }
    
    @Override
    public void showGameResult(Player winner, int winningScore) {
        // Bots don't need game result notifications
    }
}
