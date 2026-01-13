package com.boomerang.scoring;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import com.boomerang.model.enums.Region;
import org.junit.*;
import static org.junit.Assert.*;
import java.util.ArrayList;

/**
 * Unit tests for ThrowCatchScoring strategy.
 * Tests Requirement 10a: Throw and catch score calculation.
 */
public class ThrowCatchScoringTest {
    private ThrowCatchScoring scoring;
    private Player player;
    private ScoringContext context;
    
    @Before
    public void setUp() {
        scoring = new ThrowCatchScoring();
        player = new Player(0, "Test Player");
        context = new ScoringContext(1, new ArrayList<>());
    }
    
    @Test
    public void testThrowCatchScoring_MaximumDifference() {
        // Throw card number = 7, Catch card number = 1
        // Expected score = |7 - 1| = 6
        addCardToDraft(player, "A", 7);  // Throw
        addCardToDraft(player, "B", 3);
        addCardToDraft(player, "C", 3);
        addCardToDraft(player, "D", 3);
        addCardToDraft(player, "E", 3);
        addCardToDraft(player, "F", 3);
        addCardToDraft(player, "G", 1);  // Catch
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Maximum difference should be 6", 6, score);
    }
    
    @Test
    public void testThrowCatchScoring_NoDifference() {
        // Throw = 5, Catch = 5
        // Expected score = |5 - 5| = 0
        addCardToDraft(player, "A", 5);  // Throw
        for (int i = 0; i < 5; i++) {
            addCardToDraft(player, "X", 3);
        }
        addCardToDraft(player, "G", 5);  // Catch
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Same numbers should give 0", 0, score);
    }
    
    @Test
    public void testThrowCatchScoring_TypicalCase() {
        // Throw = 2, Catch = 5
        // Expected score = |2 - 5| = 3
        addCardToDraft(player, "A", 2);  // Throw
        addCardToDraft(player, "B", 6);
        addCardToDraft(player, "C", 4);
        addCardToDraft(player, "D", 1);
        addCardToDraft(player, "E", 7);
        addCardToDraft(player, "F", 3);
        addCardToDraft(player, "G", 5);  // Catch
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Difference of 3 expected", 3, score);
    }
    
    @Test
    public void testThrowCatchScoring_InsufficientCards() {
        // Less than 7 cards - should return 0
        addCardToDraft(player, "A", 7);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Insufficient cards should give 0", 0, score);
    }
    
    private void addCardToDraft(Player player, String letter, int number) {
        Card card = new Card.Builder()
            .name("Test Site")
            .letter(letter)
            .region(Region.WESTERN_AUSTRALIA)
            .number(number)
            .build();
        player.addToHand(card);
        player.draftCard(card);
    }
}
