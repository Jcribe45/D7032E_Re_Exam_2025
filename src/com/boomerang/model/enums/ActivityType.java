package com.boomerang.model.enums;

/**
 * Represents activity types found on cards in Boomerang Australia.
 * Activities use a tiered scoring system based on count.
 */
public enum ActivityType {
    SWIMMING("Swimming"),
    BUSHWALKING("Bushwalking"),
    INDIGENOUS_CULTURE("Indigenous Culture"),
    SIGHTSEEING("Sightseeing");

    private final String displayName;

    ActivityType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Returns the score for having a certain count of this activity.
     * Scoring table:
     * 1 card = 0 points
     * 2 cards = 2 points
     * 3 cards = 4 points
     * 4 cards = 7 points
     * 5 cards = 10 points
     * 6+ cards = 15 points
     */
    public static int getScoreForCount(int count) {
        switch (count) {
            case 0:
            case 1: return 0;
            case 2: return 2;
            case 3: return 4;
            case 4: return 7;
            case 5: return 10;
            default: return 15; // 6 or more
        }
    }

    /**
     * Parses an activity type from string (case-insensitive).
     * Returns null for empty or unrecognized strings.
     */
    public static ActivityType fromString(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        
        for (ActivityType type : values()) {
            if (type.displayName.equalsIgnoreCase(str.trim())) {
                return type;
            }
        }
        return null;
    }
}
