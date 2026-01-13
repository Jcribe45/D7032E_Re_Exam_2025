package com.boomerang.scoring;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import com.boomerang.model.enums.*;
import org.junit.*;
import static org.junit.Assert.*;
import java.util.ArrayList;

/**
 * Unit tests for AnimalsScoring strategy.
 * Tests Requirement 10d: Animals pair matching scoring.
 */
public class AnimalsScoringTest {
    private AnimalsScoring scoring;
    private Player player;
    private ScoringContext context;
    
    @Before
    public void setUp() {
        scoring = new AnimalsScoring();
        player = new Player(0, "Test Player");
        context = new ScoringContext(1, new ArrayList<>());
    }
    
    @Test
    public void testAnimalsScoring_NoPairs() {
        // All different animals - no pairs
        addCardToDraft(player, "A", AnimalType.KANGAROOS);
        addCardToDraft(player, "B", AnimalType.EMUS);
        addCardToDraft(player, "C", AnimalType.WOMBATS);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("No pairs should give 0", 0, score);
    }
    
    @Test
    public void testAnimalsScoring_OnePairKangaroos() {
        // 2 Kangaroos = 1 pair = 3 points
        addCardToDraft(player, "A", AnimalType.KANGAROOS);
        addCardToDraft(player, "B", AnimalType.KANGAROOS);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("One pair of kangaroos should give 3", 3, score);
    }
    
    @Test
    public void testAnimalsScoring_OnePairPlatypuses() {
        // 2 Platypuses = 1 pair = 9 points (highest value)
        addCardToDraft(player, "A", AnimalType.PLATYPUSES);
        addCardToDraft(player, "B", AnimalType.PLATYPUSES);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("One pair of platypuses should give 9", 9, score);
    }
    
    @Test
    public void testAnimalsScoring_TwoPairsSameType() {
        // 4 Koalas = 2 pairs = 14 points (2 * 7)
        addCardToDraft(player, "A", AnimalType.KOALAS);
        addCardToDraft(player, "B", AnimalType.KOALAS);
        addCardToDraft(player, "C", AnimalType.KOALAS);
        addCardToDraft(player, "D", AnimalType.KOALAS);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Two pairs of koalas should give 14", 14, score);
    }
    
    @Test
    public void testAnimalsScoring_MultipleDifferentPairs() {
        // 2 Emus (4 points) + 2 Wombats (5 points) = 9 points
        addCardToDraft(player, "A", AnimalType.EMUS);
        addCardToDraft(player, "B", AnimalType.EMUS);
        addCardToDraft(player, "C", AnimalType.WOMBATS);
        addCardToDraft(player, "D", AnimalType.WOMBATS);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Multiple different pairs should sum", 9, score);
    }
    
    @Test
    public void testAnimalsScoring_OddNumber() {
        // 3 Kangaroos = 1 pair (3 points), 1 leftover doesn't score
        addCardToDraft(player, "A", AnimalType.KANGAROOS);
        addCardToDraft(player, "B", AnimalType.KANGAROOS);
        addCardToDraft(player, "C", AnimalType.KANGAROOS);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Odd animal should only score pairs", 3, score);
    }
    
    @Test
    public void testAnimalsScoring_ComplexMix() {
        // 3 Koalas (1 pair = 7) + 2 Emus (1 pair = 4) + 1 Wombat (no pair) = 11
        addCardToDraft(player, "A", AnimalType.KOALAS);
        addCardToDraft(player, "B", AnimalType.KOALAS);
        addCardToDraft(player, "C", AnimalType.KOALAS);
        addCardToDraft(player, "D", AnimalType.EMUS);
        addCardToDraft(player, "E", AnimalType.EMUS);
        addCardToDraft(player, "F", AnimalType.WOMBATS);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Complex mix should score correctly", 11, score);
    }
    
    @Test
    public void testAnimalsScoring_NoAnimals() {
        // Cards with no animals
        addCardToDraft(player, "A", null);
        addCardToDraft(player, "B", null);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("No animals should give 0", 0, score);
    }
    
    private void addCardToDraft(Player player, String letter, AnimalType animal) {
        Card card = new Card.Builder()
            .name("Test Site")
            .letter(letter)
            .region(Region.WESTERN_AUSTRALIA)
            .number(1)
            .animal(animal)
            .build();
        player.addToHand(card);
        player.draftCard(card);
    }
}
