package pt.isec.pa.deepsea.model.state.states;

import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.data.support.Constants;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import pt.isec.pa.deepsea.model.state.DeepSeaStateAdapter;

/**
 * Represents the EXPLORING state of the game.
 * <p>
 * In this state, the drone is on the seabed and the player can move it
 * cell by cell to reveal the map, collect artifacts (triggering the puzzle),
 * or initiate the ascent back to the surface.
 * </p>
 * <p>
 * Each movement consumes fuel and may cause hull damage if the cell
 * contains a monster. If the drone runs out of fuel or hull integrity
 * reaches zero, the drone is lost.
 * </p>
 */
public class Exploring extends DeepSeaStateAdapter {

    /**
     * Constructs the Exploring state.
     *
     * @param context the FSM context
     * @param data the game data
     */
    public Exploring(DeepSeaContext context, Game data) { super(context, data); }

    /**
     * Moves the drone to the given position on the seabed.
     * Consumes fuel, reveals the target cell, and applies monster damage
     * if applicable. If the drone's fuel or hull integrity reaches zero,
     * the drone is lost.
     *
     * @param row the target row on the seabed grid
     * @param col the target column on the seabed grid
     * @return true if the move was successful, false if no drone is active
     */
    @Override
    public boolean move(int row, int col) {
        DeepSeaLog.getInstance().log("Exploring: move to (" + row + "," + col + ")");

        // verifica se existe um drone ativo
        if (!data.hasCurrentDrone()) return false;

        if (row < 0 || row >= data.getCurrentSeaBedRows()
                || col < 0 || col >= data.getCurrentSeaBedColumns()) {
            return false;
        }

        //consome combustivel
        data.setCurrentDroneFuel(data.getCurrentDroneFuel() - Constants.DRONE_SEABED_MOVE_FUEL_COST);

        // mostra celula no mapa do seabed
        data.revealSeaBedCell(row, col);

        // atualiza a posicao do drone
        data.setCurrentDroneRow(row);
        data.setCurrentDroneCol(col);

        // aplica dano caso a cecula tenha um monstro
        if (data.isSeaBedCellMonster(row, col)) {
            data.setCurrentDroneHullIntegrity(
                    data.getCurrentDroneHullIntegrity() - (int) Constants.DRONE_MONSTER_DAMAGE
            );
        }

        // verifica se drone ficou sem combustivel ou integridade do casco (por causa dos danos)
        if (data.getCurrentDroneFuel() <= 0 || data.getCurrentDroneHullIntegrity() <= 0) {
            DeepSeaLog.getInstance().log("Exploring: drone lost");
            data.removeCurrentDrone();
            if (data.getAvailableDronesCount() == 0 || data.getShipFuel() <= 0) {
                changeState(DeepSeaState.GAMEOVER);
            } else {
                changeState(DeepSeaState.NAVIGATING);
            }
            return true;
        }


        return true;
    }

    /**
     * Attempts to collect an artifact at the drone's current position.
     * If the current cell contains an artifact, the puzzle is reset and
     * the game transitions to {@link DeepSeaState#SOLVING_PUZZLE}.
     * The player must solve the puzzle to actually collect the artifact.
     *
     * @return true if an artifact was found and the puzzle was activated,
     *         false if no drone is active or no artifact at current position
     */
    @Override
    public boolean collect() {
        DeepSeaLog.getInstance().log("Exploring: collect attempt");

        // verifica de ha drone ativo
        if (!data.hasCurrentDrone()) return false;

        // verifica de celula atual tem artefacto
        if (!data.isSeaBedCellArtifact(data.getCurrentDroneRow(), data.getCurrentDroneCol())) return false;

        // faz reset ao jogo para estar limpo e passa para o estado solvingPuzzle
        data.resetPuzzle();
        changeState(DeepSeaState.SOLVING_PUZZLE);
        return true;
    }

    /**
     * Starts the drone's ascent back to the surface.
     * Transitions to {@link DeepSeaState#ASCENDING}. The player can
     * choose to ascend at any time during exploration.
     *
     * @return true always, ascending is always valid from EXPLORING
     */
    @Override
    public boolean ascend() {
        DeepSeaLog.getInstance().log("Exploring: ascend");

        //posiciona o drone
        data.placeDroneAtTrenchBottom();

        // muda para estado ascending
        changeState(DeepSeaState.ASCENDING);
        return true;
    }

    /**
     * Returns the current state identifier.
     *
     * @return {@link DeepSeaState#EXPLORING}
     */
    @Override
    public DeepSeaState getState() {
        return DeepSeaState.EXPLORING;
    }

    @Override
    public boolean collectOre() {

        DeepSeaLog.getInstance().log("Exploring: collect ore");

        if (!data.collectOreAtCurrentPosition()) {
                return false;
            }

        if (data.getCurrentDroneFuel() <= 0) {
            data.removeCurrentDrone();
            if (data.getAvailableDronesCount() == 0 || data.getShipFuel() <= 0) {
                changeState(DeepSeaState.GAMEOVER);
            } else {
                changeState(DeepSeaState.NAVIGATING);
            }
        }

            return true;
        }
}