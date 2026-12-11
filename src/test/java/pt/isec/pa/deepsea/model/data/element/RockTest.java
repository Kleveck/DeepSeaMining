package pt.isec.pa.deepsea.model.data.element;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RockTest {

    @Test
    void testPosition() {
        Rock r = new Rock(5, 8);
        assertEquals(5, r.getRow());
        assertEquals(8, r.getCol());
    }

    @Test
    void testToStringIsNotNull() {
        Rock r = new Rock(3, 6);
        assertNotNull(r.toString());
    }

    @Test
    void testRockIsNotNull() {
        Rock r = new Rock(2, 2);
        assertNotNull(r);
    }

    @Test
    void testTwoRocksAreNotSame() {
        Rock r1 = new Rock(1, 1);
        Rock r2 = new Rock(4, 7);
        assertNotSame(r1, r2);
    }
}