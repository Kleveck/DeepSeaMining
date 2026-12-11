package pt.isec.pa.deepsea.model.data.game;

import pt.isec.pa.deepsea.model.data.element.CellElement;
import pt.isec.pa.deepsea.model.data.element.Rock;
import pt.isec.pa.deepsea.model.data.element.SeaAnimal;
import pt.isec.pa.deepsea.model.data.element.SeaCurrent;
import pt.isec.pa.deepsea.model.data.grid.MarineTrench;
import pt.isec.pa.deepsea.model.data.grid.SurfaceCell;
import pt.isec.pa.deepsea.model.data.grid.SurfaceGrid;
import pt.isec.pa.deepsea.model.data.item.Artifact;
import pt.isec.pa.deepsea.model.data.item.Ore;
import pt.isec.pa.deepsea.model.data.support.Constants;
import pt.isec.pa.deepsea.model.data.support.Puzzle;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


/**
 * Main class of the data model for the Deep Sea Mining game.
 * <p>
 * Aggregates all game components: the surface grid, the ship (which contains
 * the drones), and the puzzle mini-game. Also manages the prime number sequence
 * used for hull damage and the global ID counters for obstacles and artifacts.
 * </p>
 * <p>
 * This class does not expose internal object references — all data is returned
 * as primitive types, enumerations, or immutable collections.
 * </p>
 */

public class Game implements Serializable {

    private static final long serialVersionUID = 1L;

    // State
    private final SurfaceGrid surfaceGrid;
    private final Ship ship;
    private final Puzzle puzzle;
    private Drone currentDrone;
    private DeepSeaState savedState;

    // Global obstacle ID counter, shared across all expedition locations.
    private static int nextObstacleId;

    // Global artifact ID counter, shared across all expedition locations.
    private static int nextArtifactId;

    // Index into the prime number sequence used for hull integrity damage.
    private int primeSequenceIndex;

    // Pre-generated list of prime numbers used for hull damage calculation.
    private final List<Integer> primeSequence;

    private int activeCellRow;
    private int activeCellCol;


    // Constructor -------------------------------------------------------


    /**
     * Creates a new Game instance and initialises all components.
     */
    public Game() {
        this.primeSequenceIndex = 0;
        this.primeSequence = generatePrimes(50);
        this.currentDrone = null;

        this.surfaceGrid = new SurfaceGrid();
        this.ship = new Ship(
                Constants.SHIP_INITIAL_FUEL,
                Constants.SURFACE_ROWS / 2,
                Constants.SURFACE_COLS / 2
        );
        this.puzzle = new Puzzle();

        nextObstacleId = Constants.OBSTACLE_ID_START;
        nextArtifactId = Constants.ARTIFACT_ID_START;
        initDrones();
    }


    public DeepSeaState getSavedState() {
        return savedState;
    }

    public void setSavedState(DeepSeaState state) {
        this.savedState = state;
    }

    // Initialisation -------------------------------------------------------

    /**
     * Creates the initial set of drones and adds them to the ship.
     */

    private void initDrones() {
        for (int i = 0; i < Constants.INITIAL_DRONES; i++) {
            ship.getDrones().add(new Drone(
                    Constants.DRONE_INITIAL_FUEL,
                    Constants.DRONE_MAX_FUEL
            ));
        }
    }


    // Internal access — package-private only -------------------------------------------------------


    /**
     * Returns the internal SurfaceGrid reference.
     * Package-private — only accessible within the model.data package.
     *
     * @return the surface grid
     */
    SurfaceGrid getSurfaceGrid() {
        return surfaceGrid;
    }

    /**
     * Returns the internal Ship reference.
     * Package-private — only accessible within the model.data package.
     *
     * @return the ship
     */
    Ship getShip() {
        return ship;
    }

    /**
     * Returns the internal Puzzle reference.
     * Package-private — only accessible within the model.data package.
     *
     * @return the puzzle
     */
    Puzzle getPuzzle() {
        return puzzle;
    }



    // Ship data — public, primitives only -------------------------------------------------------

    /**
     * Returns the current fuel level of the ship.
     *
     * @return ship fuel
     */
    public int getShipFuel() {
        return ship.getFuel();
    }

    /**
     * Returns the current row of the ship on the surface grid.
     *
     * @return ship row
     */
    public int getShipRow() {
        return ship.getRow();
    }

    /**
     * Returns the current column of the ship on the surface grid.
     *
     * @return ship column
     */
    public int getShipCol() {
        return ship.getCol();
    }

    /**
     * Returns the current mineral count on the ship.
     *
     * @return ship minerals
     */
    public int getShipMinerals() {
        return ship.getMinerals();
    }

    /**
     * Returns the number of artifacts collected so far.
     *
     * @return collected artifact count
     */
    public int getArtifactsCollected() {
        return ship.getArtifacts().size();
    }

    /**
     * Returns an unmodifiable list of collected artifact IDs.
     *
     * @return immutable list of artifact IDs
     */
    public List<Integer> getCollectedArtifactIds() {
        List<Integer> ids = new ArrayList<>();
        for (Artifact a : ship.getArtifacts()) {
            ids.add(a.getId());
        }
        return Collections.unmodifiableList(ids);
    }

    /**
     * Returns the number of drones currently available on the ship.
     *
     * @return available drone count
     */
    public int getAvailableDronesCount() {

        return ship.getDrones().size();
    }

    public boolean isPuzzleOutOfMoves() {

        return puzzle.noMoreMoves();
    }

    public void resetPuzzle() {
        puzzle.reset();
    }

    public boolean movePuzzlePiece(int row, int col) {
        return puzzle.movePiece(row, col);
    }



    // Puzzle data — public, primitives only --------------------------------------------------------

    /**
     * Returns a deep copy of the current puzzle board state.
     *
     * @return 4x4 int array with piece values (0 = empty space)
     */
    public int[][] getPuzzleBoard() {

        return puzzle.getBoard();
    }

    /**
     * Returns the current move count of the puzzle.
     *
     * @return puzzle move count
     */
    public int getPuzzleMoveCount() {

        return puzzle.getMoveCount();
    }

    /**
     * Returns the current row of the empty space in the puzzle.
     *
     * @return empty space row
     */
    public int getPuzzleEmptyRow() {

        return puzzle.getEmptyRow();
    }

    /**
     * Returns the current column of the empty space in the puzzle.
     *
     * @return empty space column
     */
    public int getPuzzleEmptyCol() {
        return puzzle.getEmptyCol();
    }



    // Prime Number Sequence --------------------------------------------------------

    /**
     * Pre-generates a list of the first {@code count} prime numbers.
     * The sequence starts with 1 as per the game specification.
     *
     * @param count number of values to generate
     * @return list starting with 1 followed by primes
     */
    private List<Integer> generatePrimes(int count) {
        List<Integer> primes = new ArrayList<>();
        primes.add(1);
        int candidate = 2;
        while (primes.size() < count) {
            if (isPrime(candidate)) primes.add(candidate);
            candidate++;
        }
        return primes;
    }

    /**
     * Checks whether a given number is prime.
     *
     * @param n the number to check
     * @return true if prime, false otherwise
     */
    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    /**
     * Returns the next hull damage value from the prime sequence
     * and advances the index.
     *
     * @return next damage value in the prime sequence
     */
    public int getNextPrimeDamage() {
        if (primeSequenceIndex >= primeSequence.size()) {
            primeSequence.addAll(generatePrimes(primeSequence.size() + 50));
        }
        return primeSequence.get(primeSequenceIndex++);
    }

    /**
     * Resets the prime sequence index to 0.
     * Must be called at the start of each new drone expedition.
     */
    public void resetPrimeSequence() {

        primeSequenceIndex = 0;
    }


    // ID counters  ----------------------------------------------------------------------

    /**
     * Returns the next available obstacle ID and increments the counter.
     *
     * @return next obstacle ID
     */
    public static int getNextObstacleId() {
        return nextObstacleId++;
    }

    /**
     * Returns the current obstacle ID counter value without incrementing.
     *
     * @return current obstacle ID
     */
    public static int getCurrentObstacleId() {
        return nextObstacleId;
    }

    /**
     * Returns the next available artifact ID and increments the counter.
     *
     * @return next artifact ID
     */
    public static int getNextArtifactId() {
        return nextArtifactId++;
    }

    /**
     * Returns the current artifact ID counter value without incrementing.
     *
     * @return current artifact ID
     */
    public static int getCurrentArtifactId() {
        return nextArtifactId;
    }


    // toString ----------------------------------------------------------------------


    /**
     * Returns a summary of the current game state, useful for debugging.
     */
    @Override
    public String toString() {
        return "Game{" +
                "shipFuel=" + ship.getFuel() +
                ", artifactsCollected=" + ship.getArtifacts().size() + "/" + Constants.TOTAL_ARTIFACTS +
                ", dronesAvailable=" + ship.getDrones().size() +
                ", nextObstacleId=" + nextObstacleId +
                '}';
    }

    public boolean hasCurrentDrone() {

        return currentDrone != null;
    }

    public int getCurrentDroneFuel() {

        return currentDrone != null ? currentDrone.getFuel() : -1;
    }

    public void setCurrentDroneFuel(int fuel) {

        if (currentDrone != null) currentDrone.setFuel(fuel);
    }

    public int getCurrentDroneHullIntegrity() {

        return currentDrone != null ? currentDrone.getHullIntegrity() : -1;
    }

    public void setCurrentDroneHullIntegrity(int value) {
        if (currentDrone != null) currentDrone.setHullIntegrity(value);
    }

    public int getCurrentDroneRow() {

        return currentDrone != null ? currentDrone.getRow() : -1;
    }

    public void setCurrentDroneRow(int row) {

        if (currentDrone != null) currentDrone.setRow(row);
    }

    public int getCurrentDroneCol() {

        return currentDrone != null ? currentDrone.getCol() : -1;
    }

    public void setCurrentDroneCol(int col) {

        if (currentDrone != null) currentDrone.setCol(col);
    }

    public int getCurrentDroneMaxFuel() {

        return currentDrone != null ? currentDrone.getMaxFuel() : -1;
    }

    public int getCurrentDroneMinerals() {

        return currentDrone != null ? currentDrone.getMinerals() : 0;
    }

    public void removeCurrentDrone() {
        if (currentDrone != null) {
            ship.getDrones().remove(currentDrone);
            currentDrone = null;
        }
    }

    public boolean isSeaBedCellMonster(int row, int col) {
        SurfaceCell cell = surfaceGrid.getCell(activeCellRow, activeCellCol);
        if (cell == null) return false;
        return cell.getSeaBed().getCellElement(row, col)
                instanceof pt.isec.pa.deepsea.model.data.element.Monster;
    }

    public boolean isSeaBedCellArtifact(int row, int col) {
        SurfaceCell cell = surfaceGrid.getCell(activeCellRow, activeCellCol);
        if (cell == null) return false;
        return cell.getSeaBed().getCellElement(row, col)
                instanceof pt.isec.pa.deepsea.model.data.item.Artifact;
    }

    public void revealSeaBedCell(int row, int col) {
        SurfaceCell cell = surfaceGrid.getCell(activeCellRow, activeCellCol);
        if (cell != null) {
            cell.getSeaBed().setCellRevealed(row, col, true);
        }
    }

    public boolean isSeaBedCellRevealed(int row, int col) {
        SurfaceCell cell = surfaceGrid.getCell(activeCellRow, activeCellCol);
        if (cell == null) return false;

        return cell.getSeaBed().isCellRevealed(row, col);
    }

    public int getCurrentSeaBedRows() {
        SurfaceCell cell = surfaceGrid.getCell(activeCellRow, activeCellCol);
        if (cell == null) return -1;

        return cell.getSeaBed().getRows();
    }

    public int getCurrentSeaBedColumns() {
        SurfaceCell cell = surfaceGrid.getCell(activeCellRow, activeCellCol);
        if (cell == null) return -1;

        return cell.getSeaBed().getColumns();
    }

    public boolean isSeaBedCellOre(int row, int col) {

        SurfaceCell cell = surfaceGrid.getCell(activeCellRow, activeCellCol);

        if (cell == null)
            return false;

        return cell.getSeaBed().isOre(row, col);
    }

    public boolean isPuzzleSolved() {
        return puzzle.isSolved();
    }



    // ------------------------------------------------------------------------------------



    public int getCurrentTrenchRows() {
        SurfaceCell cell = surfaceGrid.getCell(ship.getRow(), ship.getCol());
        if (cell == null) return -1;
        return cell.getMarineTrench().getRows();
    }

    public int getCurrentTrenchColumns() {
        SurfaceCell cell = surfaceGrid.getCell(ship.getRow(), ship.getCol());
        if (cell == null) return -1;
        return cell.getMarineTrench().getColumns();
    }

    public boolean isCurrentTrenchCellSeaCurrent(int row, int col) {
        SurfaceCell cell = surfaceGrid.getCell(ship.getRow(), ship.getCol());
        if (cell == null) return false;
        return cell.getMarineTrench().getCellElement(row, col) instanceof SeaCurrent;
    }

    public boolean isCurrentTrenchCellRock(int row, int col) {
        SurfaceCell cell = surfaceGrid.getCell(ship.getRow(), ship.getCol());

        if (cell == null)
            return false;

        return cell.getMarineTrench()
                .getCellElement(row, col) instanceof Rock;
    }

    public boolean isCurrentTrenchCellSeaAnimal(int row, int col) {
        SurfaceCell cell = surfaceGrid.getCell(ship.getRow(), ship.getCol());

        if (cell == null)
            return false;

        return cell.getMarineTrench()
                .getCellElement(row, col) instanceof SeaAnimal;
    }

    public boolean selectDroneWithMostFuel() {
        if (ship.getDrones().isEmpty()) {
            currentDrone = null;
            return false;
        }

        List<Drone> drones = new ArrayList<>(ship.getDrones());
        drones.sort(Comparator.comparingInt(Drone::getFuel).reversed());

        currentDrone = drones.get(0);
        return true;
    }



    // Navigating -----------------------------------------------------------------------------

    public boolean navigate(int row, int col) {
        // Validar limites da grelha
        if (row < 0 || row >= Constants.SURFACE_ROWS ||
                col < 0 || col >= Constants.SURFACE_COLS) {
            return false;
        }

        // Validar adjacência — apenas um passo de cada vez
        int rowDiff = Math.abs(row - ship.getRow());
        int colDiff = Math.abs(col - ship.getCol());
        if (rowDiff > 1 || colDiff > 1 || (rowDiff == 0 && colDiff == 0)) {
            return false;
        }

        // Validar combustível suficiente
        if (ship.getFuel() < Constants.SHIP_MOVE_FUEL_COST) {
            return false;
        }

        // Mover e consumir combustível
        ship.setRow(row);
        ship.setCol(col);
        ship.setFuel(ship.getFuel() - Constants.SHIP_MOVE_FUEL_COST);

        return true;
    }


    public boolean launch(int droneId) {
        Drone drone = ship.getDrones().stream()
                .filter(d -> d.hashCode() == droneId)
                .findFirst()
                .orElse(null);

        if (drone == null) return false;

        MarineTrench trench = surfaceGrid
                .getCell(activeCellRow, activeCellCol)
                .getMarineTrench();

        currentDrone = drone;
        activeCellRow = ship.getRow();
        activeCellCol = ship.getCol();
        currentDrone.setRow(0);
        currentDrone.setCol(trench.getValidTopStartColumn());

        return true;
    }

    public boolean placeDroneAtTrenchBottom() {
        if (currentDrone == null) return false;

        MarineTrench trench = surfaceGrid
                .getCell(activeCellRow, activeCellCol)
                .getMarineTrench();

        currentDrone.setRow(trench.getRows() - 1);
        currentDrone.setCol(trench.getValidBottomStartColumn());

        return true;
    }

    public int getRemainingArtifacts() {
        return Constants.TOTAL_ARTIFACTS - ship.getArtifacts().size();
    }

    // InMaintenance -----------------------------------------------------------------------------


    public boolean selectDrone(int droneId) {
        Drone drone = ship.getDrones().stream()
                .filter(d -> d.hashCode() == droneId)
                .findFirst()
                .orElse(null);

        if (drone == null) return false;

        currentDrone = drone;
        return true;
    }


    public boolean refuelDrone(int amount) {
        if (currentDrone == null) return false;
        if (amount <= 0) return false;
        if (ship.getFuel() <= 0) return false;

        int spaceInDrone = currentDrone.getMaxFuel() - currentDrone.getFuel();
        if (spaceInDrone <= 0) return false;

        int actualTransfer = Math.min(amount, Math.min(ship.getFuel(), spaceInDrone));
        ship.setFuel(ship.getFuel() - actualTransfer);
        currentDrone.setFuel(currentDrone.getFuel() + actualTransfer);

        return true;
    }


    public boolean repairDrone() {
        if (currentDrone == null) return false;
        if (ship.getFuel() < Constants.REPAIR_FUEL_COST) return false;
        if (currentDrone.getHullIntegrity() >= Constants.DRONE_MAX_INTEGRITY) return false;

        ship.setFuel(ship.getFuel() - Constants.REPAIR_FUEL_COST);
        int newIntegrity = Math.min(
                currentDrone.getHullIntegrity() + Constants.REPAIR_INTEGRITY_RESTORE,
                Constants.DRONE_MAX_INTEGRITY
        );
        currentDrone.setHullIntegrity(newIntegrity);

        return true;
    }


    public boolean upgradeDrone() {
        if (currentDrone == null) return false;
        if (ship.getMinerals() < Constants.UPGRADE_MINERAL_COST) return false;

        ship.setMinerals(ship.getMinerals() - Constants.UPGRADE_MINERAL_COST);
        currentDrone.setMaxFuel(currentDrone.getMaxFuel() + Constants.UPGRADE_FUEL_BONUS);

        return true;
    }


    //Ore ------------------------------------------------------------------------------

    public boolean hasOreAtCurrentPosition() {
        if (currentDrone == null) return false;

        SurfaceCell cell = surfaceGrid.getCell(activeCellRow, activeCellCol);
        if (cell == null) return false;

        int row = currentDrone.getRow();
        int col = currentDrone.getCol();

        CellElement element = cell.getSeaBed().getCellElement(row, col);

        return element instanceof Ore;
    }


    public boolean collectOreAtCurrentPosition() {
        if (currentDrone == null) return false;

        SurfaceCell cell = surfaceGrid.getCell(activeCellRow, activeCellCol);
        if (cell == null) return false;

        int row = currentDrone.getRow();
        int col = currentDrone.getCol();

        CellElement element = cell.getSeaBed().getCellElement(row, col);

        if (!(element instanceof Ore ore)) {
            return false;
        }

        if (currentDrone.getFuel() < Constants.DRONE_ORE_COLLECT_FUEL_COST) {
            return false;
        }

        currentDrone.setFuel(currentDrone.getFuel() - Constants.DRONE_ORE_COLLECT_FUEL_COST);
        currentDrone.setMinerals(currentDrone.getMinerals() + ore.getQuantity());

        cell.getSeaBed().setCellElement(row, col, null);

        return true;
    }


    //Para testes ----------------------------------------------------------------------

    public void forceSolvedPuzzle() {
        puzzle.forceSolved();
    }

    public void setShipFuel(int fuel) { ship.setFuel(fuel); }

    public void forceAllArtifactsCollected() {
        for (int i = 0; i < Constants.TOTAL_ARTIFACTS; i++) {
            ship.getArtifacts().add(new Artifact(0, 0, getNextArtifactId()));
        }
    }
    public int getFirstDroneId() {
        return ship.getDrones().stream()
                .findFirst()
                .map(Drone::hashCode)
                .orElse(-1);
    }

    public int getSurfaceRows() {
        return Constants.SURFACE_ROWS;
    }

    public int getSurfaceCols() {
        return Constants.SURFACE_COLS;
    }
    //Para textUI ----------------------------------------------------------------------

    public int getTotalArtifacts() { return Constants.TOTAL_ARTIFACTS; }
    public int getPuzzleMaxMoves() { return Constants.PUZZLE_MAX_MOVES; }

    public void placeDroneAtSeaBedCenter() {
        int row = getCurrentSeaBedRows() / 2;
        int col = getCurrentSeaBedColumns() / 2;

        currentDrone.setRow(row);
        currentDrone.setCol(col);

        currentDrone.setRow(row);
        currentDrone.setCol(col);

        revealSeaBedCell(row, col);
    }


    public boolean isCurrentTrenchCellDamaging(int row, int col) {
        SurfaceCell cell = surfaceGrid.getCell(ship.getRow(), ship.getCol());
        if (cell == null) return false;
        return cell.getMarineTrench().getCellElement(row, col) instanceof Rock || cell.getMarineTrench().getCellElement(row, col) instanceof SeaAnimal;
    }
}