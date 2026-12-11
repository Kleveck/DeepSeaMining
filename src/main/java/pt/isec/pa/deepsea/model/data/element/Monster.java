package pt.isec.pa.deepsea.model.data.element;

import java.io.Serializable;

/**
 * Represents a monster found on the seabed. It damages the drone's hull integrity.
 */
public class Monster extends Obstacle implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a Monster at the given position.
     *
     * @param row the row of the cell
     * @param col the column of the cell
     * @param id the unique ID of the monster
     */
    public Monster(int row, int col, int id) {
        super(row, col, id);
    }

    @Override
    public String toString(){
        return "Monster: ID = " + getId() + ", ROW = " + getRow() + ", COL = " + getCol();
    }
}
