package pt.isec.pa.deepsea.model.data.item;

import java.io.Serializable;

/**
 * Represents an ore found on the seabed. It can be collected by the drone and exchanged for upgrades.
 */
public class Ore extends Item implements Serializable {

    private static final long serialVersionUID = 1L;
    private int quantity;

    /**
     * Constructs an Ore at the given position with the given quantity.
     *
     * @param row the row of the cell
     * @param col the column of the cell
     * @param quantity the amount of ore
     */
    public Ore(int row, int col, int quantity) {
        super(row, col);
        this.quantity = quantity;
    }

    /**
     * Returns the amount of ore available.
     *
     * @return the quantity
     */
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return "Ore: ROW = " + getRow() + ", COL = " + getCol() + ", QUANTITY =" + quantity;
    }
}
