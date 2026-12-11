package pt.isec.pa.deepsea.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import pt.isec.pa.deepsea.model.DeepSeaManager;
import pt.isec.pa.deepsea.model.state.DeepSeaState;
import pt.isec.pa.deepsea.ui.canvas.*;
import pt.isec.pa.deepsea.ui.canvas.MaintenancePane;
import pt.isec.pa.deepsea.ui.canvas.GameOverPane;
import javafx.scene.control.Button;

/**
 * Main UI container for the Deep Sea Mining application.
 * Uses a StackPane to overlap all phase canvases.
 */
public class RootPane extends BorderPane {

    private final DeepSeaManager manager;
    private final Stage stage;
    private final SaveLoadHandler saveLoadHandler;

    private SurfacePane surfacePane;
    private SeaBedPane seaBedPane;
    private PuzzleCanvas puzzleCanvas;
    private MaintenancePane maintenancePane;
    private GameOverPane gameOverPane;
    private TrenchPane trenchPane;

    private StackPane stackPane;

    /**
     * Constructs the root pane.
     *
     * @param manager the model facade
     * @param stage the primary stage (used by file choosers)
     * @param logStage the log window stage
     */
    public RootPane(DeepSeaManager manager, Stage stage, LogStage logStage) {
        this.manager         = manager;
        this.stage           = stage;
        this.saveLoadHandler = new SaveLoadHandler(manager);
        createViews(logStage);
    }

    private void createViews(LogStage logStage) {
        DeepSeaMenuBar menuBar = new DeepSeaMenuBar(manager, stage, logStage, saveLoadHandler);
        GameInfoPane gameInfoPane = new GameInfoPane(manager);
        //para testes
        HBox stateBar = createStateBar();

        //para testes
        setTop(new VBox(menuBar, stateBar, gameInfoPane));
        //setTop(new VBox(menuBar, gameInfoPane));

        surfacePane = new SurfacePane(manager);
        trenchPane = new TrenchPane(manager);
        seaBedPane = new SeaBedPane(manager);
        maintenancePane = new MaintenancePane(manager);
        gameOverPane = new GameOverPane(manager);
        puzzleCanvas = new PuzzleCanvas(manager);

        stackPane = new StackPane(
                surfacePane,
                trenchPane,
                seaBedPane,
                puzzleCanvas,
                maintenancePane,
                gameOverPane
        );

        BorderPane.setMargin(stackPane, new Insets(10));
        setCenter(stackPane);
    }

    // Para testes ----------------------------------------------------------------------

    private HBox createStateBar() {
        HBox bar = new HBox(5);
        bar.setStyle("-fx-padding: 5;");

        Button surfaceBtn = new Button("Surface Canva");
        Button maintenanceBtn = new Button("Maintenance Canva");
        Button descentBtn = new Button("Descent/Ascent Canva");
        Button seaBedBtn = new Button("Sea Bed Canva");
        Button puzzleBtn = new Button("Puzzle Canva");
        Button gameOverBtn = new Button("Game Over Canva");

        surfaceBtn.setOnAction(e -> manager.forceState(DeepSeaState.NAVIGATING));
        maintenanceBtn.setOnAction(e -> manager.forceState(DeepSeaState.IN_MAINTENANCE));
        descentBtn.setOnAction(e -> manager.forceState(DeepSeaState.DESCENDING));
        seaBedBtn.setOnAction(e-> manager.forceState(DeepSeaState.EXPLORING));
        puzzleBtn.setOnAction(e -> manager.forceState(DeepSeaState.SOLVING_PUZZLE));
        gameOverBtn.setOnAction(e -> manager.forceState(DeepSeaState.GAMEOVER));

        bar.getChildren().addAll(surfaceBtn, maintenanceBtn, descentBtn, seaBedBtn, puzzleBtn, gameOverBtn);
        return bar;
    }

    /*private Canvas createPlaceholder(String text, Color color, DeepSeaState targetState) {
        Canvas canvas = new Canvas(400, 400);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(color);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.setFill(Color.WHITE);
        gc.fillText(text, 150, 200);

        canvas.setVisible(manager.getState() == targetState);
        manager.addPropertyChangeListener(DeepSeaManager.PROP_STATE,
                evt -> canvas.setVisible(manager.getState() == targetState));

        return canvas;
    }*/
}