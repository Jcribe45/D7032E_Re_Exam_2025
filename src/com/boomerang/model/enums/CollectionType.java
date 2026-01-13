package com.boomerang.model.enums;

/**
 * Represents collection items found on cards in Boomerang Australia.
 * Each collection type has a point value.
 */
public enum CollectionType {
    LEAVES("Leaves", 1),
    WILDFLOWERS("Wildflowers", 2),
    SHELLS("Shells", 3),
    SOUVENIRS("Souvenirs", 5);

    private final String displayName;
    private final int value;

    CollectionType(String displayName, int value) {
        this.displayName = displayName;
        this.value = value;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getValue() {
        return value;
    }

    /**
     * Parses a collection type from string (case-insensitive).
     * Returns null for empty or unrecognized strings.
     */
    public static CollectionType fromString(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        
        for (CollectionType type : values()) {
            if (type.displayName.equalsIgnoreCase(str.trim())) {
                return type;
            }
        }
        return null;
    }
}
