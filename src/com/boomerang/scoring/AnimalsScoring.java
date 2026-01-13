package com.boomerang.scoring;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import com.boomerang.model.enums.AnimalType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scoring strategy for Animals category.
 * - Count matching pairs of animals
 * - Each animal type has a value: Kangaroos=3, Emus=4, Wombats=5, Koalas=7, Platypuses=9
 * - Score = (number of pairs) * (animal value)
 * - Odd animals don't score (need pairs)
 */
public class AnimalsScoring implements IScoringStrategy {
    
    @Override
    public int calculateScore(Player player, ScoringContext context) {
        List<Card> draft = player.getDraft();
        
        // Count each animal type
        Map<AnimalType, Integer> animalCounts = new HashMap<>();
        for (Card card : draft) {
            if (card.hasAnimal()) {
                AnimalType animal = card.getAnimal();
                animalCounts.put(animal, animalCounts.getOrDefault(animal, 0) + 1);
            }
        }
        
        // Calculate score from pairs
        int score = 0;
        for (Map.Entry<AnimalType, Integer> entry : animalCounts.entrySet()) {
            AnimalType animal = entry.getKey();
            int count = entry.getValue();
            int pairs = count / 2;  // Integer division gives number of pairs
            
            score += pairs * animal.getPairValue();
        }
        
        return score;
    }

    @Override
    public String getCategoryName() {
        return "Animals";
    }

    @Override
    public String getDescription() {
        return "Score points for matching pairs of animals. " +
               "Kangaroos=3, Emus=4, Wombats=5, Koalas=7, Platypuses=9 per pair.";
    }
}
