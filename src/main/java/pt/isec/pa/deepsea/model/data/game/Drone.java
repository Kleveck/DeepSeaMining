package pt.isec.pa.deepsea.model.data.game;

import pt.isec.pa.deepsea.model.data.item.Artifact;
import pt.isec.pa.deepsea.model.data.support.Position;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a drone. Manages fuel, hull integrity, position and transported resources.
 */
public class Drone implements Serializable {

    private static final long serialVersionUID = 1L;
    private static int counter = 0;
    private int id;
    private int fuel;
    private int maxFuel;
    private int hullIntegrity; //integridade do casco do drone (blindagem)
    private int minerals;
    private List<Artifact> artifacts;
    private Position position;

    /**
     * Constructs a Drone with the given fuel values.
     * Hull integrity starts at 100 and position is set to -1 to indicate that the drone is on the ship.
     *
     * @param fuel the initial fuel level
     * @param maxFuel the maximum fuel level
     */
    public Drone(int fuel, int maxFuel) {
        this.id = ++counter;
        this.fuel = fuel;
        this.maxFuel = maxFuel;
        this.hullIntegrity = 100;
        this.minerals = 0;
        this.artifacts = new ArrayList<>();
        this.position = new Position(-1, -1);//-1 para indicar que está no navio, sem localização propria
    }

    /**
     * Returns the current fuel level.
     *
     * @return the fuel level
     */
    public int getFuel() { return fuel; }

    /**
     * Sets the fuel level.
     *
     * @param fuel the new fuel level
     */
    public void setFuel(int fuel) { this.fuel = fuel; }

    /**
     * Returns the maximum fuel level.
     *
     * @return the maximum fuel
     */
    public int getMaxFuel() { return maxFuel; }

    /**
     * Sets the maximum fuel level.
     *
     * @param maxFuel the new maximum fuel
     */
    public void setMaxFuel(int maxFuel) { this.maxFuel = maxFuel; }

    /**
     * Returns the current hull integrity.
     *
     * @return the hull integrity
     */
    public int getHullIntegrity() { return hullIntegrity; }

    /**
     * Sets the hull integrity.
     *
     * @param hullIntegrity the new hull integrity value
     */
    public void setHullIntegrity(int hullIntegrity) { this.hullIntegrity = hullIntegrity; }

    /**
     * Returns the number of minerals in the drone.
     *
     * @return the minerals
     */
    public int getMinerals() { return minerals; }

    /**
     * Sets the number of minerals carried by the drone.
     *
     * @param minerals the new minerals number
     */
    public void setMinerals(int minerals) { this.minerals = minerals; }

    /**
     * Returns the list of artifacts collected by the drone.
     *
     * @return the artifacts list
     */
    public List<Artifact> getArtifacts() { return artifacts; }

    /**
     * Returns the current row of the drone.
     *
     * @return the row
     */
    public int getRow() { return position.getRow(); }

    /**
     * Returns the current column of the drone.
     *
     * @return the column
     */
    public int getCol() { return position.getCol(); }

    /**
     * Sets the row position of the drone.
     *
     * @param row the new row
     */
    public void setRow(int row) { position.setRow(row); }

    /**
     * Sets the column position of the drone.
     *
     * @param col the new column
     */
    public void setCol(int col) { position.setCol(col); }

    @Override
    public String toString() {
        return "Drone: FUEL =" + fuel + "(" + maxFuel +"), HULL INTEGRITY ="
                + hullIntegrity +", MINERALS =" + minerals +", ARTIFACTS =" + artifacts.size();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Drone d = (Drone) obj;
        return this.id == d.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}