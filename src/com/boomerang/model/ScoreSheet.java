package com.boomerang.model;

import com.boomerang.model.enums.ActivityType;
import com.boomerang.model.enums.Region;
import java.util.*;

/**
 * Tracks all scores for a player across rounds.
 * Maintains visited sites, completed regions, and scored activities.
 */
public class ScoreSheet {
    private final Map<String, Integer> roundScores; // Round number -> total score
    private final Map<String, Map<String, Integer>> categoryScores; // Round -> Category -> Score
    private final Set<String> visitedSites;
    private final Set<Region> completedRegions;
    private final Set<ActivityType> scoredActivities;
    private int regionBonusTotal;

    public ScoreSheet() {
        this.roundScores = new HashMap<>();
        this.categoryScores = new HashMap<>();
        this.visitedSites = new HashSet<>();
        this.completedRegions = new HashSet<>();
        this.scoredActivities = new HashSet<>();
        this.regionBonusTotal = 0;
    }

    /**
     * Records scores for a round.
     */
    public void recordRoundScore(int roundNumber, Map<String, Integer> scores) {
        String roundKey = "Round " + roundNumber;
        
        // Calculate total for this round
        int roundTotal = scores.values().stream().mapToInt(Integer::intValue).sum();
        roundScores.put(roundKey, roundTotal);
        
        // Store category breakdown
        categoryScores.put(roundKey, new HashMap<>(scores));
    }

    /**
     * Marks a site as visited.
     * @return true if this is a new site, false if already visited
     */
    public boolean visitSite(String siteLetter) {
        return visitedSites.add(siteLetter);
    }

    /**
     * Checks if a site has been visited.
     */
    public boolean hasVisitedSite(String siteLetter) {
        return visitedSites.contains(siteLetter);
    }

    /**
     * Marks a region as completed.
     * @return true if this is newly completed, false if already completed
     */
    public boolean completeRegion(Region region) {
        return completedRegions.add(region);
    }

    /**
     * Checks if a region has been completed.
     */
    public boolean hasCompletedRegion(Region region) {
        return completedRegions.contains(region);
    }

    /**
     * Marks an activity as scored.
     * @return true if this is the first time scoring this activity, false otherwise
     */
    public boolean scoreActivity(ActivityType activity) {
        return scoredActivities.add(activity);
    }

    /**
     * Checks if an activity has already been scored.
     */
    public boolean hasActivityBeenScored(ActivityType activity) {
        return scoredActivities.contains(activity);
    }

    /**
     * Adds region bonus points.
     */
    public void addRegionBonus(int bonus) {
        regionBonusTotal += bonus;
    }

    /**
     * Gets the total score across all rounds including bonuses.
     */
    public int getTotalScore() {
        return roundScores.values().stream().mapToInt(Integer::intValue).sum() 
               + regionBonusTotal;
    }

    /**
     * Gets the score for a specific round.
     */
    public int getRoundScore(int roundNumber) {
        String roundKey = "Round " + roundNumber;
        return roundScores.getOrDefault(roundKey, 0);
    }

    /**
     * Gets all visited sites.
     */
    public Set<String> getVisitedSites() {
        return Collections.unmodifiableSet(visitedSites);
    }

    /**
     * Gets all completed regions.
     */
    public Set<Region> getCompletedRegions() {
        return Collections.unmodifiableSet(completedRegions);
    }

    /**
     * Gets the total Throw & Catch score across all rounds.
     * Used for tiebreaker.
     */
    public int getTotalThrowCatchScore() {
        int total = 0;
        for (Map<String, Integer> roundCategories : categoryScores.values()) {
            total += roundCategories.getOrDefault("Throw and Catch", 0);
        }
        return total;
    }

    /**
     * Returns a formatted score summary.
     */
    public String getSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== SCORE SUMMARY ===\n");
        
        // Round scores
        for (int i = 1; i <= 4; i++) {
            String roundKey = "Round " + i;
            if (roundScores.containsKey(roundKey)) {
                sb.append(String.format("%s: %d points\n", roundKey, roundScores.get(roundKey)));
                
                // Category breakdown
                Map<String, Integer> categories = categoryScores.get(roundKey);
                if (categories != null) {
                    for (Map.Entry<String, Integer> entry : categories.entrySet()) {
                        sb.append(String.format("  %s: %d\n", entry.getKey(), entry.getValue()));
                    }
                }
            }
        }
        
        sb.append(String.format("Region Bonuses: %d points\n", regionBonusTotal));
        sb.append(String.format("TOTAL: %d points\n", getTotalScore()));
        
        return sb.toString();
    }
}
