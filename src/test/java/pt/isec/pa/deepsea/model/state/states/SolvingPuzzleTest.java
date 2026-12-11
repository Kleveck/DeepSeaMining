package pt.isec.pa.deepsea.model.state.states;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the {@link SolvingPuzzle} state.
 *
 */
public class SolvingPuzzleTest {

    private DeepSeaContext context;
    private Game game;
    private SolvingPuzzle solvingPuzzle;

    /**
     * Initialises a new Context, Game, and SolvingPuzzle before each test.
     * The puzzle is reset to guarantee it starts in a shuffled (unsolved) state.
     */
    @BeforeEach
    void start() {
        context = new DeepSeaContext();
        game = new Game();

        game.resetPuzzle();

        solvingPuzzle = new SolvingPuzzle(context, game);
    }

    /**
     * Verifies that getState() returns SOLVING_PUZZLE,
     * confirming the state is correctly identified.
     */
    @Test
    void testGetStateReturnsSolvingPuzzle() {
        // confirma que eta no estado solvingpuzzle
        assertEquals(DeepSeaState.SOLVING_PUZZLE, solvingPuzzle.getState());
    }

    /**
     * Verifies that a valid puzzle piece can be moved successfully.
     * Finds a piece adjacent to the empty space and attempts to move it.
     * Tries above the empty space first, then to the left.
     * </p>
     */
    @Test
    void testMovePuzzlePieceValidMove() {
        // obtem espaco vazio no puzzle
        int emptyRow = game.getPuzzleEmptyRow();
        int emptyCol = game.getPuzzleEmptyCol();

        // tenta mover peca
        boolean moved = false;

        if (emptyRow > 0) moved = solvingPuzzle.movePuzzlePiece(emptyRow - 1, emptyCol);

        if (!moved && emptyCol > 0) moved = solvingPuzzle.movePuzzlePiece(emptyRow, emptyCol - 1);

        assertTrue(moved);
    }


}