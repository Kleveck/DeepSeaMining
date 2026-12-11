package pt.isec.pa.deepsea.model.data.element;

import java.io.Serializable;

/**
 * Represents a rock in the marine trench. It blocks the drone's movement.
 */
public class Rock extends CellElement implements Serializable {


    private static final long serialVersionUID = 1L;
    /**
     * Constructs a Rock at the given position.
     *
     * @param row the row of the cell
     * @param col the column of the cell
     */
    public Rock(int row, int col){
        super(row, col);

    }

    @Override
    public String toString() {
        return "Rock: ROW = " + getRow() + ", COL = " + getCol();
    }
}
