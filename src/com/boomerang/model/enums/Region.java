package com.boomerang.model.enums;

/**
 * Represents the seven regions of Australia in the Boomerang Australia game.
 * Each region contains 4 tourist sites (cards).
 */
public enum Region {
    WESTERN_AUSTRALIA("Western Australia", "A", "D"),
    NORTHERN_TERRITORY("Northern Territory", "E", "H"),
    QUEENSLAND("Queensland", "I", "L"),
    SOUTH_AUSTRALIA("South Australia", "M", "P"),
    NEW_SOUTH_WALES("New South Wales", "Q", "T"),
    VICTORIA("Victoria", "U", "X"),
    TASMANIA("Tasmania", "Y", "-");

    private final String displayName;
    private final String firstLetter;
    private final String lastLetter;

    Region(String displayName, String firstLetter, String lastLetter) {
        this.displayName = displayName;
        this.firstLetter = firstLetter;
        this.lastLetter = lastLetter;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Determines if a site letter belongs to this region.
     */
    public boolean containsSite(String letter) {
        if (letter == null) return false;
        
        // Handle special characters for Tasmania
        if (this == TASMANIA) {
            return letter.equals("Y") || letter.equals("Z") || 
                   letter.equals("*") || letter.equals("-");
        }
        
        // For other regions, check if letter is within range
        char letterChar = letter.charAt(0);
        char first = firstLetter.charAt(0);
        char last = lastLetter.charAt(0);
        
        return letterChar >= first && letterChar <= last;
    }

    /**
     * Finds the region that contains the given site letter.
     */
    public static Region fromSiteLetter(String letter) {
        for (Region region : values()) {
            if (region.containsSite(letter)) {
                return region;
            }
        }
        throw new IllegalArgumentException("Unknown site letter: " + letter);
    }

    /**
     * Gets the number of sites required to complete a region.
     */
    public int getSitesRequired() {
        return 4;
    }

    /**
     * Gets the bonus points for first completion of this region.
     */
    public int getCompletionBonus() {
        return 3;
    }
}
