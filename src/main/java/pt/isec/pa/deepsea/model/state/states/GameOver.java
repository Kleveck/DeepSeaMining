package pt.isec.pa.deepsea.model.state.states;

import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import pt.isec.pa.deepsea.model.state.DeepSeaStateAdapter;

/**
 * Represents the GAMEOVER state of the game.
 * <p>
 * This is a terminal state reached either when all artifacts have been
 * successfully collected (win) or when all drones are lost / ship runs
 * out of fuel (loss). No further transitions are possible.
 * </p>
 */
public class GameOver extends DeepSeaStateAdapter {

    /**
     * Constructs the GameOver state, logging the outcome.
     *
     * @param context the FSM context
     * @param data    the game data
     */
    public GameOver(DeepSeaContext context, Game data) {
        super(context, data);

        if (data.getRemainingArtifacts() == 0) {
            DeepSeaLog.getInstance().log("Game Over - Won: all artifacts collected!");
        } else {
            DeepSeaLog.getInstance().log("Game Over - Lost: all drones lost or ship out of fuel.");
        }
    }

    /**
     * Returns the current state identifier.
     *
     * @return {@link DeepSeaState#GAMEOVER}
     */
    @Override
    public DeepSeaState getState() {
        return DeepSeaState.GAMEOVER;
    }
}