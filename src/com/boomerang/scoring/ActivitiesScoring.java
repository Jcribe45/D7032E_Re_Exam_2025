package com.boomerang.scoring;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import com.boomerang.model.ScoreSheet;
import com.boomerang.model.enums.ActivityType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scoring strategy for Activities category.
 * - Player chooses ONE activity type to score each round
 * - Count how many of that activity are in the draft
 * - Score according to tiered system: 1=0, 2=2, 3=4, 4=7, 5=10, 6+=15
 * - Each activity type can only be scored ONCE per game (across all rounds)
 */
public class ActivitiesScoring implements IScoringStrategy {
    
    @Override
    public int calculateScore(Player player, ScoringContext context) {
        List<Card> draft = player.getDraft();
        ScoreSheet scoreSheet = player.getScoreSheet();
        
        // Count each activity type in the draft
        Map<ActivityType, Integer> activityCounts = new HashMap<>();
        for (Card card : draft) {
            if (card.hasActivity()) {
                ActivityType activity = card.getActivity();
                activityCounts.put(activity, activityCounts.getOrDefault(activity, 0) + 1);
            }
        }
        
        // Find the best activity to score (that hasn't been scored yet)
        int bestScore = 0;
        ActivityType bestActivity = null;
        
        for (Map.Entry<ActivityType, Integer> entry : activityCounts.entrySet()) {
            ActivityType activity = entry.getKey();
            int count = entry.getValue();
            
            // Can only score if not already scored in a previous round
            if (!scoreSheet.hasActivityBeenScored(activity)) {
                int score = ActivityType.getScoreForCount(count);
                if (score > bestScore) {
                    bestScore = score;
                    bestActivity = activity;
                }
            }
        }
        
        // Mark the chosen activity as scored
        if (bestActivity != null) {
            scoreSheet.scoreActivity(bestActivity);
        }
        
        return bestScore;
    }

    @Override
    public String getCategoryName() {
        return "Activities";
    }

    @Override
    public String getDescription() {
        return "Choose one activity to score per round (each activity can only be scored once per game). " +
               "Scoring: 1 card=0, 2=2, 3=4, 4=7, 5=10, 6+=15 points.";
    }
}
