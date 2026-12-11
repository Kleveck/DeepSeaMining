package pt.isec.pa.deepsea.model.data.grid;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SurfaceCellTest {
    private SurfaceCell surfaceCell;
    private MarineTrench marineTrench;
    private SeaBed seaBed;

    @BeforeEach
    void setUp() {
        marineTrench = new MarineTrench();
        seaBed = new SeaBed();
        surfaceCell = new SurfaceCell(marineTrench, seaBed);
    }

    //Verifica Se guarda corretamente a marineTrench
    @Test
    void getMarineTrench() {
        assertEquals(marineTrench, surfaceCell.getMarineTrench());
    }

    //Verifica Se guarda corretamente o seaBed
    @Test
    void getSeaBed() {
        assertEquals(seaBed, surfaceCell.getSeaBed());
    }
}
