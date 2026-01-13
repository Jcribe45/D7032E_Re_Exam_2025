package com.boomerang.model;

import com.boomerang.model.enums.*;
import java.util.Objects;

/**
 * Immutable value object representing a Boomerang Australia card.
 * Each card represents a tourist site with associated attributes.
 */
public final class Card {
    private final String name;
    private final String letter;
    private final Region region;
    private final int number;
    private final CollectionType collection;
    private final AnimalType animal;
    private final ActivityType activity;

    /**
     * Creates a new Card. Use CardBuilder for more convenient construction.
     */
    public Card(String name, String letter, Region region, int number,
                CollectionType collection, AnimalType animal, ActivityType activity) {
        // Validation
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Card name cannot be null or empty");
        }
        if (letter == null || letter.trim().isEmpty()) {
            throw new IllegalArgumentException("Card letter cannot be null or empty");
        }
        if (region == null) {
            throw new IllegalArgumentException("Card region cannot be null");
        }
        if (number < 1 || number > 7) {
            throw new IllegalArgumentException("Card number must be between 1 and 7");
        }

        this.name = name.trim();
        this.letter = letter.trim().toUpperCase();
        this.region = region;
        this.number = number;
        this.collection = collection; // Can be null
        this.animal = animal;         // Can be null
        this.activity = activity;     // Can be null
    }

    // Getters only - no setters (immutable)
    public String getName() {
        return name;
    }

    public String getLetter() {
        return letter;
    }

    public Region getRegion() {
        return region;
    }

    public int getNumber() {
        return number;
    }

    public CollectionType getCollection() {
        return collection;
    }

    public AnimalType getAnimal() {
        return animal;
    }

    public ActivityType getActivity() {
        return activity;
    }

    public boolean hasCollection() {
        return collection != null;
    }

    public boolean hasAnimal() {
        return animal != null;
    }

    public boolean hasActivity() {
        return activity != null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Card)) return false;
        Card card = (Card) o;
        return number == card.number &&
               Objects.equals(letter, card.letter) &&
               Objects.equals(name, card.name) &&
               region == card.region &&
               collection == card.collection &&
               animal == card.animal &&
               activity == card.activity;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, letter, region, number, collection, animal, activity);
    }

    @Override
    public String toString() {
        return String.format("%s [%s] (%d)", name, letter, number);
    }

    /**
     * Returns a detailed string representation of the card.
     */
    public String toDetailedString() {
        StringBuilder sb = new StringBuilder();
        sb.append(toString()).append("\n");
        sb.append("  Region: ").append(region.getDisplayName()).append("\n");
        if (collection != null) {
            sb.append("  Collection: ").append(collection.getDisplayName()).append("\n");
        }
        if (animal != null) {
            sb.append("  Animal: ").append(animal.getDisplayName()).append("\n");
        }
        if (activity != null) {
            sb.append("  Activity: ").append(activity.getDisplayName()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Builder pattern for convenient Card construction.
     */
    public static class Builder {
        private String name;
        private String letter;
        private Region region;
        private int number;
        private CollectionType collection;
        private AnimalType animal;
        private ActivityType activity;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder letter(String letter) {
            this.letter = letter;
            return this;
        }

        public Builder region(Region region) {
            this.region = region;
            return this;
        }

        public Builder number(int number) {
            this.number = number;
            return this;
        }

        public Builder collection(CollectionType collection) {
            this.collection = collection;
            return this;
        }

        public Builder animal(AnimalType animal) {
            this.animal = animal;
            return this;
        }

        public Builder activity(ActivityType activity) {
            this.activity = activity;
            return this;
        }

        public Card build() {
            return new Card(name, letter, region, number, collection, animal, activity);
        }
    }
}
