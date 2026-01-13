package com.boomerang.scoring;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import java.util.List;

/**
 * Strategy interface for different scoring mechanisms in Boomerang Australia.
 * Each scoring category implements this interface.
 */
public interface IScoringStrategy {
    /**
     * Calculates the score for a player's draft according to this scoring rule.
     * 
     * @param player The player whose draft to score
     * @param context Additional context needed for scoring (e.g., round number, game state)
     * @return The score for this category
     */
    int calculateScore(Player player, ScoringContext context);

    /**
     * Returns the name of this scoring category.
     */
    String getCategoryName();

    /**
     * Returns a description of how this category scores points.
     */
    String getDescription();
}
