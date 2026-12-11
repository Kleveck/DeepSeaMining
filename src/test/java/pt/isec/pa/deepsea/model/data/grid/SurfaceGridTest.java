package pt.isec.pa.deepsea.model.data.grid;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.isec.pa.deepsea.model.data.support.Constants;

import static org.junit.jupiter.api.Assertions.*;

public class SurfaceGridTest {
    private SurfaceGrid surfaceGrid;

    @BeforeEach
    void setUp() {
        surfaceGrid = new SurfaceGrid();
    }

    //verifica o numero de linhas e colunas
    @Test
    void getRowsAndColumns() {
        assertEquals(Constants.SURFACE_ROWS, surfaceGrid.getRows());
        assertEquals(Constants.SURFACE_COLS, surfaceGrid.getColumns());
    }

    //Verifica se uma certa cell não está a null
    @Test
    void getCellValidPosition() {
        assertNotNull(surfaceGrid.getCell(0, 0));
    }

    //Testa posições fora dos limites
    @Test
    void getCellInvalidPosition() {
        assertNull(surfaceGrid.getCell(-1, 0));
        assertNull(surfaceGrid.getCell(0, -1));
        assertNull(surfaceGrid.getCell(Constants.SURFACE_ROWS, 0));
        assertNull(surfaceGrid.getCell(0, Constants.SURFACE_COLS));
    }
}
