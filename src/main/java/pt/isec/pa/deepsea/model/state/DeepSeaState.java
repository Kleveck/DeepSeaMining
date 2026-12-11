package pt.isec.pa.deepsea.model.state;

import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.state.states.*;

/**
 * Enumeration of all possible states in the game
 */
public enum DeepSeaState {
    /** The ship is navigating on the surface */
    NAVIGATING,

    /** The ship is in the maintenance shop */
    IN_MAINTENANCE,

    /** The drone is descending through the marine trench */
    DESCENDING,

    /** The drone is exploring the seabed */
    EXPLORING,

    /** The drone is solving the puzzle */
    SOLVING_PUZZLE,

    /** The drone is ascending back to the surface */
    ASCENDING,

    /** The game has been lost */
    GAMEOVER;


    /**
     * Creates a state instance for the enum value.
     *
     * @param context the FSM context
     * @param data the game data
     * @return the state instance
     */
    public IDeepSeaState createState(DeepSeaContext context, Game data) {
        return switch (this) {
            case NAVIGATING -> new Navigating(context, data);
            case IN_MAINTENANCE -> new InMaintenance(context, data);
            case DESCENDING -> new Descending(context, data);
            case EXPLORING -> new Exploring(context, data);
            case SOLVING_PUZZLE -> new SolvingPuzzle(context, data);
            case ASCENDING -> new Ascending(context, data);
            case GAMEOVER -> new GameOver(context, data);
        };
    }
}
