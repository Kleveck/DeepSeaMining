package pt.isec.pa.deepsea.model.data.element;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeaCurrentTest {

    @Test
    void testPosition() {
        SeaCurrent sC = new SeaCurrent(1, 2, 3);
        assertEquals(1, sC.getRow());
        assertEquals(2, sC.getCol());
    }

    @Test
    void testGetId() {
        SeaCurrent sC = new SeaCurrent(0, 0, 1001);
        assertEquals(1001, sC.getId());
    }

    @Test
    void testToStringIsNotNull() {
        SeaCurrent sC = new SeaCurrent(1, 1, 1002);
        assertNotNull(sC.toString());
    }
}