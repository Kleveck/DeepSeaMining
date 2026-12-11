package pt.isec.pa.deepsea.model.data.support;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositionTest {

    @Test
    void testConstructorAndGetters() {
        Position pos = new Position(3, 7);
        assertEquals(3, pos.getRow());
        assertEquals(7, pos.getCol());
    }

    @Test
    void testSetters() {
        Position pos = new Position(0, 0);
        pos.setRow(5);
        pos.setCol(10);
        assertEquals(5, pos.getRow());
        assertEquals(10, pos.getCol());
    }
}
