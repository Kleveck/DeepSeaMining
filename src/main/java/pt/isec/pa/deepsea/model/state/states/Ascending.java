package pt.isec.pa.deepsea.model.state.states;

import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import pt.isec.pa.deepsea.model.state.DeepSeaStateAdapter;

/**
 * Estado responsável pela subida do drone no MarineTrench.
 *
 * Neste estado, o drone pode mover-se para cima ou lateralmente,
 * consumindo combustível a cada movimento e podendo sofrer dano
 * ao colidir com obstáculos.
 *
 * Transições possíveis:
 * - Para NAVIGATING ao atingir a superfície;
 * - Para LOST ou NAVIGATING caso o drone se perca.
 */
public class Ascending extends DeepSeaStateAdapter {

    public Ascending(DeepSeaContext context, Game data) {
        super(context, data);
    }

    @Override
    public DeepSeaState getState() { return DeepSeaState.ASCENDING; }

    /**
     * Executa o movimento do drone durante a subida.
     *
     * Permite apenas movimentos para cima ou laterais.
     * Aplica consumo de combustível e dano conforme o tipo de célula.
     *
     * @param row deslocamento na linha (-1, 0)
     * @param col deslocamento na coluna (-1, 0, 1)
     * @return true se o movimento for válido, false caso contrário
     */
    @Override
    public boolean move(int row, int col) {
        DeepSeaLog.getInstance().log("Ascending: move (" + row + "," + col + ")");
        // Apenas movimentos para os lados e para cima
        if (!((row == -1 && col == 0) || (row == 0 && col == -1) || (row == 0 && col == 1))) {
            return false;
        }

        if (!data.hasCurrentDrone()) {
            return false;
        }

        int newRow = data.getCurrentDroneRow() + row;
        int newCol = data.getCurrentDroneCol() + col;

        // Limites
        if (newRow < 0 || newRow >= data.getCurrentTrenchRows()
                || newCol < 0 || newCol >= data.getCurrentTrenchColumns()) {
            return false;
        }

        // Combustível base
        data.setCurrentDroneFuel(data.getCurrentDroneFuel() - 1);

        // Corrente tira 1 extra
        if (data.isCurrentTrenchCellSeaCurrent(newRow, newCol)) {
            data.setCurrentDroneFuel(data.getCurrentDroneFuel() - 1);
        }

        // Dano
        if (data.isCurrentTrenchCellDamaging(newRow, newCol)) {
            data.setCurrentDroneHullIntegrity(data.getCurrentDroneHullIntegrity() - data.getNextPrimeDamage());
        }

        // Atualizar posição
        data.setCurrentDroneRow(newRow);
        data.setCurrentDroneCol(newCol);

        // Verificar perda
        if (data.getCurrentDroneFuel() <= 0 || data.getCurrentDroneHullIntegrity() <= 0) {
            return loseDrone();
        }

        // Chegou à superfície
        if (newRow == 0) {
            return surface();
        }

        return true;
    }

    /**
     * Trata a chegada do drone à superfície.
     *
     * Efetua a transição para o estado NAVIGATING.
     *
     * @return true após a mudança de estado
     */
    @Override
    public boolean surface() {
        DeepSeaLog.getInstance().log("Ascending: reached surface");
        changeState(DeepSeaState.NAVIGATING);
        return true;
    }

    /**
     * Trata a perda do drone durante a subida.
     *
     * Remove o drone atual e verifica se ainda existem drones disponíveis.
     * Caso não existam drones ou combustível no navio, o jogo termina.
     *
     * @return true após a mudança de estado
     */
    public boolean loseDrone() {
        DeepSeaLog.getInstance().log("Ascending: drone lost");
        data.removeCurrentDrone();

        if (data.getAvailableDronesCount() == 0 || data.getShipFuel() <= 0) {
            changeState(DeepSeaState.GAMEOVER);
        } else {
            changeState(DeepSeaState.NAVIGATING);
        }

        return true;
    }
}

