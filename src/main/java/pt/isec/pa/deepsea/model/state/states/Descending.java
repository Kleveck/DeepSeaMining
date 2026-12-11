package pt.isec.pa.deepsea.model.state.states;

import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.io.DeepSeaLog;
import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import pt.isec.pa.deepsea.model.state.DeepSeaStateAdapter;

/**
 * Estado responsável pela descida do drone no MarineTrench.
 *
 * Neste estado, o drone pode mover-se para baixo ou lateralmente,
 * consumindo combustível a cada movimento e podendo sofrer dano
 * ao colidir com obstáculos.
 *
 * Transições possíveis:
 * - Para EXPLORING ao atingir o fundo;
 * - Para NAVIGATING ou LOST caso o drone se perca.
 */
public class Descending extends DeepSeaStateAdapter {
    public Descending(DeepSeaContext context, Game data) {
        super(context, data);
    }

    @Override
    public DeepSeaState getState() {
        return DeepSeaState.DESCENDING;
    }


    /**
     * Executa o movimento do drone durante a descida.
     *
     * Permite apenas movimentos para baixo ou laterais.
     * Aplica consumo de combustível e dano conforme o tipo de célula.
     *
     * @param row deslocamento na linha (1, 0)
     * @param col deslocamento na coluna (-1, 0, 1)
     * @return true se o movimento for válido, false caso contrário
     */
    @Override
    public boolean move(int row, int col) {
        DeepSeaLog.getInstance().log("Descending: move (" + row + "," + col + ")");
        //Apenas movimentos para os lados e para baixo
        if(!((row == 1 && col == 0) || (row == 0 && col == -1) || (row == 0 && col == 1))){
            return false;
        }

        if (!data.hasCurrentDrone()) {
            return false;
        }


        int newRow = data.getCurrentDroneRow() + row;
        int newCol = data.getCurrentDroneCol() + col;

        //verificar se a nova posição é válida
        if (newRow < 0 || newRow >= data.getCurrentTrenchRows() || newCol < 0 || newCol >= data.getCurrentTrenchColumns()) {
            return false;
        }

        //Consume base de combustivel
        data.setCurrentDroneFuel(data.getCurrentDroneFuel() - 1);


        if (data.isCurrentTrenchCellSeaCurrent(newRow, newCol)) {
            data.setCurrentDroneFuel(data.getCurrentDroneFuel() - 1);
        }

        //Rocha ou animal = dano
        if (data.isCurrentTrenchCellDamaging(newRow, newCol)) {
            data.setCurrentDroneHullIntegrity(data.getCurrentDroneHullIntegrity() - data.getNextPrimeDamage());
        }

        //Atualizar a pos do drone
        data.setCurrentDroneRow(newRow);
        data.setCurrentDroneCol(newCol);

        //Verificar se o drone se perdeu
        if (data.getCurrentDroneFuel() <= 0 || data.getCurrentDroneHullIntegrity() <= 0) {
            return loseDrone();
        }

        if (newRow == data.getCurrentTrenchRows() - 1) {
            return land();
        }

        return true;
    }

    /**
     * Trata a chegada do drone ao fundo do fosso marinho.
     *
     * Efetua a transição para o estado EXPLORING.
     *
     * @return true após a mudança de estado
     */
    @Override
    public boolean land() {
        DeepSeaLog.getInstance().log("Descending: landed");

        data.placeDroneAtSeaBedCenter();

        changeState(DeepSeaState.EXPLORING);
        return true;
    }

    /**
     * Trata a perda do drone durante a descida.
     *
     * Remove o drone atual e verifica se ainda existem drones disponíveis.
     * Caso não existam drones ou combustível no navio, o jogo termina.
     *
     * @return true após a mudança de estado
     */

    public boolean loseDrone() {
        DeepSeaLog.getInstance().log("Descending: drone lost");
        data.removeCurrentDrone();

        if (data.getAvailableDronesCount() == 0 || data.getShipFuel() <= 0) {
            changeState(DeepSeaState.GAMEOVER);
        } else {
            changeState(DeepSeaState.NAVIGATING);
        }

        return true;
    }

}