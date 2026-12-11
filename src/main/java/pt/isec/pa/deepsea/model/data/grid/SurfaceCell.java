package pt.isec.pa.deepsea.model.data.grid;

import java.io.Serializable;

/**
 * Representa uma célula da grelha da superfície do oceano.
 *
 * Cada célula está associada a:
 * - Um fosso marinho (MarineTrench), utilizado nas fases de descida/subida;
 * - Um fundo do mar (SeaBed), utilizado na fase de exploração.
 *
 */
public class SurfaceCell implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Fosso marinho associado a esta célula.
     */
    private final MarineTrench marineTrench;

    /**
     * Fundo do mar associado a esta célula.
     */
    private final SeaBed seaBed;

    /**
     * Construtor da SurfaceCell.
     *
     * @param marineTrench fosso marinho associado
     * @param seaBed fundo do mar associado
     * @throws IllegalArgumentException se algum dos parâmetros for null
     */
    public SurfaceCell(MarineTrench marineTrench, SeaBed seaBed){

        if (marineTrench == null || seaBed == null)
            throw new IllegalArgumentException("Erro ao Criar a SurfaceCell");

        this.marineTrench = marineTrench;
        this.seaBed = seaBed;
    }

    /**
     * Obtém o fosso marinho associado.
     *
     * @return MarineTrench
     */
    public MarineTrench getMarineTrench() {
        return marineTrench;
    }

    /**
     * Obtém o fundo do mar associado.
     *
     * @return SeaBed
     */
    public SeaBed getSeaBed() {
        return seaBed;
    }

    @Override
    public String toString() {
        return "SurfaceCell{" +
                "marineTrench=" + marineTrench +
                ", seaBed=" + seaBed +
                '}';
    }
}