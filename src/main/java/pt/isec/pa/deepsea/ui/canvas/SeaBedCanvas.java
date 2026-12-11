package pt.isec.pa.deepsea.ui.canvas;

import javafx.scene.paint.Color;
import pt.isec.pa.deepsea.model.DeepSeaManager;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import pt.isec.pa.deepsea.model.state.DeepSeaState;


public class SeaBedCanvas extends Canvas {
    private final DeepSeaManager manager;
    private Image droneImg;
    private Image monsterImg;
    private Image artifactImg;
    private Image oreImg;

    public SeaBedCanvas(DeepSeaManager manager) {
        super(600, 600);

        this.manager = manager;

        loadImages();
        registerHandlers();
        update();
    }

    private void registerHandlers() {

        manager.addPropertyChangeListener(DeepSeaManager.PROP_STATE, evt -> update());
        manager.addPropertyChangeListener(DeepSeaManager.PROP_DATA, evt -> update());

        widthProperty().addListener(evt -> update());
        heightProperty().addListener(evt -> update());

        setFocusTraversable(true);
        setOnMouseClicked(e -> requestFocus());

        setOnKeyPressed(e -> {

            System.out.println("Tecla: " + e.getCode());

            if (manager.getState() != DeepSeaState.EXPLORING)
                return;

            int row = manager.getCurrentDroneRow();
            int col = manager.getCurrentDroneCol();


            switch (e.getCode()) {
                case UP, W ->   manager.move(row - 1, col); // cima
                case DOWN, S -> manager.move(row + 1, col); // baixo
                case LEFT, A -> manager.move(row, col - 1); // esquerda
                case RIGHT, D -> manager.move(row, col + 1); // direita
                default -> {}
            }

        });
    }

    private void update() {

        boolean visible = manager.getState() == DeepSeaState.EXPLORING;
        this.setVisible(visible);

        if(!visible)
            return;


        int rows = getRows();
        int cols = getCols();

        if (rows <= 0 || cols <= 0)
            return;

        GraphicsContext gc = getGraphicsContext2D();

        gc.setFill(Color.rgb(5,25,50));
        gc.fillRect(0,0,getWidth(),getHeight());

        drawDarkCells(gc);
        drawElements(gc);
        drawDrone(gc);
        drawGrid(gc);

    }

    private void loadImages() {
        droneImg = new Image(getClass().getResourceAsStream("/images/drone.png"));
        monsterImg = new Image(getClass().getResourceAsStream("/images/monster.png"));
        artifactImg = new Image(getClass().getResourceAsStream("/images/artifact.png"));
        oreImg = new Image(getClass().getResourceAsStream("/images/ore.png"));
    }

    private void drawElements(GraphicsContext gc) {
        int rows = getRows();
        int cols = getCols();

        double cellWidth = getWidth() / cols;
        double cellHeight = getHeight() / rows;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                if (!manager.isSeaBedCellRevealed(row, col))
                    continue;

                if (manager.isSeaBedCellMonster(row, col)) {
                    drawMonster(gc, row, col, cellWidth, cellHeight);
                } else if (manager.isSeaBedCellArtifact(row, col)) {
                    drawArtifact(gc, row, col, cellWidth, cellHeight);
                } else if (manager.isSeaBedCellOre(row, col)) {
                    drawOre(gc, row, col, cellWidth, cellHeight);
                }
            }
        }
    }

    private void drawDarkCells(GraphicsContext gc) {

        int rows = getRows();
        int cols = getCols();

        double cellWidth = getWidth() / cols;
        double cellHeight = getHeight() / rows;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                boolean visible = manager.isSeaBedCellRevealed(row, col);

                if (!visible) {
                    gc.setFill(Color.rgb(0, 5, 15));
                    gc.fillRect(
                            col * cellWidth,
                            row * cellHeight,
                            cellWidth,
                            cellHeight
                    );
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

    private void drawGrid(GraphicsContext gc) {

        int rows = getRows();
        int cols = getCols();

        double cellWidth = getWidth() / cols;
        double cellHeight = getHeight() / rows;

        gc.setStroke(Color.LIGHTBLUE);
        gc.setLineWidth(1);

        for (int row = 0; row <= rows; row++) {
            gc.strokeLine(
                    0,
                    row * cellHeight,
                    getWidth(),
                    row * cellHeight
            );
        }

        for (int col = 0; col <= cols; col++) {
            gc.strokeLine(
                    col * cellWidth,
                    0,
                    col * cellWidth,
                    getHeight()
            );
        }
    }

    private void drawMonster(GraphicsContext gc, int row, int col,
                             double cellWidth, double cellHeight) {

        gc.drawImage(
                monsterImg,
                col * cellWidth + cellWidth * 0.15,
                row * cellHeight + cellHeight * 0.15,
                cellWidth * 0.7,
                cellHeight * 0.7
        );
    }

    private void drawArtifact(GraphicsContext gc, int row, int col,
                              double cellWidth, double cellHeight) {

            gc.drawImage(
                    artifactImg,
                    col * cellWidth + cellWidth * 0.15,
                    row * cellHeight + cellHeight * 0.15,
                    cellWidth * 0.7,
                    cellHeight * 0.7
            );
    }

    private void drawOre(GraphicsContext gc, int row, int col,
                             double cellWidth, double cellHeight) {

        gc.drawImage(
                oreImg,
                col * cellWidth + cellWidth * 0.2,
                row * cellHeight + cellHeight * 0.2,
                cellWidth * 0.6,
                cellHeight * 0.6
        );
    }

    private int getRows() {
        return manager.getCurrentSeaBedRows();
    }

    private int getCols() {
        return manager.getCurrentSeaBedColumns();
    }
}
