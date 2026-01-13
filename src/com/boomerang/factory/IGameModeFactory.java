package com.boomerang.factory;

import com.boomerang.model.Deck;
import com.boomerang.scoring.IScoringStrategy;
import java.util.List;

/**
 * Factory interface for creating game mode-specific components.
 * Enables extensibility for future variants (Europe, USA).
 */
public interface IGameModeFactory {
    /**
     * Creates a deck of cards for this game mode.
     */
    Deck createDeck() throws Exception;
    
    /**
     * Creates the scoring strategies for this game mode.
     */
    List<IScoringStrategy> createScoringStrategies();
    
    /**
     * Returns the name of this game mode.
     */
    String getGameModeName();
    
    /**
     * Returns the number of rounds to play.
     */
    int getNumberOfRounds();
    
    /**
     * Returns the number of cards dealt per round.
     */
    int getCardsPerRound();
}
