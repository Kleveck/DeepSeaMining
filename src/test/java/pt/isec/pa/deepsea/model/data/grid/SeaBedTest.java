package pt.isec.pa.deepsea.model.data.grid;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.support.Constants;

import static org.junit.jupiter.api.Assertions.*;

public class SeaBedTest {

    private SeaBed seaBed;

    @BeforeEach
    void setUp() {
        seaBed = new SeaBed();
    }

    //Verificar se foi criado com colunas e linhas certas
    @Test
    void getRowsAndColumns() {
        assertEquals(Constants.SEABED_ROWS, seaBed.getRows());
        assertEquals(Constants.SEABED_COLS, seaBed.getColumns());
    }

    //Verificar se as cells começam todas não reveladas
    @Test
    void cellsStartHidden() {
        for (int i = 0; i < seaBed.getRows(); i++) {
            for (int j = 0; j < seaBed.getColumns(); j++) {
                assertFalse(seaBed.isCellRevealed(i, j));
            }
        }
    }

    //Testar os limites do array
    @Test
    void getCellElementInvalidPosition() {
        assertNull(seaBed.getCellElement(-1, 0));
        assertNull(seaBed.getCellElement(0, -1));
        assertNull(seaBed.getCellElement(Constants.SEABED_ROWS, 0));
        assertNull(seaBed.getCellElement(0, Constants.SEABED_COLS));
    }

    //Verificar se colocou pelo menos um minério ou artefacto
    @Test
    void generatedElementsExist() {
        boolean foundElement = false;

        for (int i = 0; i < seaBed.getRows(); i++) {
            for (int j = 0; j < seaBed.getColumns(); j++) {
                if (seaBed.getCellElement(i, j) != null) {
                    foundElement = true;
                    break;
                }
            }
        }

        assertTrue(foundElement);
    }
}
