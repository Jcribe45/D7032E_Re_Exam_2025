package com.boomerang.factory;

import com.boomerang.model.Card;
import com.boomerang.model.enums.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads cards from CSV files.
 * Expected format: Name,Letter,Region,Number,Collection,Animal,Activity
 */
public class CardLoader {
    
    /**
     * Loads cards from a CSV file.
     * @param filename Path to the CSV file
     * @return List of cards
     * @throws IOException if file cannot be read
     */
    public static List<Card> loadFromFile(String filename) throws IOException {
        List<Card> cards = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine(); // Skip header
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                
                String[] parts = line.split(",", -1); // -1 to keep empty trailing fields
                if (parts.length < 7) {
                    System.err.println("Warning: Skipping malformed line: " + line);
                    continue;
                }
                
                try {
                    String name = parts[0].trim();
                    String letter = parts[1].trim();
                    String regionStr = parts[2].trim();
                    int number = Integer.parseInt(parts[3].trim());
                    
                    // Parse region
                    Region region = parseRegion(regionStr);
                    
                    // Parse optional attributes (can be empty)
                    CollectionType collection = CollectionType.fromString(parts[4]);
                    AnimalType animal = AnimalType.fromString(parts[5]);
                    ActivityType activity = ActivityType.fromString(parts[6]);
                    
                    Card card = new Card.Builder()
                        .name(name)
                        .letter(letter)
                        .region(region)
                        .number(number)
                        .collection(collection)
                        .animal(animal)
                        .activity(activity)
                        .build();
                    
                    cards.add(card);
                } catch (Exception e) {
                    System.err.println("Warning: Error parsing line: " + line);
                    System.err.println("  Error: " + e.getMessage());
                }
            }
        }
        
        return cards;
    }
    
    /**
     * Parses a region from its display name.
     */
    private static Region parseRegion(String regionStr) {
        // Try to match by display name
        for (Region region : Region.values()) {
            if (region.getDisplayName().equalsIgnoreCase(regionStr)) {
                return region;
            }
        }
        
        // Handle variations
        if (regionStr.equalsIgnoreCase("New South Whales")) {
            return Region.NEW_SOUTH_WALES;
        }
        
        throw new IllegalArgumentException("Unknown region: " + regionStr);
    }
}
