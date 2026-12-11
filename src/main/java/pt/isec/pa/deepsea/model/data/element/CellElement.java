package pt.isec.pa.deepsea.model.data.element;

import pt.isec.pa.deepsea.model.data.support.Position;

import java.io.Serializable;

/**
 * Abstract class for all elements that can occupy a cell in the game grids (marine trench and seabed).
 */
public abstract class CellElement implements Serializable {

    private static final long serialVersionUID = 1L;

    private Position position;


    /**
     * Constructs a CellElement at the given position.
     *
     * @param row the row of the cell
     * @param col the column of the cell
     */

    public CellElement(int row, int col) {
        this.position = new Position(row, col);
    }

    /**
     * Returns the row of the cell.
     *
     * @return the row
     */
    public int getRow() { return position.getRow(); }

    /**
     * Returns the column of the cell.
     *
     * @return the column
     */
    public int getCol() { return position.getCol(); }

    @Override
    public abstract String toString();
}
