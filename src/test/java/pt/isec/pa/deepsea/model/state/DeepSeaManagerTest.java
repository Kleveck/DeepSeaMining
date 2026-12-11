package pt.isec.pa.deepsea.model.state;

import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.DeepSeaManager;

import static org.junit.jupiter.api.Assertions.*;

public class DeepSeaManagerTest {

    @Test
    void testInitialStateIsNavigating() {
        DeepSeaManager manager = new DeepSeaManager();
        assertEquals(DeepSeaState.NAVIGATING, manager.getState());
    }

    @Test
    void testEnterAndExitMaintenance() {
        DeepSeaManager manager = new DeepSeaManager();

        assertTrue(manager.enter());
        assertEquals(DeepSeaState.IN_MAINTENANCE, manager.getState());

        assertTrue(manager.exit());
        assertEquals(DeepSeaState.NAVIGATING, manager.getState());
    }

    @Test
    void testNavigateInvalidFromNavigating() {
        DeepSeaManager manager = new DeepSeaManager();
        assertFalse(manager.move(-1, -1));
    }

    @Test
    void testTransitionsIgnoredInWrongState() {
        DeepSeaManager manager = new DeepSeaManager();
        assertFalse(manager.ascend());
        assertFalse(manager.collect());
       // assertFalse(manager.solve());
    }
}
