package pt.isec.pa.deepsea.model.state.states;

import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import pt.isec.pa.deepsea.model.state.DeepSeaStateAdapter;

/**
 * Represents the NAVIGATING state of the game.
 * <p>
 * In this state, the player manages the ship on the ocean surface.
 * The player can navigate to adjacent cells, enter the maintenance shop,
 * or launch a drone to start a descent expedition.
 * </p>
 * <p>
 * This state also handles the two global end-game transitions:
 * winning when all artifacts are collected, and losing when all drones
 * are lost or the ship runs out of fuel.
 * </p>
 */
public class Navigating extends DeepSeaStateAdapter {

    /**
     * Constructs the Navigating state with the given context and game data.
     *
     * @param context the FSM context
     * @param data    the game data
     */
    public Navigating(DeepSeaContext context, Game data) {
        super(context, data);
    }

    @Override
    public boolean move(int row, int col) {
        DeepSeaLog.getInstance().log("Navigating: move to (" + row + "," + col + ")");
        return data.navigate(row, col);
    }

    @Override
    public boolean enter() {
        DeepSeaLog.getInstance().log("Navigating: enter maintenance");
        changeState(DeepSeaState.IN_MAINTENANCE);
        return true;
    }

    @Override
    public boolean launch(int droneId) {
        DeepSeaLog.getInstance().log("Navigating: launch drone " + droneId);
        if (!data.launch(droneId)) return false;
        changeState(DeepSeaState.DESCENDING);
        return true;
    }

    @Override
    public boolean complete() {
        DeepSeaLog.getInstance().log("Navigating: complete check");
        if (data.getRemainingArtifacts() > 0) return false;
        changeState(DeepSeaState.GAMEOVER);
        return true;
    }

    /**
     * Returns the current state identifier.
     *
     * @return {@link DeepSeaState#NAVIGATING}
     */
    @Override
    public DeepSeaState getState() {
        return DeepSeaState.NAVIGATING;
    }
}