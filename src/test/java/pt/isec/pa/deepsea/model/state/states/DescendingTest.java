package pt.isec.pa.deepsea.model.state.states;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.game.Game;


import static org.junit.jupiter.api.Assertions.*;

public class DescendingTest {

    private Game game;
    private Descending descending;


    @BeforeEach
    void setUp() {
        game = new Game();
        game.selectDroneWithMostFuel();
        game.setCurrentDroneRow(0);
        game.setCurrentDroneCol(game.getCurrentTrenchColumns() / 2);

        descending = new Descending(null, game);

    }

    @Test
    void moveDownDecFuelIncRow() {
        int initialFuel = game.getCurrentDroneFuel();
        int initialRow = game.getCurrentDroneRow();

        // Move o drone para baixo
        boolean result = descending.move(1, 0);

        // Deve ser um movimento válido
        assertTrue(result);

        // O drone deve ter descido uma linha
        assertEquals(initialRow + 1, game.getCurrentDroneRow());

        // Deve consumir 1 de combustível
        assertEquals(initialFuel - 1, game.getCurrentDroneFuel());
    }


    @Test
    void moveInvalid() {
        int initialRow = game.getCurrentDroneRow();
        int initialFuel = game.getCurrentDroneFuel();

        // Movimento inválido (subir durante Descending)
        boolean result = descending.move(-1, 0);

        // Deve falhar
        assertFalse(result);

        // Posição não deve mudar
        assertEquals(initialRow, game.getCurrentDroneRow());

        // Combustível não deve mudar
        assertEquals(initialFuel, game.getCurrentDroneFuel());
    }
}
