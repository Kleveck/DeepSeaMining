package pt.isec.pa.deepsea.model.data.element;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeaAnimalTest {

    @Test
    void testGetPosition() {
        SeaAnimal sA = new SeaAnimal(1, 2, 1001);
        assertEquals(1, sA.getRow());
        assertEquals(2, sA.getCol());
    }

    @Test
    void testGetId() {
        SeaAnimal sA = new SeaAnimal(0, 0, 1001);
        assertEquals(1001, sA.getId());
    }

    @Test
    void testToStringIsNotNull() {
        SeaAnimal sA = new SeaAnimal(2, 2, 1001);
        assertNotNull(sA.toString());
    }
}