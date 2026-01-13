package com.boomerang.scoring;

import com.boomerang.model.Card;
import com.boomerang.model.Player;
import com.boomerang.model.enums.*;
import org.junit.*;
import static org.junit.Assert.*;
import java.util.ArrayList;

/**
 * Unit tests for CollectionsScoring strategy.
 * Tests Requirement 10c: Collections scoring with doubling rule.
 */
public class CollectionsScoringTest {
    private CollectionsScoring scoring;
    private Player player;
    private ScoringContext context;
    
    @Before
    public void setUp() {
        scoring = new CollectionsScoring();
        player = new Player(0, "Test Player");
        context = new ScoringContext(1, new ArrayList<>());
    }
    
    @Test
    public void testCollectionsScoring_NoCollections() {
        // No collection items
        addCardToDraft(player, "A", null);
        addCardToDraft(player, "B", null);
        
        int score = scoring.calculateScore(player, context);
        assertEquals("No collections should give 0", 0, score);
    }
    
    @Test
    public void testCollectionsScoring_DoubleWhen7OrLess() {
        // Total = 7 (Leaves=1, Wildflowers=2, Shells=3, Leaves=1)
        // Should be doubled: 7 * 2 = 14
        addCardToDraft(player, "A", CollectionType.LEAVES);     // 1
        addCardToDraft(player, "B", CollectionType.WILDFLOWERS); // 2
        addCardToDraft(player, "C", CollectionType.SHELLS);      // 3
        addCardToDraft(player, "D", CollectionType.LEAVES);      // 1
        // Total = 7
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Total of 7 should be doubled", 14, score);
    }
    
    @Test
    public void testCollectionsScoring_NoDoubleWhenOver7() {
        // Total = 8 (Souvenirs=5, Shells=3)
        // Should NOT be doubled: = 8
        addCardToDraft(player, "A", CollectionType.SOUVENIRS);  // 5
        addCardToDraft(player, "B", CollectionType.SHELLS);      // 3
        // Total = 8
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Total of 8 should not be doubled", 8, score);
    }
    
    @Test
    public void testCollectionsScoring_DoubleAtBoundary() {
        // Test exactly 7 (boundary case)
        addCardToDraft(player, "A", CollectionType.WILDFLOWERS); // 2
        addCardToDraft(player, "B", CollectionType.SOUVENIRS);   // 5
        // Total = 7
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Total of exactly 7 should be doubled", 14, score);
    }
    
    @Test
    public void testCollectionsScoring_OverBoundary() {
        // Test exactly 8 (boundary case)
        addCardToDraft(player, "A", CollectionType.SHELLS);     // 3
        addCardToDraft(player, "B", CollectionType.SOUVENIRS);  // 5
        // Total = 8
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Total of exactly 8 should not be doubled", 8, score);
    }
    
    @Test
    public void testCollectionsScoring_AllLeaves() {
        // 5 Leaves = 5 total, should be doubled = 10
        for (int i = 0; i < 5; i++) {
            addCardToDraft(player, "X", CollectionType.LEAVES);
        }
        
        int score = scoring.calculateScore(player, context);
        assertEquals("5 leaves doubled should be 10", 10, score);
    }
    
    @Test
    public void testCollectionsScoring_HighValue() {
        // 3 Souvenirs = 15 total, should NOT be doubled
        addCardToDraft(player, "A", CollectionType.SOUVENIRS);
        addCardToDraft(player, "B", CollectionType.SOUVENIRS);
        addCardToDraft(player, "C", CollectionType.SOUVENIRS);
        // Total = 15
        
        int score = scoring.calculateScore(player, context);
        assertEquals("Total of 15 should not be doubled", 15, score);
    }
    
    private void addCardToDraft(Player player, String letter, CollectionType collection) {
        Card card = new Card.Builder()
            .name("Test Site")
            .letter(letter)
            .region(Region.WESTERN_AUSTRALIA)
            .number(1)
            .collection(collection)
            .build();
        player.addToHand(card);
        player.draftCard(card);
    }
}
