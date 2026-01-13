package com.boomerang.scoring;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import com.boomerang.model.ScoreSheet;
import com.boomerang.model.enums.Region;
import java.util.*;

/**
 * Scoring strategy for Tourist Sites category.
 * - Score 1 point for each NEW site visited
 * - Score 3 bonus points for being first to complete a region
 * - If multiple players complete a region simultaneously, all get the bonus
 */
public class TouristSitesScoring implements IScoringStrategy {
    
    @Override
    public int calculateScore(Player player, ScoringContext context) {
        int score = 0;
        ScoreSheet scoreSheet = player.getScoreSheet();
        List<Card> draft = player.getDraft();
        
        // Track which sites are new this round
        Set<String> newSites = new HashSet<>();
        
        for (Card card : draft) {
            String letter = card.getLetter();
            if (scoreSheet.visitSite(letter)) {
                // This is a new site
                newSites.add(letter);
                score += 1;
            }
        }
        
        // Check for region completion
        // Need to check all regions to see if this player completed any
        for (Region region : Region.values()) {
            if (!scoreSheet.hasCompletedRegion(region) && 
                isRegionComplete(player, region)) {
                
                // This player completed the region
                if (!context.wasRegionCompletedThisRound(region)) {
                    // First to complete (or simultaneous completion handled by checking all players at once)
                    context.markRegionCompleted(region);
                }
                
                scoreSheet.completeRegion(region);
                int bonus = region.getCompletionBonus();
                scoreSheet.addRegionBonus(bonus);
                
                // Note: Bonus is tracked separately in score sheet, not added to round score
                // This matches the original implementation
            }
        }
        
        return score;
    }

    /**
     * Checks if a player has completed a region by collecting all 4 sites.
     */
    private boolean isRegionComplete(Player player, Region region) {
        Set<String> sitesInRegion = new HashSet<>();
        ScoreSheet scoreSheet = player.getScoreSheet();
        
        // Count visited sites in this region
        for (String visitedSite : scoreSheet.getVisitedSites()) {
            try {
                Region siteRegion = Region.fromSiteLetter(visitedSite);
                if (siteRegion == region) {
                    sitesInRegion.add(visitedSite);
                }
            } catch (IllegalArgumentException e) {
                // Ignore invalid site letters
            }
        }
        
        return sitesInRegion.size() >= region.getSitesRequired();
    }

    @Override
    public String getCategoryName() {
        return "Tourist Sites";
    }

    @Override
    public String getDescription() {
        return "Score 1 point per new site visited. " +
               "Get 3 bonus points for first to complete a region (all 4 sites)";
    }
}
