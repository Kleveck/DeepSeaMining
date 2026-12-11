package pt.isec.pa.deepsea.model.state.states;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.game.Game;

import static org.junit.jupiter.api.Assertions.*;

public class AscendingTest {
    private Game game;
    private Ascending ascending;

    @BeforeEach
    public void setUp() {
        game = new Game();
        game.selectDroneWithMostFuel();
        game.setCurrentDroneRow(game.getCurrentTrenchRows() - 1);
        game.setCurrentDroneCol(game.getCurrentTrenchColumns() / 2);

        ascending = new Ascending(null, game);

    }

    @Test
    public void moveUpDecFuelDecRow() {
        int initialFuel = game.getCurrentDroneFuel();
        int initialRow = game.getCurrentDroneRow();

        boolean result = ascending.move(-1, 0);

        assertTrue(result);
        assertEquals(initialRow - 1,  game.getCurrentDroneRow());
        assertEquals(initialFuel - 1, game.getCurrentDroneFuel());
    }

    @Test
    public void invalidMoveDown() {
        int initialFuel = game.getCurrentDroneFuel();
        int initialRow = game.getCurrentDroneRow();

        boolean result = ascending.move(1, 0);

        assertFalse(result);
        assertEquals(initialRow,  game.getCurrentDroneRow());
        assertEquals(initialFuel, game.getCurrentDroneFuel());
    }
}
