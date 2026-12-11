package pt.isec.pa.deepsea.model.data.support;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class PuzzleTest {

    private Puzzle puzzle;

    @BeforeEach
    void setUp() {
        puzzle = new Puzzle();
    }

    // -------------------------------------------------------------------------
    // Test 1 — Initial State After Reset
    // -------------------------------------------------------------------------

    /**
     * Verifies that after reset():
     * - The move counter is 0
     * - The board contains exactly the pieces 1–15 and one empty space (0)
     */
    @Test
    void testInitialStateAfterReset() {
        puzzle.reset();

        // Move counter should be 0
        assertEquals(0, puzzle.getMoveCount(), "Move count should be 0 after reset");

        // Board should contain exactly pieces 1–15 and one 0
        int[][] board = puzzle.getBoard();
        int[] found = new int[Constants.PUZZLE_ROWS * Constants.PUZZLE_COLS];

        for (int row = 0; row < Constants.PUZZLE_ROWS; row++) {
            for (int col = 0; col < Constants.PUZZLE_COLS; col++) {
                int value = board[row][col];
                assertTrue(value >= 0 && value <= Constants.PUZZLE_PIECES,
                        "Cell value out of range: " + value);
                found[value]++;
            }
        }

        // Each value from 0 to 15 should appear exactly once
        for (int i = 0; i <= Constants.PUZZLE_PIECES; i++) {
            assertEquals(1, found[i], "Value " + i + " should appear exactly once on the board");
        }
    }

    // -------------------------------------------------------------------------
    // Test 2 — getBoard Returns Deep Copy
    // -------------------------------------------------------------------------

    /**
     * Verifies that getBoard() returns a deep copy of the board —
     * modifying the returned array should not affect the internal state.
     */
    @Test
    void testGetBoardReturnsDeepCopy() {
        int[][] boardCopy = puzzle.getBoard();

        // Modify the copy
        int originalValue = boardCopy[0][0];
        boardCopy[0][0] = -99;

        // Internal state should be unchanged
        assertEquals(originalValue, puzzle.getCell(0, 0),
                "Modifying the returned board copy should not affect internal state");
    }


}