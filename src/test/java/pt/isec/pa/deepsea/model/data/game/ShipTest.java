package pt.isec.pa.deepsea.model.data.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ShipTest {
    private Ship s;

    @BeforeEach
    void start() {
        s = new Ship(100, 7, 7);
    }

    @Test
    void testGetFuel() {
        assertEquals(100, s.getFuel());
    }

    @Test
    void testMineralsIsZero() {
        assertEquals(0, s.getMinerals());
    }

    @Test
    void testDronesIsEmpty() {
        assertNotNull(s.getDrones());
        assertEquals(0, s.getDrones().size());
    }

    @Test
    void testArtifactsIsEmpty() {
        assertNotNull(s.getArtifacts());
        assertEquals(0, s.getArtifacts().size());
    }

    @Test
    void testPosition() {
        assertEquals(7, s.getRow());
        assertEquals(7, s.getCol());
    }

    @Test
    void testUpdatingFuel() {
        s.setFuel(50);
        assertEquals(50, s.getFuel());
    }
}