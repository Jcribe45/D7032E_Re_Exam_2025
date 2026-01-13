package com.boomerang.model.enums;

/**
 * Represents animal types found on cards in Boomerang Australia.
 * Each animal type has a point value per pair.
 */
public enum AnimalType {
    KANGAROOS("Kangaroos", 3),
    EMUS("Emus", 4),
    WOMBATS("Wombats", 5),
    KOALAS("Koalas", 7),
    PLATYPUSES("Platypuses", 9);

    private final String displayName;
    private final int pairValue;

    AnimalType(String displayName, int pairValue) {
        this.displayName = displayName;
        this.pairValue = pairValue;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getPairValue() {
        return pairValue;
    }

    /**
     * Parses an animal type from string (case-insensitive).
     * Returns null for empty or unrecognized strings.
     */
    public static AnimalType fromString(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        
        for (AnimalType type : values()) {
            if (type.displayName.equalsIgnoreCase(str.trim())) {
                return type;
            }
        }
        return null;
    }
}
