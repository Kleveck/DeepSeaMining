package pt.isec.pa.deepsea.model.data.item;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OreTest {

    @Test
    void testQuantity() {
        Ore o = new Ore(1, 2, 50);
        assertEquals(50, o.getQuantity());
    }

    @Test
    void testPosition() {
        Ore o = new Ore(3, 4, 10);
        assertEquals(3, o.getRow());
        assertEquals(4, o.getCol());
    }

    @Test
    void testQuantityIsPositive() {
        Ore o = new Ore(0, 0, 25);
        assertTrue(o.getQuantity() > 0);
    }

    @Test
    void testTwoOresSamePositionAreNotSame() {
        Ore o1 = new Ore(2, 2, 10);
        Ore o2 = new Ore(2, 2, 99);
        assertNotSame(o1, o2);
    }

    @Test
    void testToStringIsNotNull() {
        Ore o = new Ore(1, 1, 5);
        assertNotNull(o.toString());
    }
}