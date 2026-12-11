package pt.isec.pa.deepsea.ui.canvas;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import pt.isec.pa.deepsea.model.DeepSeaManager;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

public class TrenchCanvas extends Canvas {

    private final DeepSeaManager manager;

    private Image droneImg;
    private Image rockImg;
    private Image animalImg;
    private Image currentImg;

    public TrenchCanvas(DeepSeaManager manager) {
        super(600, 600);

        this.manager = manager;

        loadImages();
        registerHandlers();
        update();
    }

    private void loadImages() {
        droneImg = new Image(getClass().getResourceAsStream("/images/drone.png"));
        rockImg = new Image(getClass().getResourceAsStream("/images/rock.png"));
        animalImg = new Image(getClass().getResourceAsStream("/images/animal.png"));
        currentImg = new Image(getClass().getResourceAsStream("/images/current.png"));
    }

    private void registerHandlers() {
        manager.addPropertyChangeListener(DeepSeaManager.PROP_STATE, evt -> update());
        manager.addPropertyChangeListener(DeepSeaManager.PROP_DATA, evt -> update());

        widthProperty().addListener(evt -> update());
        heightProperty().addListener(evt -> update());

        setFocusTraversable(true);
        setOnMouseClicked(e -> requestFocus());

        setOnKeyPressed(e -> {
            if (manager.getState() != DeepSeaState.DESCENDING &&
                    manager.getState() != DeepSeaState.ASCENDING) {
                return;
            }

            switch (e.getCode()) {
                case UP, W -> manager.move(-1, 0);
                case DOWN, S -> manager.move(1, 0);
                case LEFT, A -> manager.move(0, -1);
                case RIGHT, D -> manager.move(0, 1);
                default -> {}
            }
        });
    }

    private void update() {
        boolean visible =
                manager.getState() == DeepSeaState.DESCENDING ||
                        manager.getState() == DeepSeaState.ASCENDING;

        setVisible(visible);

        if (!visible)
            return;

        int rows = getRows();
        int cols = getCols();

        if (rows <= 0 || cols <= 0)
            return;

        GraphicsContext gc = getGraphicsContext2D();

        drawBackground(gc);
        drawElements(gc);
        drawDrone(gc);
        drawGrid(gc);
    }

    private void drawBackground(GraphicsContext gc) {



            LinearGradient gradient = new LinearGradient(
                    0, 0, 0, 1,
                    true,
                    CycleMethod.NO_CYCLE,

                    new Stop(0.0, Color.rgb(40, 120, 190)),
                    new Stop(0.5, Color.rgb(15, 70, 140)),
                    new Stop(1.0, Color.rgb(5, 25, 60))
            );

            gc.setFill(gradient);
            gc.fillRect(0, 0, getWidth(), getHeight());

    }

    private void drawElements(GraphicsContext gc) {
        int rows = getRows();
        int cols = getCols();

        double cellWidth = getWidth() / cols;
        double cellHeight = getHeight() / rows;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                if (manager.isTrenchCellRock(row, col)) {
                    drawImage(gc, rockImg, row, col, cellWidth, cellHeight);
                } else if (manager.isTrenchCellAnimal(row, col)) {
                    drawImage(gc, animalImg, row, col, cellWidth, cellHeight);
                } else if (manager.isTrenchCellCurrent(row, col)) {
                    drawImage(gc, currentImg, row, col, cellWidth, cellHeight);
                }
            }
        }
    }

    private void drawDrone(GraphicsContext gc) {
        int rows = getRows();
        int cols = getCols();

        int droneRow = manager.getCurrentDroneRow();
        int droneCol = manager.getCurrentDroneCol();

        if (droneRow < 0 || droneCol < 0 || droneRow >= rows || droneCol >= cols)
            return;

        double cellWidth = getWidth() / cols;
        double cellHeight = getHeight() / rows;

        gc.drawImage(
                droneImg,
                droneCol * cellWidth + cellWidth * 0.1,
                droneRow * cellHeight + cellHeight * 0.1,
                cellWidth * 0.8,
                cellHeight * 0.8
        );
    }

    private void drawImage(GraphicsContext gc, Image image, int row, int col,
                           double cellWidth, double cellHeight) {

        gc.drawImage(
                image,
                col * cellWidth + cellWidth * 0.1,
                row * cellHeight + cellHeight * 0.1,
                cellWidth * 0.8,
                cellHeight * 0.8
        );
    }

    private void drawGrid(GraphicsContext gc) {
        int rows = getRows();
        int cols = getCols();

        double cellWidth = getWidth() / cols;
        double cellHeight = getHeight() / rows;

        gc.setStroke(Color.rgb(255, 255, 255, 0.15));
        gc.setLineWidth(0.5);

        for (int row = 0; row <= rows; row++) {
            gc.strokeLine(0, row * cellHeight, getWidth(), row * cellHeight);
        }

        for (int col = 0; col <= cols; col++) {
            gc.strokeLine(col * cellWidth, 0, col *cellWidth, getHeight());
        }
    }

    private int getRows() {
        return manager.getCurrentTrenchRows();
    }

    private int getCols() {
        return manager.getCurrentTrenchColumns();
    }
}