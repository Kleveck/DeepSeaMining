package pt.isec.pa.deepsea.model.data.grid;

import pt.isec.pa.deepsea.model.data.element.CellElement;
import pt.isec.pa.deepsea.model.data.element.Rock;
import pt.isec.pa.deepsea.model.data.element.SeaAnimal;
import pt.isec.pa.deepsea.model.data.element.SeaCurrent;
import pt.isec.pa.deepsea.model.data.game.Game;
import pt.isec.pa.deepsea.model.data.support.Constants;

import java.io.Serializable;
import java.util.Random;

/**
 * Representa o fosso marinho utilizado nas fases de descida e subida do drone.
 *
 * Esta grelha pode conter:
 * - Rochas laterais (Rock), que delimitam o percurso;
 * - Obstáculos como animais marinhos (SeaAnimal) e correntes (SeaCurrent).
 *
 */
public class MarineTrench implements Serializable {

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
     * Grelha que representa o fosso marinho.
     */
    private final CellElement[][] trenchGrid;

    /**
     * Construtor do MarineTrench.
     *
     * Inicializa a grelha e gera as rochas laterais.
     */
    public MarineTrench() {
        this.random = new Random();
        this.rows = Constants.TRENCH_ROWS;
        this.columns = Constants.TRENCH_COLS;
        this.trenchGrid = new CellElement[rows][columns];

        createMarineTrench();
        generateObstacles();
    }

    /**
     * Obtém a instância do gerador de números aleatórios.
     *
     * Como o atributo Random é marcado como transient, não é serializado.
     * Após a desserialização do objeto, o método garante que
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
     * Inicializa a grelha e gera as rochas laterais.
     */
    private void createMarineTrench() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                trenchGrid[i][j] = null;
            }
        }

        generateSideRocks();
    }

    /**
     * Gera obstáculos aleatórios no fosso marinho.
     *
     * Os obstáculos incluem animais marinhos e correntes.
     */
    public void generateObstacles() {
        int totalObstacles = getRandom().nextInt(Constants.MAX_TRENCH_OBSTACLES + 1);

        int numSeaAnimals = getRandom().nextInt(totalObstacles + 1);
        int numSeaCurrents = totalObstacles - numSeaAnimals;

        generateSeaAnimals(numSeaAnimals);
        generateSeaCurrents(numSeaCurrents);
    }

    /**
     * Gera correntes marítimas em posições aleatórias.
     *
     * @param numSeaCurrents número de correntes a gerar
     */
    private void generateSeaCurrents(int numSeaCurrents) {
        int generatedSeaCurrents = 0;

        while (generatedSeaCurrents < numSeaCurrents) {
            int row = getRandom().nextInt(rows);
            int column = getRandom().nextInt(columns - 2) + 1;

            if (trenchGrid[row][column] == null) {
                trenchGrid[row][column] = new SeaCurrent(row, column, Game.getNextObstacleId());
                generatedSeaCurrents++;
            }
        }
    }

    /**
     * Gera animais marinhos em posições aleatórias.
     *
     * @param numSeaAnimals número de animais a gerar
     */
    private void generateSeaAnimals(int numSeaAnimals) {
        int generatedSeaAnimals = 0;

        while (generatedSeaAnimals < numSeaAnimals) {
            int row = getRandom().nextInt(rows);
            int column = getRandom().nextInt(columns - 2) + 1;

            if (trenchGrid[row][column] == null) {
                trenchGrid[row][column] = new SeaAnimal(row, column, Game.getNextObstacleId());
                generatedSeaAnimals++;
            }
        }
    }

    /**
     * Gera rochas laterais garantindo navegabilidade.
     *
     * A quantidade de rochas varia de forma controlada entre linhas
     * e não pode ultrapassar metade da largura da grelha.
     */
    private void generateSideRocks() {
        int previousLeftRocks = getRandom().nextInt((columns / 2) + 1);
        int previousRightRocks = getRandom().nextInt((columns / 2) - previousLeftRocks + 1);

        for (int row = 0; row < rows; row++) {
            int leftRocks;
            int rightRocks;

            if (row == 0) {
                leftRocks = previousLeftRocks;
                rightRocks = previousRightRocks;
            } else {
                do {
                    leftRocks = previousLeftRocks + getRandom().nextInt(3) - 1;
                    rightRocks = previousRightRocks + getRandom().nextInt(3) - 1;

                    if (leftRocks < 0) leftRocks = 0;
                    if (rightRocks < 0) rightRocks = 0;

                } while (leftRocks + rightRocks > columns / 2);
            }

            for (int col = 0; col < leftRocks; col++) {
                trenchGrid[row][col] = new Rock(row, col);
            }

            for (int col = columns - rightRocks; col < columns; col++) {
                trenchGrid[row][col] = new Rock(row, col);
            }

            previousLeftRocks = leftRocks;
            previousRightRocks = rightRocks;
        }
    }

    public int getValidTopStartColumn() {
        return getClosestFreeColumn(0);
    }

    public int getValidBottomStartColumn() {
        return getClosestFreeColumn(rows - 1);
    }

    private int getClosestFreeColumn(int row) {
        int center = columns / 2;

        for (int offset = 0; offset < columns; offset++) {
            int right = center + offset;
            int left = center - offset;

            if (right < columns && trenchGrid[row][right] == null) {
                return right;
            }

            if (left >= 0 && trenchGrid[row][left] == null) {
                return left;
            }
        }

        return -1;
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

        return trenchGrid[row][column];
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

        trenchGrid[row][column] = element;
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
        sb.append("MarineTrench ").append(rows).append("x").append(columns).append("\n");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (trenchGrid[i][j] == null) {
                    sb.append("[ ]");
                } else {
                    sb.append("[X]");
                }
            }
            sb.append("\n");
        }

        return sb.toString();
    }

}