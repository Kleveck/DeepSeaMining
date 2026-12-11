package pt.isec.pa.deepsea.model.state.states;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the {@link Exploring} state.
 */
public class ExploringTest {

    private Game game;
    private DeepSeaContext context;
    private Exploring exploring;

    /**
     * Initialises a new Game, Context, and Exploring before each test.
     */
    @BeforeEach
    void setUp() {
        game = new Game();
        context = new DeepSeaContext();
        exploring = new Exploring(context, game);
    }

    /**
     * Verifies that getState() returns EXPLORING,
     * confirming the state is correctly identified.
     */
    @Test
    void testGetStateReturnsExploring() {
        assertEquals(DeepSeaState.EXPLORING, exploring.getState());
    }

    /**
     * Verifies that ascend() transitions to the ASCENDING state.
     */
    @Test
    void testAscendChangesStateToAscending() {
        exploring.ascend();
        assertEquals(DeepSeaState.ASCENDING, context.getState());
    }

    /**
     * Verifies that collect() returns false when no drone is active.
     */
    @Test
    void testCollectReturnsFalseWithNoDrone() {
        // sem dorne ativo, collect tem de return false
        assertFalse(exploring.collect());
    }

    /**
     * Verifies that move() returns false when no drone is active.
     */
    @Test
    void testMoveReturnsFalseWithNoDrone() {
        // sem drone ativo, move tem de return false
        assertFalse(exploring.move(5, 5));
    }


    /**
     * Verifies that calling ascend() generates at least one
     * log entry in the {@link DeepSeaLog} singleton.
     */
    @Test
    void testAscendCreatesLog() {
        DeepSeaLog.getInstance().clear();

        exploring.ascend();

        assertFalse(DeepSeaLog.getInstance().getMessages().isEmpty());
    }
}