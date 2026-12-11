package pt.isec.pa.deepsea.ui.canvas;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import pt.isec.pa.deepsea.model.DeepSeaManager;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

/**
 * Canvas for the surface grid phase of the game.
 * Draws the ocean surface grid and the ship position.
 */
public class SurfaceCanvas extends Canvas {

    private final DeepSeaManager manager;
    private Image shipImg;

    public SurfaceCanvas(DeepSeaManager manager) {
        super(600, 600);
        this.manager = manager;

        loadImages();
        registerHandlers();
        update();
    }

    private void loadImages() {
        try {
            shipImg = new Image(getClass().getResourceAsStream("/images/ship.png"));
        } catch (Exception e) {
            shipImg = null;
        }
    }

    private void registerHandlers() {
        manager.addPropertyChangeListener(DeepSeaManager.PROP_STATE, evt -> update());
        manager.addPropertyChangeListener(DeepSeaManager.PROP_DATA,  evt -> update());

        widthProperty().addListener(evt -> update());
        heightProperty().addListener(evt -> update());

        setFocusTraversable(true);
        setOnMouseClicked(e -> requestFocus());

        setOnKeyPressed(e -> {
            if (manager.getState() != DeepSeaState.NAVIGATING) return;

            int row = manager.getShipRow();
            int col = manager.getShipCol();

            switch (e.getCode()) {
                case UP,    W -> manager.move(row - 1, col);
                case DOWN,  S -> manager.move(row + 1, col);
                case LEFT,  A -> manager.move(row, col - 1);
                case RIGHT, D -> manager.move(row, col + 1);
                case E        -> manager.enter();
                case L        -> {
                    int id = manager.getFirstDroneId();
                    if (id != -1) manager.launch(id);
                }
                default -> {}
            }
        });
    }

    private void update() {
        setVisible(manager.getState() == DeepSeaState.NAVIGATING);

        int rows = manager.getSurfaceGridRows();
        int cols = manager.getSurfaceGridCols();
        if (rows <= 0 || cols <= 0) return;

        GraphicsContext gc = getGraphicsContext2D();

        drawOcean(gc);
        drawGrid(gc);
        drawShip(gc);
    }

    // ── Ocean background ──────────────────────────────────────────────────────

    /**
     * Vertical gradient simulating ocean depth:
     * brighter blue at the surface, deep dark blue towards the bottom.
     */
    private void drawOcean(GraphicsContext gc) {
        LinearGradient gradient = new LinearGradient(
                0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.rgb(50,  150, 220)),  // surface — bright
                new Stop(0.4, Color.rgb(15,  80,  150)),  // mid
                new Stop(1.0, Color.rgb(5,   25,  60))    // deep — dark
        );
        gc.setFill(gradient);
        gc.fillRect(0, 0, getWidth(), getHeight());
    }



    // ── Grid ─────────────────────────────────────────────────────────────────

    private void drawGrid(GraphicsContext gc) {
        int rows = manager.getSurfaceGridRows();
        int cols = manager.getSurfaceGridCols();

        double cellW = getWidth()  / cols;
        double cellH = getHeight() / rows;

        gc.setStroke(Color.rgb(255, 255, 255, 0.15));
        gc.setLineWidth(0.5);

        for (int row = 0; row <= rows; row++)
            gc.strokeLine(0, row * cellH, getWidth(), row * cellH);
        for (int col = 0; col <= cols; col++)
            gc.strokeLine(col * cellW, 0, col * cellW, getHeight());
    }

    // ── Ship ─────────────────────────────────────────────────────────────────

    private void drawShip(GraphicsContext gc) {
        int rows = manager.getSurfaceGridRows();
        int cols = manager.getSurfaceGridCols();

        int shipRow = manager.getShipRow();
        int shipCol = manager.getShipCol();

        if (shipRow < 0 || shipCol < 0 || shipRow >= rows || shipCol >= cols) return;

        double cellW = getWidth()  / cols;
        double cellH = getHeight() / rows;

        if (shipImg != null && !shipImg.isError()) {
            gc.drawImage(shipImg,
                    shipCol * cellW + cellW * 0.1,
                    shipRow * cellH + cellH * 0.1,
                    cellW * 0.8,
                    cellH * 0.8);
        } else {
            // Fallback — quadrado ciano com letra S
            gc.setFill(Color.CYAN);
            gc.fillRoundRect(
                    shipCol * cellW + cellW * 0.15,
                    shipRow * cellH + cellH * 0.15,
                    cellW * 0.7,
                    cellH * 0.7,
                    6, 6
            );
            gc.setFill(Color.DARKBLUE);
            gc.fillText("S",
                    shipCol * cellW + cellW * 0.4,
                    shipRow * cellH + cellH * 0.6
            );
        }
    }
}