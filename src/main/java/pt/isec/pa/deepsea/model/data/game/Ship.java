package pt.isec.pa.deepsea.model.data.game;

import pt.isec.pa.deepsea.model.data.item.Artifact;
import pt.isec.pa.deepsea.model.data.support.Position;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents the ship on the ocean surface. Manages fuel, minerals, collected artifacts, available drones and position.
 */
public class Ship implements Serializable {

    private static final long serialVersionUID = 1L;
    private int fuel;
    private int minerals;
    private List<Artifact> artifacts; //tem ordem, sao recolhidos sequencialmente
    private Set<Drone> drones; //sem ordem,nao se repetem
    private Position position;

    /**
     * Constructs a Ship at the given position with the given fuel level.
     * Minerals start at zero, artifacts and drones collections start empty.
     *
     * @param fuel the initial fuel level
     * @param row the initial row position on the surface grid
     * @param col the initial column position on the surface grid
     */
    public Ship(int fuel, int row, int col) {
        this.fuel = fuel;
        this.minerals = 0;
        this.artifacts = new ArrayList<>();
        this.drones = new HashSet<>();
        this.position = new Position(row, col);
    }

    /**
     * Returns the current fuel level of the ship.
     *
     * @return the fuel level
     */
    public int getFuel() { return fuel; }

    /**
     * Sets the current fuel level of the ship.
     *
     * @param fuel the new fuel level
     */
    public void setFuel(int fuel) { this.fuel = fuel; }

    /**
     * Returns the amount of minerals on the ship.
     *
     * @return the minerals
     */
    public int getMinerals() { return minerals; }

    /**
     * Sets the amount of minerals on the ship.
     *
     * @param minerals the new minerals amount
     */
    public void setMinerals(int minerals) { this.minerals = minerals; }

    /**
     * Returns the list of artifacts collected by the ship. Artifacts are ordered by collection order.
     *
     * @return the artifacts list
     */
    public List<Artifact> getArtifacts() { return artifacts; }

    /**
     * Returns the set of available drones on the ship.
     *
     * @return the drones set
     */
    public Set<Drone> getDrones() { return drones; }

    /**
     * Returns the current row position of the ship.
     *
     * @return the row
     */
    public int getRow() { return position.getRow(); }

    /**
     * Returns the current column position of the ship.
     *
     * @return the column
     */
    public int getCol() { return position.getCol(); }

    /**
     * Sets the row position of the ship.
     *
     * @param row the new row
     */
    public void setRow(int row) { position.setRow(row); }

    /**
     * Sets the column position of the ship.
     *
     * @param col the new column
     */
    public void setCol(int col) { position.setCol(col); }

    @Override
    public String toString() {
        return "Ship: FUEL =" + fuel + ", MINERALS =" + minerals
                +", ARTIFACTS =" + artifacts.size() + ", DRONES ="
                + drones.size() + ", POSITION =" + position;
    }
}
