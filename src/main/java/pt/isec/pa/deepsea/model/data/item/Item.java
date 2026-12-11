package pt.isec.pa.deepsea.model.data.item;

import pt.isec.pa.deepsea.model.data.element.CellElement;

import java.io.Serializable;

/**
 * Abstract class for items that can be collected by the drone on the seabed.
 */
public abstract class Item extends CellElement implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an Item at the given position.
     *
     * @param row the row of the cell
     * @param col the column of the cell
     */
    Item(int row, int col){
        super(row, col);
    }

    @Override
    public abstract String toString();
}
