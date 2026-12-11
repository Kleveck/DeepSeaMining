package pt.isec.pa.deepsea.model.data.support;

import java.io.Serializable;

/**
 * Represents a position in a grid with row and column number
 */
public class Position implements Serializable {

    private static final long serialVersionUID = 1L;
    private int row;
    private int col;

    /**
     * Constructs a Position with the given row and column
     *
     * @param row the row
     * @param col the column
     */
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * Returns the row
     *
     * @return the row
     */
    public int getRow() { return row; }

    /**
     * Returns the column
     *
     * @return the column
     */
    public int getCol() { return col; }


    /**
     * Sets the row
     *
     * @param row the new row
     */
    public void setRow(int row) { this.row = row; }

    /**
     * Sets the column
     *
     * @param col the new column
     */
    public void setCol(int col) { this.col = col; }

    @Override
    public String toString() {
        return "(" + row + ", " + col + ")";
    }
}
