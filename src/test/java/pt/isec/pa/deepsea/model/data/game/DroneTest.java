package pt.isec.pa.deepsea.model.data.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DroneTest {
    private Drone d;

    @BeforeEach
    void start() {
        d = new Drone(75, 150);
    }

    @Test
    void testInitialHullIntegrityIsHundred() {
        assertEquals(100, d.getHullIntegrity());
    }

    @Test
    void testFuelNotHigherMaxFuel() {
        assertTrue(d.getFuel() <= d.getMaxFuel());
    }

    @Test
    void testDroneStartsAtInvalidPosition() {
        assertEquals(-1, d.getRow());
        assertEquals(-1, d.getCol());
    }

    @Test
    void testArtifactListStartsEmpty() {
        assertNotNull(d.getArtifacts());
        assertEquals(0, d.getArtifacts().size());
    }

    @Test
    void testUpdatingFuel() {
        d.setFuel(30);
        assertEquals(30, d.getFuel());
    }

    @Test
    void testUpdatingPosition() {
        d.setRow(3);
        d.setCol(5);
        assertEquals(3, d.getRow());
        assertEquals(5, d.getCol());
    }

    @Test
    void testMineralsStartAtZero() {
        assertEquals(0, d.getMinerals());
    }
}