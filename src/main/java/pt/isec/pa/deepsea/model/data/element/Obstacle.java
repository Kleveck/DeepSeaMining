package pt.isec.pa.deepsea.model.data.element;

import java.io.Serializable;

/**
 * Abstract class for obstacles found in the marine trench and seabed. Each obstacle has a unique ID managed by the Game class.
 */
public abstract class Obstacle extends CellElement implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;

    /**
     * Constructs an Obstacle at the given position.
     *
     * @param row the row of the cell
     * @param col the column of the cell
     * @param id the unique ID of the obstacle
     */
    Obstacle(int row, int col, int id) {
        super(row, col);
        this.id = id;
    }

    /**
     * Returns the unique ID of the obstacle.
     *
     * @return the obstacle ID
     */
    public int getId(){ return id; }

    @Override
    public abstract String toString();//cada classe tem de implementar este metodo

}
