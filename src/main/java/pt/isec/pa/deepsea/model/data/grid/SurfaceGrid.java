package pt.isec.pa.deepsea.model.data.grid;

import pt.isec.pa.deepsea.model.data.support.Constants;

import java.io.Serializable;

/**
 * Representa a grelha da superfície do oceano.
 *
 * Esta grelha é composta por várias SurfaceCell, onde cada célula
 * contém a informação necessária para iniciar uma expedição:
 * - Um fosso marinho (MarineTrench);
 * - Um fundo do mar (SeaBed).
 *
 * A dimensão da grelha é definida através de constantes.
 */
public class SurfaceGrid implements Serializable {


    private static final long serialVersionUID = 1L;

    /**
     * Número de linhas da grelha.
     */
    private final int rows;

    /**
     * Número de colunas da grelha.
     */
    private final int columns;

    /**
     * Estrutura bidimensional que representa a grelha da superfície.
     */
    private final SurfaceCell[][] surfaceGrid;

    /**
     * Construtor da SurfaceGrid.
     *
     * Inicializa a grelha com as dimensões definidas nas constantes
     * e cria todas as células da superfície.
     */
    public SurfaceGrid() {
        this.rows = Constants.SURFACE_ROWS;
        this.columns = Constants.SURFACE_COLS;
        this.surfaceGrid = new SurfaceCell[rows][columns];

        createSurfaceGrid();
    }

    /**
     * Cria e inicializa todas as células da grelha da superfície.
     *
     * Cada célula é associada a um novo MarineTrench e a um novo SeaBed.
     */
    private void createSurfaceGrid() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                surfaceGrid[i][j] = new SurfaceCell(new MarineTrench(), new SeaBed());
            }
        }
    }

    /**
     * Obtém o número de linhas da grelha.
     *
     * @return número de linhas
     */
    public int getRows() {
        return rows;
    }

    /**
     * Obtém o número de colunas da grelha.
     *
     * @return número de colunas
     */
    public int getColumns() {
        return columns;
    }

    /**
     * Obtém uma célula específica da grelha.
     *
     * @param row linha da célula
     * @param column coluna da célula
     * @return SurfaceCell correspondente ou null se os índices forem inválidos
     */
    public SurfaceCell getCell(int row, int column) {
        if (row < 0 || column < 0 || row >= rows || column >= columns) {
            return null;
        }

        return surfaceGrid[row][column];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SurfaceGrid ").append(rows).append("x").append(columns).append("\n");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                sb.append("[ ]");
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}