package pt.isec.pa.deepsea.model.data.element;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonsterTest {

    @Test
    void testGetPosition() {
        Monster m = new Monster(1, 2, 1001);
        assertEquals(1, m.getRow());
        assertEquals(2, m.getCol());
    }

    @Test
    void testGetId() {
        Monster m = new Monster(0, 0, 1001);
        assertEquals(1001, m.getId());
    }


    @Test
    void testToStringNotNull() {
        Monster m = new Monster(2, 4, 1001);
        assertNotNull(m.toString());
    }
}
