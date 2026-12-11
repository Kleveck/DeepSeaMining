package pt.isec.pa.deepsea.model.state;

/**
 * Interface that declares all possible state transitions in the game
 */
public interface IDeepSeaState {


    /** Enters the maintenance shop */
    boolean enter();

    /** Launches the drone with the given ID, starting the descent */
    boolean launch(int droneId);

    /** Method for when all artifacts have been collected */
    boolean complete();

    // para o estado InMaintenance
    /** Exits the maintenance shop */
    boolean exit();

    boolean selectDrone(int droneId);
    boolean refuel(int amount);
    boolean repair();
    boolean upgrade();


    boolean collectOre();

    // para o estado Descending
    /** Method for when the drone reaches the seabed */
    boolean land();

    // para o estado Exploring
    /** Moves the drone to the given position on the seabed */
    boolean move(int row, int col);

    /** Attempts to collect an artifact at the drone's current position */
    boolean collect();

    /** Starts the drone's ascent back to the surface */
    boolean ascend();

    /** Moves a puzzle piece */
    boolean movePuzzlePiece(int row, int col);

    // para o estado Ascending
    /** Method for when the drone reaches the surface after ascending */
    boolean surface();

    /**
     * Returns the current state
     *
     * @return the current DeepSeaState
     */
    DeepSeaState getState();


}
