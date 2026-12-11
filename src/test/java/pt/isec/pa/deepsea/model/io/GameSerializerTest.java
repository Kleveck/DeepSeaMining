package pt.isec.pa.deepsea.model.io;

import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.game.Game;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class GameSerializerTest {

    @Test
    public void saveAndLoad() {
        String filename = "test_game_save.dat";

        Game game = new Game();
        GameSerializer.save(game, filename);

        File file = new File(filename);
        assertTrue(file.exists());

        Game loaded =  GameSerializer.load(filename);
        assertNotNull(loaded);

        file.delete();
    }

    @Test
    public void loadInvalidFile() {

        Game loadedGame = GameSerializer.load("file_does_not_exist.dat");

        assertNull(loadedGame);
    }
}
