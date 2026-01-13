package com.boomerang.player;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import java.io.*;
import java.net.Socket;
import java.util.List;
import java.util.Map;

/**
 * Network player implementation for remote players connected via socket.
 * Handles communication between server and remote client.
 */
public class NetworkPlayer implements IPlayer {
    private final Player player;
    private final Socket socket;
    private final ObjectOutputStream output;
    private final ObjectInputStream input;
    
    public NetworkPlayer(Player player, Socket socket) throws IOException {
        this.player = player;
        this.socket = socket;
        
        // IMPORTANT: Create output stream BEFORE input stream to avoid deadlock
        this.output = new ObjectOutputStream(socket.getOutputStream());
        this.output.flush();
        this.input = new ObjectInputStream(socket.getInputStream());
        
        // Send welcome message
        sendMessage("You connected to the server as player " + player.getPlayerId());
    }
    
    @Override
    public Player getPlayer() {
        return player;
    }
    
    @Override
    public Card selectCard() {
        try {
            // Send current state to client
            sendMessage("\n*****************************");
            
            // Show draft if any
            if (player.getDraftSize() > 0) {
                sendMessage("Your current draft:");
                sendMessage(formatCardsForNetwork(player.getDraft()));
            } else {
                sendMessage("You haven't drafted any cards yet");
            }
            
            // Show visited sites if any
            if (!player.getScoreSheet().getVisitedSites().isEmpty()) {
                sendMessage("\nSites from previous rounds:");
                sendMessage(player.getScoreSheet().getVisitedSites().toString());
            }
            
            // Show current hand
            sendMessage("\nYour current hand:");
            sendMessage(formatCardsForNetwork(player.getHand()));
            
            // Prompt for selection
            sendMessage("\nType the letter of the card to draft:");
            
            // Wait for response
            while (true) {
                String response = readMessage();
                if (response == null) {
                    throw new IOException("Connection lost");
                }
                
                String letter = response.trim().toUpperCase();
                Card selected = player.draftCardByLetter(letter);
                
                if (selected != null) {
                    return selected;
                } else {
                    sendMessage("Invalid card letter. Please try again.");
                    sendMessage(formatCardLetters(player.getHand()));
                }
            }
        } catch (Exception e) {
            System.err.println("Error in network player selection: " + e.getMessage());
            // Fallback: select first card
            if (!player.getHand().isEmpty()) {
                Card card = player.getHand().get(0);
                player.draftCard(card);
                return card;
            }
            throw new RuntimeException("Failed to select card", e);
        }
    }
    
    @Override
    public void showDraft() {
        // Already shown during selection
    }
    
    @Override
    public void showOtherPlayers(List<Player> otherPlayers) {
        try {
            sendMessage("\n=== Other Players' Visible Cards ===");
            for (Player other : otherPlayers) {
                if (other.getPlayerId() != player.getPlayerId()) {
                    sendMessage("\nPlayer " + other.getPlayerId() + " has drafted:");
                    if (other.getDraftSize() > 1) {
                        List<Card> visibleCards = other.getDraft().subList(1, other.getDraftSize());
                        sendMessage(formatCardsForNetwork(visibleCards));
                    } else {
                        sendMessage("(No visible cards yet)");
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error showing other players: " + e.getMessage());
        }
    }
    
    @Override
    public void showRoundScore(int roundNumber, Map<String, Integer> scores) {
        try {
            sendMessage("\n********************************");
            sendMessage("Your draft this round:");
            sendMessage(formatCardsForNetwork(player.getDraft()));
            sendMessage("");
            
            sendMessage("=== Round " + roundNumber + " Scoring ===");
            int total = 0;
            for (Map.Entry<String, Integer> entry : scores.entrySet()) {
                sendMessage(String.format("  %s: %d points", entry.getKey(), entry.getValue()));
                total += entry.getValue();
            }
            sendMessage(String.format("Round Total: %d points", total));
            sendMessage(String.format("Game Total: %d points", player.getScoreSheet().getTotalScore()));
        } catch (Exception e) {
            System.err.println("Error showing round score: " + e.getMessage());
        }
    }
    
    @Override
    public void showGameResult(Player winner, int winningScore) {
        try {
            sendMessage("\n================================");
            sendMessage("        GAME OVER!");
            sendMessage("================================");
            sendMessage("The winner is Player " + winner.getPlayerId() + 
                       " with " + winningScore + " points!");
            sendMessage("\nYour final score: " + player.getScoreSheet().getTotalScore());
        } catch (Exception e) {
            System.err.println("Error showing game result: " + e.getMessage());
        }
    }
    
    /**
     * Sends a message to the remote client.
     */
    private void sendMessage(String message) {
        try {
            output.writeObject(message);
            output.flush();
        } catch (IOException e) {
            System.err.println("Error sending message: " + e.getMessage());
        }
    }
    
    /**
     * Reads a message from the remote client.
     */
    private String readMessage() {
        try {
            return (String) input.readObject();
        } catch (Exception e) {
            System.err.println("Error reading message: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Formats cards for network display (simpler format).
     */
    private String formatCardsForNetwork(List<Card> cards) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-25s", "Site [letter] (nr):"));
        for (Card card : cards) {
            sb.append(String.format("%-35s", 
                card.getName() + " [" + card.getLetter() + "] (" + card.getNumber() + ")"));
        }
        sb.append("\n");
        
        sb.append(String.format("%-25s", "Region:"));
        for (Card card : cards) {
            sb.append(String.format("%-35s", card.getRegion().getDisplayName()));
        }
        sb.append("\n");
        
        sb.append(String.format("%-25s", "Collections:"));
        for (Card card : cards) {
            String collection = card.hasCollection() ? 
                card.getCollection().getDisplayName() : "";
            sb.append(String.format("%-35s", collection));
        }
        sb.append("\n");
        
        sb.append(String.format("%-25s", "Animals:"));
        for (Card card : cards) {
            String animal = card.hasAnimal() ? 
                card.getAnimal().getDisplayName() : "";
            sb.append(String.format("%-35s", animal));
        }
        sb.append("\n");
        
        sb.append(String.format("%-25s", "Activities:"));
        for (Card card : cards) {
            String activity = card.hasActivity() ? 
                card.getActivity().getDisplayName() : "";
            sb.append(String.format("%-35s", activity));
        }
        
        return sb.toString();
    }
    
    private String formatCardLetters(List<Card> cards) {
        StringBuilder sb = new StringBuilder();
        sb.append("Available cards: ");
        for (int i = 0; i < cards.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(cards.get(i).getLetter());
        }
        return sb.toString();
    }
    
    /**
     * Closes the network connection.
     */
    public void close() {
        try {
            if (output != null) output.close();
            if (input != null) input.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}
