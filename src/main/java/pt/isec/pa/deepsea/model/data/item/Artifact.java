package pt.isec.pa.deepsea.model.data.item;

import java.io.Serializable;

/**
 * Represents an artifact found on the seabed. Each artifact has a unique ID managed by the Game class.
 */
public class Artifact extends Item implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an Artifact at the given position.
     *
     * @param row the row of the cell
     * @param col the column of the cell
     * @param id the unique ID of the artifact
     */
    private int id;

    public Artifact(int row, int col, int id) {
        super(row, col);
        this.id = id;
    }

    /**
     * Returns the unique ID of the artifact.
     *
     * @return the artifact ID
     */
    public int getId() { return id; }

    @Override
    public String toString() {
        return "Artifact: ID = " + id + ", ROW = " + getRow() + ", COL = " + getCol();
    }
}
