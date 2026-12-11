package pt.isec.pa.deepsea.model.state.states;

import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import pt.isec.pa.deepsea.model.state.DeepSeaStateAdapter;

/**
 * Represents the SOLVING_PUZZLE state of the game.
 * In this state, the player is attempting to solve a 4x4 sliding puzzle
 * to collect an artifact. The player can move pieces until the puzzle
 * is solved or the move limit is reached.
 * If the puzzle is solved, the artifact is collected and the game returns
 * to {@link DeepSeaState#EXPLORING}. If the move limit is reached, the
 * drone is forced to ascend without the artifact.
 * </p>
 */
public class SolvingPuzzle extends DeepSeaStateAdapter {

    /**
     * Constructs the SolvingPuzzle state.
     *
     * @param context the FSM context
     * @param data the game data
     */
    public SolvingPuzzle(DeepSeaContext context, Game data) {
        super(context, data);
    }


    /**
     * Moves a piece in the 4x4 sliding puzzle.
     * Delegates the move to the game model. The piece at the given
     * position is swapped with the empty space if adjacent.
     *
     * @param row the row of the piece to move
     * @param col the column of the piece to move
     * @return true if the move was valid, false otherwise
     */
    @Override
    public boolean movePuzzlePiece(int row, int col) {
        DeepSeaLog.getInstance().log("SolvingPuzzle: move piece (" + row + "," + col + ")");

        if (!data.movePuzzlePiece(row, col)) return false;

        if (data.isPuzzleSolved()) {
            DeepSeaLog.getInstance().log("SolvingPuzzle: puzzle solved");
            changeState(DeepSeaState.EXPLORING);
            return true;
        }

        if (data.isPuzzleOutOfMoves()) {
            DeepSeaLog.getInstance().log("SolvingPuzzle: out of moves");
            changeState(DeepSeaState.ASCENDING);
            return true;
        }

        return true;
    }

    /**
     * Returns the current state identifier.
     *
     * @return {@link DeepSeaState#SOLVING_PUZZLE}
     */
    @Override
    public DeepSeaState getState() {
        return DeepSeaState.SOLVING_PUZZLE;
    }
}