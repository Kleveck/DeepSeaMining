package pt.isec.pa.deepsea.model.data.item;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArtifactTest {

    @Test
    void testTwoArtifactsSamePositionAreNotSame() {
        Artifact a = new Artifact(2, 2, 1);
        Artifact b = new Artifact(2, 2, 2);
        assertNotSame(a, b);
    }

    @Test
    void testGetPosition() {
        Artifact a = new Artifact(1, 2, 3);
        assertEquals(1, a.getRow());
        assertEquals(2, a.getCol());
    }
}