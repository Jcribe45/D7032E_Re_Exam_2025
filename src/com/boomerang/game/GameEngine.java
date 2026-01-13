package com.boomerang.game;

import com.boomerang.factory.IGameModeFactory;
import com.boomerang.model.Card;
import com.boomerang.model.Deck;
import com.boomerang.model.Player;
import com.boomerang.player.IPlayer;
import com.boomerang.scoring.IScoringStrategy;
import com.boomerang.scoring.ScoringContext;
import java.util.*;
import java.util.concurrent.*;

/**
 * Main game engine that orchestrates the Boomerang game flow.
 * Handles rounds, drafting, and scoring.
 */
public class GameEngine {
    private final IGameModeFactory gameMode;
    private final List<IPlayer> players;
    private final List<IScoringStrategy> scoringStrategies;
    private Deck deck;
    
    public GameEngine(IGameModeFactory gameMode, List<IPlayer> players) {
        if (players == null || players.size() < 2 || players.size() > 4) {
            throw new IllegalArgumentException("Must have 2-4 players");
        }
        
        this.gameMode = gameMode;
        this.players = new ArrayList<>(players);
        this.scoringStrategies = gameMode.createScoringStrategies();
    }
    
    /**
     * Starts and runs the complete game.
     */
    public Player playGame() throws Exception {
        // Create and shuffle deck
        this.deck = gameMode.createDeck();
        
        // Play all rounds
        for (int round = 1; round <= gameMode.getNumberOfRounds(); round++) {
            playRound(round);
        }
        
        // Determine winner
        Player winner = determineWinner();
        
        // Notify all players of results
        for (IPlayer player : players) {
            player.showGameResult(winner, winner.getScoreSheet().getTotalScore());
        }
        
        return winner;
    }
    
    /**
     * Plays a single round of the game.
     */
    private void playRound(int roundNumber) throws Exception {
        // Shuffle and deal cards
        deck.shuffle();
        for (IPlayer player : players) {
            Player p = player.getPlayer();
            p.clearDraft();
            p.clearHand();
            p.addToHand(deck.deal(gameMode.getCardsPerRound()));
        }
        
        // Draft phase - 6 selections with passing, then 1 final card
        for (int draftNum = 0; draftNum < 6; draftNum++) {
            performDraftRound(draftNum);
        }
        
        // Add final card to draft (not selected, just received)
        for (IPlayer player : players) {
            Player p = player.getPlayer();
            if (p.getHandSize() > 0) {
                Card lastCard = p.getHand().get(0);
                p.draftCard(lastCard);
            }
        }
        
        // Scoring phase
        scoreRound(roundNumber);
    }
    
    /**
     * Performs one draft round where all players select and pass cards.
     */
    private void performDraftRound(int draftNum) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(players.size());
        
        try {
            // All players select cards simultaneously
            List<Future<Card>> selections = new ArrayList<>();
            for (IPlayer player : players) {
                Future<Card> future = executor.submit(() -> player.selectCard());
                selections.add(future);
            }
            
            // Wait for all selections to complete
            for (Future<Card> future : selections) {
                future.get(); // Blocks until selection is done
            }
            
            // Pass hands to next/previous player
            passHands(draftNum);
            
            // Show visible cards (after first draft)
            if (draftNum > 0) {
                showVisibleCards();
            }
            
        } finally {
            executor.shutdown();
            executor.awaitTermination(10, TimeUnit.SECONDS);
        }
    }
    
    /**
     * Passes hands between players according to the rules.
     */
    private void passHands(int draftNum) {
        List<List<Card>> hands = new ArrayList<>();
        
        // Collect all current hands
        for (IPlayer player : players) {
            hands.add(new ArrayList<>(player.getPlayer().getHand()));
        }
        
        // Pass hands
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i).getPlayer();
            p.clearHand();
            
            // Determine who gets this player's hand
            int targetIndex;
            if (draftNum < 5) {
                // First 5 drafts: pass to next player
                targetIndex = (i + 1) % players.size();
            } else {
                // 6th draft: pass to previous player
                targetIndex = (i - 1 + players.size()) % players.size();
            }
            
            players.get(targetIndex).getPlayer().addToHand(hands.get(i));
        }
    }
    
    /**
     * Shows all players' visible cards to each other.
     */
    private void showVisibleCards() {
        List<Player> allPlayers = new ArrayList<>();
        for (IPlayer player : players) {
            allPlayers.add(player.getPlayer());
        }
        
        for (IPlayer player : players) {
            player.showOtherPlayers(allPlayers);
        }
    }
    
    /**
     * Scores the round for all players.
     */
    private void scoreRound(int roundNumber) {
        List<Player> allPlayers = new ArrayList<>();
        for (IPlayer player : players) {
            allPlayers.add(player.getPlayer());
        }
        
        ScoringContext context = new ScoringContext(roundNumber, allPlayers);
        
        for (IPlayer player : players) {
            Map<String, Integer> categoryScores = new LinkedHashMap<>();
            
            // Calculate each scoring category
            for (IScoringStrategy strategy : scoringStrategies) {
                int score = strategy.calculateScore(player.getPlayer(), context);
                categoryScores.put(strategy.getCategoryName(), score);
            }
            
            // Record scores
            player.getPlayer().getScoreSheet().recordRoundScore(roundNumber, categoryScores);
            
            // Notify player
            player.showRoundScore(roundNumber, categoryScores);
        }
    }
    
    /**
     * Determines the winner based on total score (with throw & catch tiebreaker).
     */
    private Player determineWinner() {
        Player winner = players.get(0).getPlayer();
        
        for (IPlayer player : players) {
            Player p = player.getPlayer();
            int currentScore = p.getScoreSheet().getTotalScore();
            int winnerScore = winner.getScoreSheet().getTotalScore();
            
            if (currentScore > winnerScore) {
                winner = p;
            } else if (currentScore == winnerScore) {
                // Tiebreaker: most Throw & Catch points
                int currentTiebreaker = p.getScoreSheet().getTotalThrowCatchScore();
                int winnerTiebreaker = winner.getScoreSheet().getTotalThrowCatchScore();
                
                if (currentTiebreaker > winnerTiebreaker) {
                    winner = p;
                }
            }
        }
        
        return winner;
    }
    
    /**
     * Gets all players in the game.
     */
    public List<IPlayer> getPlayers() {
        return Collections.unmodifiableList(players);
    }
}
