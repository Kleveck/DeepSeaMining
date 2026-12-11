package pt.isec.pa.deepsea.model.data.grid;

import pt.isec.pa.deepsea.model.data.element.CellElement;
import pt.isec.pa.deepsea.model.data.element.Monster;
import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.data.item.Artifact;
import pt.isec.pa.deepsea.model.data.item.Ore;
import pt.isec.pa.deepsea.model.data.support.Constants;

import java.io.Serializable;
import java.util.Random;

/**
 * Representa a grelha do fundo do mar.
 *
 * Esta grelha contém os elementos que podem ser encontrados durante a fase
 * de exploração, tais como:
 * - Minérios (Ore);
 * - Artefactos (Artifact) com ID unico;
 * - Monstros (Monster) com ID unico, gerados quando a grelha fica ativa.
 *
 */
public class SeaBed implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Gerador de números aleatórios.
     */
    private transient Random random;

    /**
     * Número de linhas da grelha.
     */
    private final int rows;

    /**
     * Número de colunas da grelha.
     */
    private final int columns;

    /**
     * Grelha que contém os elementos do fundo do mar.
     */
    private final CellElement[][] seaBedGrid;

    /**
     * Grelha que indica se uma célula já foi revelada.
     */
    private final boolean[][] revealedCells;

    /**
     * Indica se os monstros já foram gerados para esta grelha.
     */
    private boolean monstersGenerated = false;

    /**
     * Construtor do SeaBed.
     *
     * Inicializa a grelha e gera os elementos iniciais (minérios e artefactos).
     */
    public SeaBed() {
        this.random = new Random();
        this.rows = Constants.SEABED_ROWS;
        this.columns = Constants.SEABED_COLS;
        this.seaBedGrid = new CellElement[rows][columns];
        this.revealedCells = new boolean[rows][columns];

        createSeaBed();
    }

    /**
     * Obtém a instância do gerador de números aleatórios.
     *
     * Como o atributo Random é marcado como transient, não é serializado.
     * Após a desserialização do objeto, este método garante que o gerador
     * é recriado automaticamente quando necessário
     *
     * @return instância válida de Random
     */
    private Random getRandom() {
        if (random == null) {
            random = new Random();
        }
        return random;
    }

    /**
     * Inicializa a grelha e gera os elementos do fundo do mar.
     */
    private void createSeaBed() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                seaBedGrid[i][j] = null;
                revealedCells[i][j] = false;
            }
        }

        generateArtifacts(Constants.NUM_ARTIFACTS_PER_SEABED);
        generateOres(Constants.NUM_ORES_PER_SEABED);
    }

    /**
     * Gera minérios em posições aleatórias da grelha.
     *
     * @param numOres número de minérios a gerar
     */
    private void generateOres(int numOres) {
        int generatedOres = 0;

        while (generatedOres < numOres) {
            int row = getRandom().nextInt(rows);
            int column = getRandom().nextInt(columns);

            if (seaBedGrid[row][column] == null) {
                int amount = getRandom().nextInt(Constants.MAX_ORE_AMOUNT) + 1;
                seaBedGrid[row][column] = new Ore(row, column, amount);
                generatedOres++;
            }
        }
    }

    /**
     * Gera artefactos em posições aleatórias da grelha.
     *
     * Cada artefacto é criado com um identificador único.
     *
     * @param numArtifacts número de artefactos a gerar
     */
    private void generateArtifacts(int numArtifacts) {
        int generatedArtifacts = 0;

        while (generatedArtifacts < numArtifacts) {
            int row = getRandom().nextInt(rows);
            int column = getRandom().nextInt(columns);

            if (seaBedGrid[row][column] == null) {
                seaBedGrid[row][column] = new Artifact(row, column, Game.getNextArtifactId());
                generatedArtifacts++;
            }
        }
    }

    /**
     * Gera monstros em posições aleatórias da grelha.
     *
     * Os monstros são gerados apenas em células:
     * - Vazias;
     * - Ainda não reveladas.
     *
     *  Cada monstro é criado com um identificador único,
     *  usando o mesmo contador global dos obstáculos.
     */
    public void generateMonsters() {
        if (monstersGenerated)
            return;

        int maxMonsters = Constants.MAX_SEABED_MONSTERS;
        int generatedMonsters = 0;

        while (generatedMonsters < maxMonsters) {
            int row = getRandom().nextInt(rows);
            int column = getRandom().nextInt(columns);

            if (seaBedGrid[row][column] == null && !revealedCells[row][column]) {
                seaBedGrid[row][column] = new Monster(row, column, Game.getNextObstacleId());
                generatedMonsters++;
            }
        }

        monstersGenerated = true;
    }

    /**
     * Ativa a grelha do fundo do mar.
     *
     * Deve ser chamado quando o drone chega ao fundo,
     * garantindo que os monstros são gerados nesse momento.
     */
    public void activateSeaBed() {
        generateMonsters();
    }

    /**
     * Obtém o elemento de uma célula.
     *
     * @param row linha
     * @param column coluna
     * @return elemento da célula ou null se inválido
     */
    public CellElement getCellElement(int row, int column) {
        if (row < 0 || column < 0 || row >= rows || column >= columns) {
            return null;
        }

        return seaBedGrid[row][column];
    }

    /**
     * Define o elemento de uma célula.
     *
     * @param row linha
     * @param column coluna
     * @param element elemento a colocar
     */
    public void setCellElement(int row, int column, CellElement element) {
        if (row < 0 || column < 0 || row >= rows || column >= columns) {
            return;
        }

        seaBedGrid[row][column] = element;
    }

    /**
     * Verifica se uma célula já foi revelada.
     *
     * @param row linha
     * @param column coluna
     * @return true se revelada, false caso contrário
     */
    public boolean isCellRevealed(int row, int column) {
        if (row < 0 || column < 0 || row >= rows || column >= columns) {
            return false;
        }

        return revealedCells[row][column];
    }

    /**
     * Define o estado de revelação de uma célula.
     *
     * @param row linha
     * @param column coluna
     * @param revealed estado da célula
     */
    public void setCellRevealed(int row, int column, boolean revealed) {
        if (row < 0 || column < 0 || row >= rows || column >= columns) {
            return;
        }

        revealedCells[row][column] = revealed;
    }

    /**
     * Obtém o número de linhas.
     *
     * @return número de linhas
     */
    public int getRows() {
        return rows;
    }

    /**
     * Obtém o número de colunas.
     *
     * @return número de colunas
     */
    public int getColumns() {
        return columns;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SeaBed ").append(rows).append("x").append(columns).append("\n");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (seaBedGrid[i][j] == null) {
                    sb.append("[ ]");
                } else {
                    sb.append("[X]");
                }
            }
            sb.append("\n");
        }

        return sb.toString();
    }

    public boolean isOre(int row, int col) {
        return seaBedGrid[row][col] instanceof Ore;
    }
}