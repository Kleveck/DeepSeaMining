package pt.isec.pa.deepsea.model.data.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.support.Constants;

import static org.junit.jupiter.api.Assertions.*;

// Unit tests for the Game class.

class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    // -------------------------------------------------------------------------
    // Test 1 — Initial State
    // -------------------------------------------------------------------------

    /**
     * Verifies that after creating a new Game:
     * - The ship has the correct initial fuel
     * - The ship has the correct number of drones
     * - No artifacts have been collected yet
     * - The surface grid is not null
     * - The puzzle is not null
     */
    @Test
    void testInitialState() {
        // Ship fuel
        assertEquals(Constants.SHIP_INITIAL_FUEL, game.getShip().getFuel(),
                "Ship should start with full fuel");

        // Drones count
        assertEquals(Constants.INITIAL_DRONES, game.getAvailableDronesCount(),
                "Ship should start with " + Constants.INITIAL_DRONES + " drones");

        // No artifacts collected
        assertEquals(0, game.getShip().getArtifacts().size(),
                "No artifacts should be collected at the start");

        // Surface grid exists
        assertNotNull(game.getSurfaceGrid(), "Surface grid should not be null");

        // Puzzle exists
        assertNotNull(game.getPuzzle(), "Puzzle should not be null");
    }

    // -------------------------------------------------------------------------
    // Test 2 — Ship Initial Position
    // -------------------------------------------------------------------------

    /**
     * Verifies that the ship starts approximately at the center of the surface grid.
     */
    @Test
    void testShipInitialPosition() {
        int expectedRow = Constants.SURFACE_ROWS / 2;
        int expectedCol = Constants.SURFACE_COLS / 2;

        assertEquals(expectedRow, game.getShip().getRow(),
                "Ship should start at the center row of the surface grid");
        assertEquals(expectedCol, game.getShip().getCol(),
                "Ship should start at the center column of the surface grid");
    }
}