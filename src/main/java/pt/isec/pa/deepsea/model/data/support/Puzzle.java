package pt.isec.pa.deepsea.model.data.support;

import java.io.Serializable;
import java.util.Random;

public class Puzzle implements Serializable {

    private static final long serialVersionUID = 1L;
    private int[][] board; //4x4 grid
    private int emptyRow; //Current row of the empty space.
    private int emptyCol; //Current column of the empty space.

    private int moveCount;
    //Variaveis private é uma garantia de que as regras do jogo são sempre respeitadas, independentemente de quem usa a classe


    // Constructor --------------------------------------------------------
    public Puzzle() {
        board = new int[Constants.PUZZLE_ROWS][Constants.PUZZLE_COLS];
        reset();
    }

    //Resets puzzle ; Should be called each time the player attempts to collect a new artifact.
    public void reset() {
        moveCount = 0;
        initSolvedBoard();
        shuffle();
    }


    //move peca no puzzle
    public boolean movePiece(int row, int col) {
        if (!isValidPosition(row, col)) return false;
        swapWithEmpty(row, col);
        moveCount++;
        return true;
    }



    // verifica se puzzle foi resolvido
    public boolean isSolved() {
        int expected = 1;
        for (int row = 0; row < Constants.PUZZLE_ROWS; row++) {
            for (int col = 0; col < Constants.PUZZLE_COLS; col++) {
                if (row == Constants.PUZZLE_ROWS - 1 && col == Constants.PUZZLE_COLS - 1) {
                    return board[row][col] == 0;
                }
                if (board[row][col] != expected++) return false;
            }
        }
        return true;
    }

    public boolean noMoreMoves() {
        return moveCount >= Constants.PUZZLE_MAX_MOVES;
    }

    //Initialises the board in the solved configuration
    private void initSolvedBoard() {
        int value = 1;
        for (int row = 0; row < Constants.PUZZLE_ROWS; row++) {
            for (int col = 0; col < Constants.PUZZLE_COLS; col++) {
                if (row == Constants.PUZZLE_ROWS - 1 && col == Constants.PUZZLE_COLS - 1) {
                    board[row][col] = 0;
                    emptyRow = row;
                    emptyCol = col;
                } else {
                    board[row][col] = value++;
                }
            }
        }
    }

    //Shuffles the board by performing a series of random valid moves,
    private void shuffle() {
        Random random = new Random();
        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};

        int shuffleMoves = 200;
        for (int i = 0; i < shuffleMoves; i++) {
            int dir = random.nextInt(4);
            int newRow = emptyRow + dRow[dir];
            int newCol = emptyCol + dCol[dir];
            if (isValidPosition(newRow, newCol)) {
                swapWithEmpty(newRow, newCol);
            }
        }
    }

    // Checks whether the given position is within the grid bounds.
    private boolean isValidPosition(int row, int col) {
        return row >= 0 && row < Constants.PUZZLE_ROWS &&
                col >= 0 && col < Constants.PUZZLE_COLS;
    }

    // Swaps the piece at (newRow, newCol) with the empty space
    private void swapWithEmpty(int newRow, int newCol) {
        board[emptyRow][emptyCol] = board[newRow][newCol];
        board[newRow][newCol] = 0;
        emptyRow = newRow;
        emptyCol = newCol;
    }


    // Returns the total number of moves made by the player so far.
    public int getMoveCount() {
        return moveCount;
    }


    // Board Access --------------------------------------------------------

    //Returns a deep copy of the current board state.
    //Used for display purposes — do not modify the returned array directly.
    public int[][] getBoard() {
        int[][] copy = new int[Constants.PUZZLE_ROWS][Constants.PUZZLE_COLS];
        for (int row = 0; row < Constants.PUZZLE_ROWS; row++) {
            copy[row] = board[row].clone();
        }
        return copy;
    }

    //Returns the value of a specific cell on the board.
    public int getCell(int row, int col) {
        return board[row][col];
    }

    //Returns the current row of the empty space.
    public int getEmptyRow() {
        return emptyRow;
    }

    //Returns the current column of the empty space.
    public int getEmptyCol() {
        return emptyCol;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < Constants.PUZZLE_ROWS; row++) {
            for (int col = 0; col < Constants.PUZZLE_COLS; col++) {
                sb.append(String.format("%3d", board[row][col]));
            }
            sb.append("\n");
        }
        sb.append("Moves: ").append(moveCount).append("/").append(Constants.PUZZLE_MAX_MOVES);
        return sb.toString();
    }

    //Para testes ----------------------------------------------------------------------

    public void forceSolved() {
        initSolvedBoard();
    }
}