package pt.isec.pa.deepsea.model.data.grid;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.element.Rock;
import pt.isec.pa.deepsea.model.data.support.Constants;

import static org.junit.jupiter.api.Assertions.*;

public class MarineTrenchTest {

    private MarineTrench marineTrench;

    @BeforeEach
    void setUp() {
        marineTrench = new MarineTrench();
    }


    //Verificar se a MarineTrench foi bem criada
    @Test
    void createMarineTrenchCorrectDimensions() {
        assertEquals(Constants.TRENCH_ROWS, marineTrench.getRows());
        assertEquals(Constants.TRENCH_COLS, marineTrench.getColumns());

        assertNotNull(marineTrench.getCellElement(0, 0));
    }

    //Verificar se as rochas laterais foram geradas
    @Test
    void sideRocksAreGenerated() {
        boolean foundRock = false;

        for (int i = 0; i < marineTrench.getRows(); i++) {
            for (int j = 0; j < marineTrench.getColumns(); j++) {
                if (marineTrench.getCellElement(i, j) instanceof Rock) {
                    foundRock = true;
                    break;
                }
            }
            if (foundRock) break;
        }

        assertTrue(foundRock);
    }
}
