package pt.isec.pa.deepsea.model.data.element;

import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.item.Ore;

import static org.junit.jupiter.api.Assertions.*;

class CellElementTest {

    @Test
    void testGetRow() {
        Ore o = new Ore(1, 2, 3);
        assertEquals(1, o.getRow());
    }

    @Test
    void testGetCol() {
        Rock r = new Rock(2, 2);
        assertEquals(2, r.getCol());
    }

    @Test
    void testToStringIsNotNull() {
        Rock r = new Rock(1, 2);
        assertNotNull(r.toString());
    }
}