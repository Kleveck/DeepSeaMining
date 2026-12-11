package pt.isec.pa.deepsea.model.state.states;

import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import pt.isec.pa.deepsea.model.state.DeepSeaStateAdapter;

/**
 * Represents the IN_MAINTENANCE state of the game.
 * <p>
 * In this state, the player manages drone resources in the workshop.
 * The player can select a drone, refuel it, repair its hull,
 * or upgrade its capabilities using collected minerals.
 * </p>
 * <p>
 * No state transitions occur during maintenance operations —
 * only {@link #exit()} causes a transition back to NAVIGATING.
 * </p>
 */
public class InMaintenance extends DeepSeaStateAdapter {

    /**
     * Constructs the InMaintenance state with the given context and game data.
     *
     * @param context the FSM context
     * @param data    the game data
     */
    public InMaintenance(DeepSeaContext context, Game data) { super(context, data); }
    /**
     * Exits the maintenance shop and transitions back to NAVIGATING.
     *
     * @return true always — exiting is always valid from IN_MAINTENANCE
     */
    @Override
    public boolean exit() {
        DeepSeaLog.getInstance().log("InMaintenance: exit");
        changeState(DeepSeaState.NAVIGATING);
        return true;
    }


    @Override
    public boolean selectDrone(int droneId) {
        DeepSeaLog.getInstance().log("InMaintenance: select drone " + droneId);
        return data.selectDrone(droneId);
    }

    @Override
    public boolean refuel(int amount) {

        DeepSeaLog.getInstance().log("InMaintenance: refuel " + amount);
        return data.refuelDrone(amount);
    }

    @Override
    public boolean repair() {

        DeepSeaLog.getInstance().log("InMaintenance: repair drone");
        return data.repairDrone();
    }

    @Override
    public boolean upgrade() {

        DeepSeaLog.getInstance().log("InMaintenance: upgrade drone");
        return data.upgradeDrone();
    }

    /**
     * Returns the current state identifier.
     *
     * @return {@link DeepSeaState#IN_MAINTENANCE}
     */
    @Override
    public DeepSeaState getState() { return DeepSeaState.IN_MAINTENANCE; }
}
