package pt.isec.pa.deepsea.ui.canvas;

import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import pt.isec.pa.deepsea.model.DeepSeaManager;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

/**
 * Canvas for the 4x4 sliding puzzle minigame.
 * Displayed when the game is in the SOLVING_PUZZLE state.
 * Handles mouse clicks to move puzzle pieces.
 */
public class PuzzleCanvas extends Canvas {

    private static final int BOARD_SIZE = 4;
    private static final int CANVAS_SIZE = 400;
    private static final double CELL_SIZE = CANVAS_SIZE / (double) BOARD_SIZE;

    private final DeepSeaManager manager;

    /**
     * Constructs the PuzzleCanvas.
     *
     * @param manager the facade of the model
     */
    public PuzzleCanvas(DeepSeaManager manager) {
        super(CANVAS_SIZE, CANVAS_SIZE);
        this.manager = manager;
        registerHandlers();
        update();
    }

    /**
     * Registers the property change listener and the mouse click handler.
     */
    private void registerHandlers() {
        manager.addPropertyChangeListener(DeepSeaManager.PROP_STATE, evt -> update());

        setEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            if (manager.getState() != DeepSeaState.SOLVING_PUZZLE) return;

            int col = (int) (event.getX() / CELL_SIZE);
            int row = (int) (event.getY() / CELL_SIZE);

            if (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
                manager.movePuzzlePiece(row, col);
            }
        });
    }

    /**
     * Updates visibility according to the current state.
     */
    private void update() {
        this.setVisible(manager.getState() == DeepSeaState.SOLVING_PUZZLE);

        GraphicsContext gc = getGraphicsContext2D();
        gc.setFill(Color.LIGHTBLUE);
        gc.fillRect(0, 0, getWidth(), getHeight());

        int[][] board = manager.getPuzzleBoard();
        if (board == null) return;

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                drawCell(gc, row, col, board[row][col]);
            }
        }
    }

    /**
     * Draws a single cell of the puzzle.
     *
     * @param gc the graphics context
     * @param row the row of the cell
     * @param col the column of the cell
     * @param value the value of the piece (0 = empty)
     */
    private void drawCell(GraphicsContext gc, int row, int col, int value) {
        double x = col * CELL_SIZE;
        double y = row * CELL_SIZE;

        if (value == 0) {
            gc.setFill(Color.DARKGRAY);
            gc.fillRect(x, y, CELL_SIZE, CELL_SIZE);
        } else {
            gc.setFill(Color.STEELBLUE);
            gc.fillRect(x, y, CELL_SIZE, CELL_SIZE);

            gc.setStroke(Color.WHITE);
            gc.setLineWidth(2);
            gc.strokeRect(x, y, CELL_SIZE, CELL_SIZE);

            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(28));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.setTextBaseline(VPos.CENTER);
            gc.fillText(String.valueOf(value), x + CELL_SIZE / 2, y + CELL_SIZE / 2);
        }
    }
}