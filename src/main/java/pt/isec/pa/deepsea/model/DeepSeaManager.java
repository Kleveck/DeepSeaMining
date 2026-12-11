package pt.isec.pa.deepsea.model;

import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.io.GameSerializer;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.List;

/**
 * Facade for the Deep Sea Mining game model.
 * All interaction with the game model must go through this class.
 */
public class DeepSeaManager {

    public static final String PROP_STATE = "prop_state";
    public static final String PROP_DATA  = "prop_data";
    public static final String PROP_LOG   = "prop_log";
    public static final String PROP_SEABED = "seaBed";

    private final PropertyChangeSupport pcs;
    private final DeepSeaContext context;

    /**
     * Creates a new DeepSeaManager and initialises a new game.
     */
    public DeepSeaManager() {
        this.context = new DeepSeaContext();
        this.pcs = new PropertyChangeSupport(this);
    }



    public void addPropertyChangeListener(String property, PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(property,listener);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(String property, PropertyChangeListener listener) {
        pcs.removePropertyChangeListener(property,listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        pcs.removePropertyChangeListener(listener);
    }

    public int getFirstDroneId() {
        return context.getFirstDroneId();
    }


    /**
     * Saves the current game state to a file.
     *
     * @param filename the file path to save to
     * @return true if the save was successful
     */
    public boolean save(String filename) {
        try {
            // guarda o estado atual da FSM dentro do Game antes de serializar
            context.getData().setSavedState(context.getState());
            GameSerializer.save(context.getData(), filename);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Loads a game state from a file.
     *
     * @param filename the file path to load from
     * @return true if the load was successful
     */
    public boolean load(String filename) {
        Game loaded = GameSerializer.load(filename);
        if (loaded == null) return false;
        context.restoreFromGame(loaded);
        pcs.firePropertyChange(PROP_STATE, null, null);
        return true;
    }
    // transitions

    /**
     * Starts a new game by resetting the model to its initial state.
     */
    public void newGame() {
        context.newGame();
        pcs.firePropertyChange(PROP_STATE, null, null);
    }

    /**
     * Enters the maintenance workshop.
     *
     * @return true if the transition was successful
     */
    public boolean enter() {
        boolean result = context.enter();
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * Exits the maintenance workshop back to the surface.
     *
     * @return true if the transition was successful
     */
    public boolean exit() {
        boolean result = context.exit();
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * Launches the drone with the given ID, starting the descent.
     *
     * @param droneId the ID of the drone to launch
     * @return true if the drone was found and launched
     */
    public boolean launch(int droneId) {
        boolean result = context.launch(droneId);
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result; }

    /**
     * The drone reaches the seabed after descending.
     *
     * @return true if the transition was successful
     */
    public boolean land() {
        boolean result = context.land();
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * Moves the drone one cell during descent, ascent, or seabed exploration.
     *
     * @param row the row displacement or target row
     * @param col the column displacement or target column
     * @return true if the move was valid and executed
     */
    public boolean move(int row, int col) {
        boolean result = context.move(row, col);
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * Attempts to collect an artifact at the drone's current position.
     *
     * @return true if an artifact was found and the puzzle was activated
     */
    public boolean collect() {
        boolean result = context.collect();
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * Starts the drone's ascent back to the surface.
     *
     * @return true if the transition was successful
     */
    public boolean ascend() {
        boolean result = context.ascend();
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * The drone reaches the surface after ascending successfully.
     *
     * @return true if the transition was successful
     */
    public boolean surface() {
        boolean result = context.surface();
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * Called when all artifacts have been collected. Triggers game won.
     *
     * @return true if all artifacts are collected
     */
    public boolean complete() {
        boolean result = context.complete();
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * Moves a piece in the 4x4 sliding puzzle.
     *
     * @param row the row of the piece to move
     * @param col the column of the piece to move
     * @return true if the move was valid
     */
    public boolean movePuzzlePiece(int row, int col) {
        boolean result = context.movePuzzlePiece(row, col);
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * Selects a drone in the maintenance workshop.
     *
     * @param droneId the ID of the drone to select
     * @return true if the drone was found and selected
     */
    public boolean selectDrone(int droneId) {
        boolean result = context.selectDrone(droneId);
        if (result) pcs.firePropertyChange(PROP_DATA, null, null);
        return result;
    }

    /**
     * Attempts to collect an ore at the drone's current position. Consumes extra fuel.
     *
     * @return true if an ore was collected
     */
    public boolean collectOre() {
        boolean result = context.collectOre();
        if (result) pcs.firePropertyChange(PROP_STATE, null, null);
        return result;
    }

    /**
     * Transfers fuel from the ship to the selected drone.
     *
     * @param amount the amount of fuel to transfer
     * @return true if the refuel was successful
     */
    public boolean refuel(int amount) {
        boolean result = context.refuel(amount);
        if (result) pcs.firePropertyChange(PROP_DATA, null, null);
        return result;
    }

    /**
     * Repairs the hull of the selected drone, consuming ship fuel.
     *
     * @return true if the repair was successful
     */
    public boolean repair() {
        boolean result = context.repair();
        if (result) pcs.firePropertyChange(PROP_DATA, null, null);
        return result;
    }

    /**
     * Upgrades the selected drone using collected minerals.
     *
     * @return true if the upgrade was successful
     */
    public boolean upgrade() {
        boolean result = context.upgrade();
        if (result) pcs.firePropertyChange(PROP_DATA, null, null);
        return result;
    }

    //get data

    /**
     * Returns the current state of the FSM.
     *
     * @return the current state
     */
    public DeepSeaState getState() { return context.getState(); }

    /**
     * Returns the ship's current fuel level.
     *
     * @return ship fuel
     */
    public int getShipFuel() { return context.getShipFuel(); }

    /**
     * Returns the ship's row position on the surface grid.
     *
     * @return ship row
     */
    public int getShipRow() { return context.getShipRow(); }

    /**
     * Returns the ship's column position on the surface grid.
     *
     * @return ship column
     */
    public int getShipCol() { return context.getShipCol(); }

    /**
     * Returns the ship's current mineral count.
     *
     * @return mineral count
     */
    public int getShipMinerals() { return context.getShipMinerals(); }

    /**
     * Returns the number of drones still available.
     *
     * @return available drone count (0-3)
     */
    public int getAvailableDronesCount() { return context.getAvailableDronesCount(); }

    /**
     * Returns the number of artifacts collected so far.
     *
     * @return collected artifact count
     */
    public int getArtifactsCollected() { return context.getArtifactsCollected(); }

    /**
     * Returns the number of artifacts still remaining to collect.
     *
     * @return remaining artifact count
     */
    public int getRemainingArtifacts() { return context.getRemainingArtifacts(); }

    /**
     * Returns an unmodifiable list of collected artifact IDs.
     *
     * @return immutable list of artifact IDs
     */
    public List<Integer> getCollectedArtifactIds() { return context.getCollectedArtifactIds(); }

    /**
     * Returns the number of rows in the surface grid.
     *
     * @return row count
     */
    public int getSurfaceGridRows() { return context.getSurfaceGridRows(); }

    /**
     * Returns the number of columns in the surface grid.
     *
     * @return column count
     */
    public int getSurfaceGridCols() { return context.getSurfaceGridCols(); }

    /**
     * Returns a deep copy of the current 4x4 puzzle board.
     * Value 0 represents the empty slot.
     *
     * @return 4x4 int array (safe copy)
     */
    public int[][] getPuzzleBoard() { return context.getPuzzleBoard(); }

    /**
     * Returns the number of moves made in the current puzzle attempt.
     *
     * @return move count
     */
    public int getPuzzleMoveCount() { return context.getPuzzleMoveCount(); }

    /**
     * Returns the row of the empty space in the puzzle.
     *
     * @return empty space row
     */
    public int getPuzzleEmptyRow() { return context.getPuzzleEmptyRow(); }

    /**
     * Returns the column of the empty space in the puzzle.
     *
     * @return empty space column
     */
    public int getPuzzleEmptyCol() { return context.getPuzzleEmptyCol(); }


    /**
     * Returns the current log messages.
     *
     * @return list of log messages
     */
    public List<String> getLog() {
        return DeepSeaLog.getInstance().getMessages();
    }

    /**
     * Clears all log messages.
     */
    public void clearLog() {
        DeepSeaLog.getInstance().clear();
        pcs.firePropertyChange(PROP_LOG, null, null);
    }

    /**
     * Saves the log messages to a file.
     *
     * @param filename the file path to save to
     * @return true if the save was successful
     */
    public boolean saveLog(String filename) {
        return DeepSeaLog.getInstance().save(filename);
    }


    //Para testes ----------------------------------------------------------------------

    public void forceSolvedPuzzle() {
        context.forceSolvedPuzzle();
        context.forceState(DeepSeaState.EXPLORING);
        pcs.firePropertyChange(PROP_STATE, null, null);
    }

    public void forceState(DeepSeaState state) {
        context.forceState(state);
        pcs.firePropertyChange(PROP_STATE, null, null);  // ← esta linha é essencial
    }
    public boolean hasCurrentDrone() {
        return context.hasCurrentDrone();
    }

    public int getTotalArtifacts() {
        return context.getTotalArtifacts();
    }

    public int getCurrentDroneFuel() {
        return context.getCurrentDroneFuel();
    }

    public int getCurrentDroneHullIntegrity() {
        return context.getCurrentDroneHullIntegrity();
    }

    public int getCurrentDroneRow() {
        return context.getCurrentDroneRow();
    }

    public int getCurrentDroneCol() {
        return context.getCurrentDroneCol();
    }

    public int getPuzzleMaxMoves() {
        return context.getPuzzleMaxMoves();
    }


    //DeapSeaCanvas -----------------------------------------------------------------------
    public boolean isSeaBedCellRevealed(int row, int col) {
        return context.isSeaBedCellRevealed(row, col);
    }

    public int getCurrentSeaBedRows() {
        return context.getCurrentSeaBedRows();
    }

    public int getCurrentSeaBedColumns() {
        return context.getCurrentSeaBedColumns();
    }

    public boolean isSeaBedCellMonster(int row, int col) {
        return context.isSeaBedCellMonster(row, col);
    }

    public boolean isSeaBedCellArtifact(int row, int col) {
        return context.isSeaBedCellArtifact(row, col);
    }

    public boolean isSeaBedCellOre(int row, int col) {
        return context.isSeaBedCellOre(row, col);
    }


    //MarineTrenchCanvas ------------------------------------------------------

    public boolean isTrenchCellRock(int row, int col) {
        return context.isTrenchCellRock(row, col);
    }

    public boolean isTrenchCellAnimal(int row, int col) {
        return context.isTrenchCellAnimal(row, col);
    }

    public boolean isTrenchCellCurrent(int row, int col) {
        return context.isTrenchCellCurrent(row, col);
    }

    public int getCurrentTrenchRows(){
        return context.getTrenchCellRow();
    }

    public int getCurrentTrenchColumns(){
        return context.getTrenchCellCol();
    }

}