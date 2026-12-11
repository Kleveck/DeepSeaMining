package pt.isec.pa.deepsea.model.state.states;

import pt.isec.pa.deepsea.model.state.DeepSeaContext;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link InMaintenance} state.
 */
class InMaintenanceTest {

    private DeepSeaContext context;

    @BeforeEach
    void setUp() {
        context = new DeepSeaContext();
        // Transition to IN_MAINTENANCE
        context.enter();
        assertEquals(DeepSeaState.IN_MAINTENANCE, context.getState());
    }

    // -------------------------------------------------------------------------
    // Test 1 — exit transitions back to NAVIGATING
    // -------------------------------------------------------------------------

    /**
     * Verifies that calling exit() transitions the game back to NAVIGATING.
     */
    @Test
    void testExitTransitionsToNavigating() {
        boolean result = context.exit();

        assertTrue(result, "exit() should always return true from IN_MAINTENANCE");
        assertEquals(DeepSeaState.NAVIGATING, context.getState(),
                "State should transition back to NAVIGATING after exit");
    }

    // -------------------------------------------------------------------------
    // Test 2 — selectDrone valid
    // -------------------------------------------------------------------------

    /**
     * Verifies that selecting a drone with a valid ID returns true
     * and remains in IN_MAINTENANCE state.
     */
    @Test
    void testSelectDroneValid() {
        // Get the ID of the first available drone
        int droneId = context.getFirstDroneId();

        boolean result = context.selectDrone(droneId);

        assertTrue(result, "selectDrone() should return true for a valid drone ID");
        assertEquals(DeepSeaState.IN_MAINTENANCE, context.getState(),
                "State should remain IN_MAINTENANCE after selecting a drone");
    }

    // -------------------------------------------------------------------------
    // Test 3 — repair valid
    // -------------------------------------------------------------------------

    /**
     * Verifies that repairing a drone with damaged hull and sufficient ship fuel:
     * - Returns true
     * - Increases the drone's hull integrity
     * - Decreases the ship's fuel
     */
    @Test
    void testRepairValid() {
        // Select a drone
        int droneId = context.getFirstDroneId();
        context.selectDrone(droneId);

        // Damage the drone hull
        context.setCurrentDroneHullIntegrity(50);
        int fuelBefore = context.getShipFuel();

        boolean result = context.repair();

        assertTrue(result, "repair() should return true when drone is damaged and ship has fuel");
        assertTrue(context.getCurrentDroneHullIntegrity() > 50,
                "Drone hull integrity should increase after repair");
        assertTrue(context.getShipFuel() < fuelBefore,
                "Ship fuel should decrease after repair");
    }

    // -------------------------------------------------------------------------
    // Test 4 — repair invalid (no fuel)
    // -------------------------------------------------------------------------

    /**
     * Verifies that repairing a drone when the ship has no fuel:
     * - Returns false
     * - Does not change the drone's hull integrity
     */
    @Test
    void testRepairInvalidNoFuel() {
        // Select a drone and damage it
        int droneId = context.getFirstDroneId();
        context.selectDrone(droneId);
        context.setCurrentDroneHullIntegrity(50);

        // Remove all ship fuel
        context.setShipFuel(0);

        boolean result = context.repair();

        assertFalse(result, "repair() should return false when ship has no fuel");
        assertEquals(50, context.getCurrentDroneHullIntegrity(),
                "Drone hull integrity should not change after failed repair");
    }
}