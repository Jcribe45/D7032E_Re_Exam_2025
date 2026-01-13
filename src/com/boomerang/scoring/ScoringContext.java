package com.boomerang.scoring;

import com.boomerang.model.Player;
import com.boomerang.model.enums.Region;
import java.util.*;

/**
 * Context object that provides additional information to scoring strategies.
 * This allows strategies to access game state without tight coupling.
 */
public class ScoringContext {
    private final int roundNumber;
    private final List<Player> allPlayers;
    private final Set<Region> regionsCompletedThisRound;

    public ScoringContext(int roundNumber, List<Player> allPlayers) {
        this.roundNumber = roundNumber;
        this.allPlayers = new ArrayList<>(allPlayers);
        this.regionsCompletedThisRound = new HashSet<>();
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public List<Player> getAllPlayers() {
        return Collections.unmodifiableList(allPlayers);
    }

    /**
     * Marks a region as completed this round.
     */
    public void markRegionCompleted(Region region) {
        regionsCompletedThisRound.add(region);
    }

    /**
     * Checks if a region was completed by any player this round.
     */
    public boolean wasRegionCompletedThisRound(Region region) {
        return regionsCompletedThisRound.contains(region);
    }

    /**
     * Gets all regions completed this round.
     */
    public Set<Region> getRegionsCompletedThisRound() {
        return Collections.unmodifiableSet(regionsCompletedThisRound);
    }
}
