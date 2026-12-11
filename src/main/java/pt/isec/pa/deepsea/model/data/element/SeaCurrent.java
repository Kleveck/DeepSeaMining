package pt.isec.pa.deepsea.model.data.element;

import java.io.Serializable;

/**
 * Represents a sea current found in the marine trench. It forces the drone to consume 2x the fuel.
 */
public class SeaCurrent extends Obstacle implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a SeaCurrent at the given position.
     *
     * @param row the row of the cell
     * @param col the column of the cell
     * @param id the unique ID of the sea current
     */
    public SeaCurrent(int row, int col, int id) {
        super(row, col, id);
    }

    @Override
    public String toString() {
        return "SeaCurrent: ID = " + getId() + ", ROW = " + getRow() + ", COL = " + getCol();
    }
}