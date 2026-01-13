package com.boomerang.scoring;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import com.boomerang.model.enums.CollectionType;
import java.util.List;

/**
 * Scoring strategy for Collections category.
 * - Sum the value of all collection items: Leaves=1, Wildflowers=2, Shells=3, Souvenirs=5
 * - If total is 1-7, DOUBLE it
 * - If total is 8+, score as-is (no doubling)
 */
public class CollectionsScoring implements IScoringStrategy {
    
    private static final int DOUBLING_THRESHOLD = 7;
    
    @Override
    public int calculateScore(Player player, ScoringContext context) {
        List<Card> draft = player.getDraft();
        int collectionValue = 0;
        
        // Sum all collection values
        for (Card card : draft) {
            if (card.hasCollection()) {
                collectionValue += card.getCollection().getValue();
            }
        }
        
        // Apply doubling rule
        if (collectionValue >= 1 && collectionValue <= DOUBLING_THRESHOLD) {
            return collectionValue * 2;
        } else if (collectionValue > DOUBLING_THRESHOLD) {
            return collectionValue;
        }
        
        return 0; // No collections
    }

    @Override
    public String getCategoryName() {
        return "Collections";
    }

    @Override
    public String getDescription() {
        return "Sum collection values (Leaves=1, Wildflowers=2, Shells=3, Souvenirs=5). " +
               "If total is 1-7, double it. If 8+, score as-is.";
    }
}
