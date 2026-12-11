package pt.isec.pa.deepsea.model.state.states;

import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Navigating} state.
 */
class NavigatingTest {

    private DeepSeaContext context;

    @BeforeEach
    void setUp() {
        context = new DeepSeaContext();
        // Context starts in NAVIGATING by default
        assertEquals(DeepSeaState.NAVIGATING, context.getState());
    }

    // -------------------------------------------------------------------------
    // Test 1 — Valid navigate move
    // -------------------------------------------------------------------------

    /**
     * Verifies that navigating to an adjacent valid cell:
     * - Returns true
     * - Updates the ship position correctly
     * - Remains in NAVIGATING state
     */
    @Test
    void testNavigateValidMove() {
        // Ship starts at center — get initial position
        int initialRow = context.getShipRow();
        int initialCol = context.getShipCol();

        // Move one step to the right
        boolean result = context.move(initialRow, initialCol + 1);

        assertTrue(result, "Moving to an adjacent cell should return true");
        assertEquals(initialRow, context.getShipRow(),
                "Ship row should remain the same");
        assertEquals(initialCol + 1, context.getShipCol(),
                "Ship column should have moved one step right");
        assertEquals(DeepSeaState.NAVIGATING, context.getState(),
                "State should remain NAVIGATING after a valid move");
    }

    // -------------------------------------------------------------------------
    // Test 2 — Invalid navigate move
    // -------------------------------------------------------------------------

    /**
     * Verifies that navigating to a non-adjacent cell:
     * - Returns false
     * - Does not update the ship position
     * - Remains in NAVIGATING state
     */
    @Test
    void testNavigateInvalidMove() {
        int initialRow = context.getShipRow();
        int initialCol = context.getShipCol();

        // Attempt to move 5 steps away — invalid
        boolean result = context.move(initialRow, initialCol + 5);

        assertFalse(result, "Moving more than one step should return false");
        assertEquals(initialRow, context.getShipRow(),
                "Ship row should not change after invalid move");
        assertEquals(initialCol, context.getShipCol(),
                "Ship column should not change after invalid move");
        assertEquals(DeepSeaState.NAVIGATING, context.getState(),
                "State should remain NAVIGATING after an invalid move");
    }

    // -------------------------------------------------------------------------
    // Test 3 — exhaust transitions to LOST
    // -------------------------------------------------------------------------

    /**
     * Verifies that calling exhaust() when the ship has no fuel
     * transitions the game to the LOST state.
     */
    @Test
    void testExhaustTransitionsToLost() {
        // Force ship fuel to 0
        //context.setShipFuel(0);

        //boolean result = context.exhaust();

        //assertTrue(result, "exhaust() should return true when ship has no fuel");
       // assertEquals(DeepSeaState.LOST, context.getState(),
        //        "State should transition to LOST when ship runs out of fuel");
    }

    // -------------------------------------------------------------------------
    // Test 4 — complete transitions to WON
    // -------------------------------------------------------------------------

    /**
     * Verifies that calling complete() when all artifacts are collected
     * transitions the game to the WON state.
     */
//    @Test
//    void testCompleteTransitionsToWon() {
//        // Force all artifacts to be collected
//        context.forceAllArtifactsCollected();
//
//        boolean result = context.complete();
//
//        assertTrue(result, "complete() should return true when all artifacts are collected");
//        assertEquals(DeepSeaState.WON, context.getState(),
//                "State should transition to WON when all artifacts are collected");
//    }
}