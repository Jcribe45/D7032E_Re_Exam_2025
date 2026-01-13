package com.boomerang.player;

import com.boomerang.io.IInputSource;
import com.boomerang.io.IOutputSink;
import com.boomerang.model.Card;
import com.boomerang.model.Player;
import com.boomerang.util.CardFormatter;
import java.util.List;
import java.util.Map;

/**
 * Human player implementation that interacts via input/output.
 */
public class HumanPlayer implements IPlayer {
    private final Player player;
    private final IInputSource input;
    private final IOutputSink output;
    
    public HumanPlayer(Player player, IInputSource input, IOutputSink output) {
        this.player = player;
        this.input = input;
        this.output = output;
    }
    
    @Override
    public Player getPlayer() {
        return player;
    }
    
    @Override
    public Card selectCard() {
        output.sendBlankLine();
        output.sendLine("*****************************");
        
        // Show current draft
        if (player.getDraftSize() > 0) {
            output.sendLine("Your current draft:");
            output.sendBlankLine();
            output.sendLine(CardFormatter.formatCards(player.getDraft()));
        } else {
            output.sendLine("You haven't drafted any cards yet");
        }
        
        // Show visited sites if any
        if (!player.getScoreSheet().getVisitedSites().isEmpty()) {
            output.sendBlankLine();
            output.sendLine("Sites from previous rounds:");
            output.sendLine(player.getScoreSheet().getVisitedSites().toString());
        }
        
        // Show current hand
        output.sendBlankLine();
        output.sendLine("Your current hand:");
        output.sendLine(CardFormatter.formatCards(player.getHand()));
        
        // Prompt for selection
        output.sendBlankLine();
        output.sendLine("Type the letter of the card to draft:");
        
        while (true) {
            String input = this.input.readLine();
            if (input == null) {
                output.sendLine("Error reading input, please try again");
                continue;
            }
            
            String letter = input.trim().toUpperCase();
            Card selected = player.draftCardByLetter(letter);
            
            if (selected != null) {
                return selected;
            } else {
                output.sendLine("Invalid card letter. Please try again.");
                output.sendLine(CardFormatter.formatCardLetters(player.getHand()));
            }
        }
    }
    
    @Override
    public void showDraft() {
        // Already shown during selection
    }
    
    @Override
    public void showOtherPlayers(List<Player> otherPlayers) {
        output.sendBlankLine();
        output.sendLine("================================");
        output.sendLine("Other Players' Visible Cards");
        output.sendLine("================================");
        
        for (Player other : otherPlayers) {
            if (other.getPlayerId() != player.getPlayerId()) {
                output.sendBlankLine();
                output.sendLine("Player " + other.getPlayerId() + " has drafted:");
                
                // Skip first card (throw card is hidden)
                if (other.getDraftSize() > 1) {
                    List<Card> visibleCards = other.getDraft().subList(1, other.getDraftSize());
                    output.sendLine(CardFormatter.formatCards(visibleCards));
                } else {
                    output.sendLine("(No visible cards yet)");
                }
            }
        }
        output.sendLine("================================");
    }
    
    @Override
    public void showRoundScore(int roundNumber, Map<String, Integer> scores) {
        output.sendBlankLine();
        output.sendLine("================================");
        output.sendLine("Your draft this round:");
        output.sendBlankLine();
        output.sendLine(CardFormatter.formatCards(player.getDraft()));
        output.sendBlankLine();
        
        output.sendLine("================================");
        output.sendLine("Round " + roundNumber + " Scoring");
        output.sendLine("================================");
        int total = 0;
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            output.sendLine(String.format("  %-25s: %3d points", entry.getKey(), entry.getValue()));
            total += entry.getValue();
        }
        output.sendLine("--------------------------------");
        output.sendLine(String.format("  %-25s: %3d points", "Round Total", total));
        output.sendLine(String.format("  %-25s: %3d points", "Game Total", player.getScoreSheet().getTotalScore()));
        output.sendLine("================================");
    }
    
    @Override
    public void showGameResult(Player winner, int winningScore) {
        output.sendBlankLine();
        output.sendLine("================================");
        output.sendLine("        GAME OVER!");
        output.sendLine("================================");
        output.sendLine("The winner is Player " + winner.getPlayerId() + 
                       " with " + winningScore + " points!");
        output.sendBlankLine();
        output.sendLine("Your final score: " + player.getScoreSheet().getTotalScore());
        output.sendLine("\nFinal Score Sheet:");
        output.sendLine(player.getScoreSheet().getSummary());
    }
}
