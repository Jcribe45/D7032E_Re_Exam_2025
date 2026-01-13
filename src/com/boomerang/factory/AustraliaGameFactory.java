package com.boomerang.factory;

import com.boomerang.model.Card;
import com.boomerang.model.Deck;
import com.boomerang.model.enums.*;
import com.boomerang.scoring.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Factory for Boomerang Australia game mode.
 */
public class AustraliaGameFactory implements IGameModeFactory {
    
    private static final String CARDS_FILE = "cards.csv";
    private static final int ROUNDS = 4;
    private static final int CARDS_PER_ROUND = 7;
    
    @Override
    public Deck createDeck() throws Exception {
        // Try to load from CSV file first
        try {
            List<Card> cards = CardLoader.loadFromFile(CARDS_FILE);
            if (cards.size() == 28) {
                return new Deck(cards);
            }
        } catch (IOException e) {
            System.out.println("Could not load from cards.csv, using hard-coded cards");
        }
        
        // Fallback to hard-coded cards if file not found
        return new Deck(createHardCodedCards());
    }
    
    /**
     * Creates the 28 Australia cards (fallback if CSV not available).
     */
    private List<Card> createHardCodedCards() {
        List<Card> cards = new ArrayList<>();
        
        cards.add(new Card("The Bungle Bungles", "A", Region.WESTERN_AUSTRALIA, 1, 
            CollectionType.LEAVES, null, ActivityType.INDIGENOUS_CULTURE));
        cards.add(new Card("The Pinnacles", "B", Region.WESTERN_AUSTRALIA, 1, 
            null, AnimalType.KANGAROOS, ActivityType.SIGHTSEEING));
        cards.add(new Card("Margaret River", "C", Region.WESTERN_AUSTRALIA, 1, 
            CollectionType.SHELLS, AnimalType.KANGAROOS, null));
        cards.add(new Card("Kalbarri National Park", "D", Region.WESTERN_AUSTRALIA, 1, 
            CollectionType.WILDFLOWERS, null, ActivityType.BUSHWALKING));
            
        cards.add(new Card("Uluru", "E", Region.NORTHERN_TERRITORY, 4, 
            null, AnimalType.EMUS, ActivityType.INDIGENOUS_CULTURE));
        cards.add(new Card("Kakadu National Park", "F", Region.NORTHERN_TERRITORY, 4, 
            null, AnimalType.WOMBATS, ActivityType.SIGHTSEEING));
        cards.add(new Card("Nitmiluk National Park", "G", Region.NORTHERN_TERRITORY, 4, 
            CollectionType.SHELLS, AnimalType.PLATYPUSES, null));
        cards.add(new Card("King's Canyon", "H", Region.NORTHERN_TERRITORY, 4, 
            null, AnimalType.KOALAS, ActivityType.SWIMMING));
            
        cards.add(new Card("The Great Barrier Reef", "I", Region.QUEENSLAND, 6, 
            CollectionType.WILDFLOWERS, null, ActivityType.SIGHTSEEING));
        cards.add(new Card("The Whitsundays", "J", Region.QUEENSLAND, 6, 
            null, AnimalType.KANGAROOS, ActivityType.INDIGENOUS_CULTURE));
        cards.add(new Card("Daintree Rainforest", "K", Region.QUEENSLAND, 6, 
            CollectionType.SOUVENIRS, null, ActivityType.BUSHWALKING));
        cards.add(new Card("Surfers Paradise", "L", Region.QUEENSLAND, 6, 
            CollectionType.WILDFLOWERS, null, ActivityType.SWIMMING));
            
        cards.add(new Card("Barossa Valley", "M", Region.SOUTH_AUSTRALIA, 3, 
            null, AnimalType.KOALAS, ActivityType.BUSHWALKING));
        cards.add(new Card("Lake Eyre", "N", Region.SOUTH_AUSTRALIA, 3, 
            null, AnimalType.EMUS, ActivityType.SWIMMING));
        cards.add(new Card("Kangaroo Island", "O", Region.SOUTH_AUSTRALIA, 3, 
            null, AnimalType.KANGAROOS, ActivityType.BUSHWALKING));
        cards.add(new Card("Mount Gambier", "P", Region.SOUTH_AUSTRALIA, 3, 
            CollectionType.WILDFLOWERS, null, ActivityType.SIGHTSEEING));
            
        cards.add(new Card("Blue Mountains", "Q", Region.NEW_SOUTH_WALES, 5, 
            null, AnimalType.WOMBATS, ActivityType.INDIGENOUS_CULTURE));
        cards.add(new Card("Sydney Harbour", "R", Region.NEW_SOUTH_WALES, 5, 
            null, AnimalType.EMUS, ActivityType.SIGHTSEEING));
        cards.add(new Card("Bondi Beach", "S", Region.NEW_SOUTH_WALES, 5, 
            null, AnimalType.WOMBATS, ActivityType.SWIMMING));
        cards.add(new Card("Hunter Valley", "T", Region.NEW_SOUTH_WALES, 5, 
            null, AnimalType.EMUS, ActivityType.BUSHWALKING));
            
        cards.add(new Card("Melbourne", "U", Region.VICTORIA, 2, 
            null, AnimalType.WOMBATS, ActivityType.BUSHWALKING));
        cards.add(new Card("The MCG", "V", Region.VICTORIA, 2, 
            CollectionType.LEAVES, null, ActivityType.INDIGENOUS_CULTURE));
        cards.add(new Card("Twelve Apostles", "W", Region.VICTORIA, 2, 
            CollectionType.SHELLS, null, ActivityType.SWIMMING));
        cards.add(new Card("Royal Exhibition Building", "X", Region.VICTORIA, 2, 
            CollectionType.LEAVES, AnimalType.PLATYPUSES, null));
            
        cards.add(new Card("Salamanca Markets", "Y", Region.TASMANIA, 7, 
            CollectionType.LEAVES, AnimalType.EMUS, null));
        cards.add(new Card("Mount Wellington", "Z", Region.TASMANIA, 7, 
            null, AnimalType.KOALAS, ActivityType.SIGHTSEEING));
        cards.add(new Card("Port Arthur", "*", Region.TASMANIA, 7, 
            CollectionType.LEAVES, null, ActivityType.INDIGENOUS_CULTURE));
        cards.add(new Card("Richmond", "-", Region.TASMANIA, 7, 
            null, AnimalType.KANGAROOS, ActivityType.SWIMMING));
        
        return cards;
    }
    
    @Override
    public List<IScoringStrategy> createScoringStrategies() {
        return Arrays.asList(
            new ThrowCatchScoring(),
            new TouristSitesScoring(),
            new CollectionsScoring(),
            new AnimalsScoring(),
            new ActivitiesScoring()
        );
    }
    
    @Override
    public String getGameModeName() {
        return "Boomerang: Australia";
    }
    
    @Override
    public int getNumberOfRounds() {
        return ROUNDS;
    }
    
    @Override
    public int getCardsPerRound() {
        return CARDS_PER_ROUND;
    }
}
