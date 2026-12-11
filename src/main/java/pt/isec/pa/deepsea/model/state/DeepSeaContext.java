package pt.isec.pa.deepsea.model.state;

import pt.isec.pa.deepsea.model.data.game.Game;
import java.util.List;

/**
 * Context class of the FSM.
 * Holds the current state and delegates all transition requests to it.
 * Provides getter methods for data access, delegating to the Game model.
 */
public class DeepSeaContext {

    private Game data;
    private IDeepSeaState state;



    /**
     * Creates a new context and initialises the game in the NAVIGATING state.
     */
    public DeepSeaContext() {
        data = new Game();
        state = DeepSeaState.NAVIGATING.createState(this, data);
    }


    /**
     * Returns the internal Game data
     *
     * @return the game data
     */
    public Game getData() {
        return data;
    }

    /**
     * Resets the context to a new game in the NAVIGATING state.
     */
    public void newGame() {
        this.data = new Game();
        this.state = DeepSeaState.NAVIGATING.createState(this, data);
    }

    /**
     * Restores the context from a previously serialized Game.
     * Reads the saved state and recreates the FSM accordingly.
     *
     * @param game the game data to restore
     */
    public void restoreFromGame(Game game) {
        this.data = game;
        DeepSeaState saved = game.getSavedState();
        this.state = (saved != null ? saved : DeepSeaState.NAVIGATING).createState(this, data);
    }

    /**
     * Returns the current state.
     *
     * @return the current DeepSeaState
     */
    public DeepSeaState getState() { return state.getState(); }

    /**
     * Changes the current state (package-private).
     *
     * @param newState the new state
     */
    void changeState(IDeepSeaState newState) {
        state = newState;
    }

    // transitions


    /**
     * Enters the maintenance workshop.
     *
     * @return true if the transition was successful
     */
    public boolean enter() { return state.enter(); }

    /**
     * Exits the maintenance workshop back to the surface.
     *
     * @return true if the transition was successful
     */
    public boolean exit() { return state.exit(); }

    public boolean collectOre() { return state.collectOre(); }

    /**
     * Launches the drone with the given ID, starting the descent.
     *
     * @param droneId the ID of the drone to launch
     * @return true if the drone was found and launched
     */
    public boolean launch(int droneId) { return state.launch(droneId); }

    /**
     * The drone reaches the seabed after descending.
     *
     * @return true if the transition was successful
     */
    public boolean land() { return state.land(); }

    /**
     * Moves the drone one cell during descent, ascent, or seabed exploration.
     *
     * @param row the row displacement or target row
     * @param col the column displacement or target column
     * @return true if the move was valid and executed
     */
    public boolean move(int row, int col) { return state.move(row, col); }

    /**
     * Attempts to collect an artifact at the drone's current position.
     *
     * @return true if an artifact was found and the puzzle was activated
     */
    public boolean collect() { return state.collect(); }

    /**
     * Starts the drone's ascent back to the surface.
     *
     * @return true if the transition was successful
     */
    public boolean ascend() { return state.ascend(); }

    /**
     * The drone reaches the surface after ascending successfully.
     *
     * @return true if the transition was successful
     */
    public boolean surface() { return state.surface(); }

    /**
     * Called when all artifacts have been collected. Triggers game won.
     *
     * @return true if all artifacts are collected
     */
    public boolean complete() { return state.complete(); }

    /**
     * Moves a piece in the 4x4 sliding puzzle.
     *
     * @param row the row of the piece to move
     * @param col the column of the piece to move
     * @return true if the move was valid
     */
    public boolean movePuzzlePiece(int row, int col) { return state.movePuzzlePiece(row, col); }

    /**
     * Selects a drone in the maintenance workshop.
     *
     * @param droneId the ID of the drone to select
     * @return true if the drone was found and selected
     */
    public boolean selectDrone(int droneId) { return state.selectDrone(droneId); }

    /**
     * Transfers fuel from the ship to the selected drone.
     *
     * @param amount the amount of fuel to transfer
     * @return true if the refuel was successful
     */
    public boolean refuel(int amount) { return state.refuel(amount); }

    /**
     * Repairs the hull of the selected drone, consuming ship fuel.
     *
     * @return true if the repair was successful
     */
    public boolean repair() { return state.repair(); }

    /**
     * Upgrades the selected drone using collected minerals.
     *
     * @return true if the upgrade was successful
     */
    public boolean upgrade() { return state.upgrade(); }

    // ---- get data (ship) ----

    /**
     * Returns the ship's current fuel level.
     *
     * @return ship fuel
     */
    public int getShipFuel() { return data.getShipFuel(); }

    /**
     * Returns the ship's row position on the surface grid.
     *
     * @return ship row
     */
    public int getShipRow() { return data.getShipRow(); }

    /**
     * Returns the ship's column position on the surface grid.
     *
     * @return ship column
     */
    public int getShipCol() { return data.getShipCol(); }

    /**
     * Returns the ship's current mineral count.
     *
     * @return mineral count
     */
    public int getShipMinerals() { return data.getShipMinerals(); }

    //get data (drones)

    /**
     * Returns the number of drones still available.
     *
     * @return available drone count (0-3)
     */
    public int getAvailableDronesCount() { return data.getAvailableDronesCount(); }

    /**
     * Checks if there is currently an active drone.
     *
     * @return true if a drone is currently deployed
     */
    public boolean hasActiveDrone() { return data.hasCurrentDrone(); }

    /**
     * Returns the hull integrity of the currently active drone.
     *
     * @return hull integrity (0-100), or -1 if no drone is active
     */
    public int getCurrentDroneHullIntegrity() { return data.getCurrentDroneHullIntegrity(); }

    /**
     * Returns the fuel level of the currently active drone.
     *
     * @return fuel level, or -1 if no drone is active
     */
    public int getCurrentDroneFuel() { return data.getCurrentDroneFuel(); }

    /**
     * Returns the maximum fuel capacity of the currently active drone.
     *
     * @return max fuel, or -1 if no drone is active
     */
    public int getCurrentDroneMaxFuel() { return data.getCurrentDroneMaxFuel(); }

    /**
     * Returns the row position of the active drone.
     *
     * @return row index, or -1 if no drone is active
     */
    public int getDroneRow() { return data.getCurrentDroneRow(); }

    /**
     * Returns the column position of the active drone.
     *
     * @return column index, or -1 if no drone is active
     */
    public int getDroneCol() { return data.getCurrentDroneCol(); }

    /**
     * Returns the number of minerals carried by the active drone.
     *
     * @return mineral count, or 0 if no drone is active
     */
    public int getCurrentDroneMinerals() { return data.getCurrentDroneMinerals(); }

    //get data (artifacts)

    /**
     * Returns the number of artifacts collected so far.
     *
     * @return collected artifact count
     */
    public int getArtifactsCollected() { return data.getArtifactsCollected(); }

    /**
     * Returns the number of artifacts still remaining to collect.
     *
     * @return remaining artifact count
     */
    public int getRemainingArtifacts() { return data.getRemainingArtifacts(); }

    /**
     * Returns an unmodifiable list of collected artifact IDs.
     *
     * @return immutable list of artifact IDs
     */
    public List<Integer> getCollectedArtifactIds() { return data.getCollectedArtifactIds(); }

    //get data (grids)

    /**
     * Returns the number of rows in the surface grid.
     *
     * @return row count
     */
    public int getSurfaceGridRows() { return data.getSurfaceRows(); }

    /**
     * Returns the number of columns in the surface grid.
     *
     * @return column count
     */
    public int getSurfaceGridCols() { return data.getSurfaceCols(); }

    // ---- get data (puzzle) ----

    /**
     * Returns a deep copy of the current 4x4 puzzle board.
     * Value 0 represents the empty slot.
     *
     * @return 4x4 int array (safe copy)
     */
    public int[][] getPuzzleBoard() { return data.getPuzzleBoard(); }

    /**
     * Returns the number of moves made in the current puzzle attempt.
     *
     * @return move count
     */
    public int getPuzzleMoveCount() { return data.getPuzzleMoveCount(); }

    /**
     * Returns the row of the empty space in the puzzle.
     *
     * @return empty space row
     */
    public int getPuzzleEmptyRow() { return data.getPuzzleEmptyRow(); }

    /**
     * Returns the column of the empty space in the puzzle.
     *
     * @return empty space column
     */
    public int getPuzzleEmptyCol() { return data.getPuzzleEmptyCol(); }

    //Para testes ----------------------------------------------------------------------

    public void setShipFuel(int fuel) { data.setShipFuel(fuel); }

    public void forceAllArtifactsCollected() { data.forceAllArtifactsCollected(); }

    public int getFirstDroneId() { return data.getFirstDroneId(); }

    public void setCurrentDroneHullIntegrity(int value) { data.setCurrentDroneHullIntegrity(value); }


    public void forceState(DeepSeaState state) {
        changeState(state.createState(this, data));
    }

    public void forceSolvedPuzzle() {
        data.forceSolvedPuzzle();
    }
    // textUI
    public boolean hasCurrentDrone() { return data.hasCurrentDrone(); }
    public int getTotalArtifacts() { return data.getTotalArtifacts(); }
    //public int getCurrentDroneFuel() { return data.getCurrentDroneFuel(); }
    public int getCurrentDroneRow() { return data.getCurrentDroneRow(); }
    public int getCurrentDroneCol() { return data.getCurrentDroneCol(); }
    public int getPuzzleMaxMoves() { return data.getPuzzleMaxMoves(); }

    //SeaBedCanvas ----------------------------------------------------------
    public boolean isSeaBedCellRevealed(int row, int col) {
        return data.isSeaBedCellRevealed(row, col);
    }

    public int getCurrentSeaBedRows() {
        return data.getCurrentSeaBedRows();
    }

    public int getCurrentSeaBedColumns() {
        return data.getCurrentSeaBedColumns();
    }

    public boolean isSeaBedCellMonster(int row, int col) {
        return data.isSeaBedCellMonster(row, col);
    }

    public boolean isSeaBedCellArtifact(int row, int col) {
        return data.isSeaBedCellArtifact(row, col);
    }

    public boolean isSeaBedCellOre(int row, int col) {
        return data.isSeaBedCellOre(row, col);
    }

    public boolean isTrenchCellRock(int row, int col) {
        return data.isCurrentTrenchCellRock(row, col);
    }

    public boolean isTrenchCellAnimal(int row, int col) {
        return data.isCurrentTrenchCellSeaAnimal(row, col);
    }

    public boolean isTrenchCellCurrent(int row, int col) {
        return data.isCurrentTrenchCellSeaCurrent(row, col);
    }

    public int getTrenchCellRow() {
        return data.getCurrentTrenchRows();
    }

    public int getTrenchCellCol() {
        return data.getCurrentTrenchColumns();
    }
}