package com.boomerang.util;

import com.boomerang.model.Card;
import java.util.List;

/**
 * Utility class for formatting card displays.
 */
public class CardFormatter {
    
    private static final int CARDS_PER_ROW = 3; // Display 3 cards per row for readability
    private static final int CARD_WIDTH = 40;   // Width for each card column
    
    /**
     * Formats a list of cards for display in a clean, readable layout.
     */
    public static String formatCards(List<Card> cards) {
        if (cards == null || cards.isEmpty()) {
            return "(No cards)";
        }
        
        StringBuilder sb = new StringBuilder();
        
        // Process cards in rows of CARDS_PER_ROW
        for (int row = 0; row < cards.size(); row += CARDS_PER_ROW) {
            int endIdx = Math.min(row + CARDS_PER_ROW, cards.size());
            List<Card> rowCards = cards.subList(row, endIdx);
            
            // Site name and letter line
            sb.append(String.format("%-25s", "Site [letter] (nr):"));
            for (Card card : rowCards) {
                String cardInfo = String.format("%s [%s] (%d)", 
                    card.getName(), card.getLetter(), card.getNumber());
                sb.append(String.format("%-" + CARD_WIDTH + "s", cardInfo));
            }
            sb.append("\n");
            
            // Region line
            sb.append(String.format("%-25s", "Region:"));
            for (Card card : rowCards) {
                sb.append(String.format("%-" + CARD_WIDTH + "s", card.getRegion().getDisplayName()));
            }
            sb.append("\n");
            
            // Collection line
            sb.append(String.format("%-25s", "Collections:"));
            for (Card card : rowCards) {
                String collection = card.hasCollection() ? 
                    card.getCollection().getDisplayName() : "";
                sb.append(String.format("%-" + CARD_WIDTH + "s", collection));
            }
            sb.append("\n");
            
            // Animal line
            sb.append(String.format("%-25s", "Animals:"));
            for (Card card : rowCards) {
                String animal = card.hasAnimal() ? 
                    card.getAnimal().getDisplayName() : "";
                sb.append(String.format("%-" + CARD_WIDTH + "s", animal));
            }
            sb.append("\n");
            
            // Activity line
            sb.append(String.format("%-25s", "Activities:"));
            for (Card card : rowCards) {
                String activity = card.hasActivity() ? 
                    card.getActivity().getDisplayName() : "";
                sb.append(String.format("%-" + CARD_WIDTH + "s", activity));
            }
            sb.append("\n");
            
            // Add spacing between rows if there are more cards
            if (endIdx < cards.size()) {
                sb.append("\n");
            }
        }
        
        return sb.toString();
    }
    
    /**
     * Creates a simple list of card letters for selection.
     */
    public static String formatCardLetters(List<Card> cards) {
        if (cards == null || cards.isEmpty()) {
            return "(No cards)";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Available cards: ");
        for (int i = 0; i < cards.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(cards.get(i).getLetter());
        }
        return sb.toString();
    }
}
