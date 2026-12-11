package pt.isec.pa.deepsea.model.data.element;

import java.io.Serializable;

/**
 * Represents a sea animal found in the marine trench. It damages the drone's hull integrity.
 */
public class SeaAnimal extends Obstacle implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a SeaAnimal at the given position.
     *
     * @param row the row of the cell
     * @param col the column of the cell
     * @param id the unique ID of the sea animal
     */
    public SeaAnimal(int row, int col, int id) {
        super(row, col, id);
    }

    @Override
    public String toString() {
        return "SeaAnimal: ID = " + getId() + ", ROW = " + getRow() + ", COL = " + getCol();
    }
}
