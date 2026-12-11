package pt.isec.pa.deepsea.model.state;

import pt.isec.pa.deepsea.model.data.game.Game;

/**
 * Abstract adapter class that provides default implementations for all transitions declared in IDeepSeaState.
 */
public abstract class DeepSeaStateAdapter implements IDeepSeaState {
    protected DeepSeaContext context;
    protected Game data;

    /**
     * Constructs a state with the context and data.
     *
     * @param context the FSM context
     * @param data the game data
     */
    protected DeepSeaStateAdapter(DeepSeaContext context, Game data) {
        this.context = context;
        this.data = data;
    }

    protected void changeState(DeepSeaState newState) {
        context.changeState(newState.createState(context, data));
    }

    @Override
    public boolean collectOre(){return false;}

    @Override
    public boolean enter() { return false; }

    @Override
    public boolean launch(int droneId) { return false; }

    @Override
    public boolean complete() { return false; }

    @Override
    public boolean exit() { return false; }

    @Override
    public boolean selectDrone(int droneId){ return false; }
    @Override
    public boolean refuel(int amount){ return false; }
    @Override
    public boolean repair(){ return false; }
    @Override
    public boolean upgrade(){ return false; }

    @Override
    public boolean land() { return false; }

    @Override
    public boolean move(int row, int col) { return false; }

    @Override
    public boolean collect() { return false; }

    @Override
    public boolean ascend() { return false; }

    @Override
    public boolean surface() { return false; }

    @Override
    public boolean movePuzzlePiece(int row, int col) { return false; }

    @Override
    public DeepSeaState getState() {
        return null;
    }

}
