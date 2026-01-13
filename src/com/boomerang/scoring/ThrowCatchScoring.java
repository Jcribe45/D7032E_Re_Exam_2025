package com.boomerang.scoring;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import java.util.List;

/**
 * Scoring strategy for Throw and Catch category.
 * Score = absolute difference between the first (throw) and last (catch) card numbers.
 */
public class ThrowCatchScoring implements IScoringStrategy {
    
    @Override
    public int calculateScore(Player player, ScoringContext context) {
        List<Card> draft = player.getDraft();
        
        // Need at least 2 cards (throw and catch)
        if (draft.size() < 2) {
            return 0;
        }
        
        Card throwCard = draft.get(0);  // First card drafted (hidden during round)
        Card catchCard = draft.get(draft.size() - 1);  // Last card received
        
        return Math.abs(throwCard.getNumber() - catchCard.getNumber());
    }

    @Override
    public String getCategoryName() {
        return "Throw and Catch";
    }

    @Override
    public String getDescription() {
        return "Score the absolute difference between your first (throw) and last (catch) card numbers";
    }
}
