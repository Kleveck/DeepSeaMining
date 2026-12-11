package pt.isec.pa.deepsea.ui.canvas;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import pt.isec.pa.deepsea.model.DeepSeaManager;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

/**
 * Game over phase panel.
 * Displayed when the game is in the GAMEOVER state.
 * Shows when the player won or lost, and provides a button to start a new game.
 */
public class GameOverPane extends VBox {

    private final DeepSeaManager manager;

    private final Label lblTitle = new Label();
    private final Label lblDetails = new Label();

    public GameOverPane(DeepSeaManager manager) {
        this.manager = manager;

        setPadding(new Insets(40));
        setSpacing(20);
        setAlignment(Pos.CENTER);

        lblTitle.setStyle("-fx-font-size: 32; -fx-font-weight: bold;");
        lblDetails.setStyle("-fx-font-size: 14;");

        Button btnNewGame = new Button("New Game");
        btnNewGame.setStyle("-fx-font-size: 14; -fx-min-width: 150;");
        btnNewGame.setOnAction(e -> manager.newGame());

        getChildren().addAll(lblTitle, lblDetails, btnNewGame);

        manager.addPropertyChangeListener(DeepSeaManager.PROP_STATE, evt -> update());

        update();
    }

    private void update() {
        setVisible(manager.getState() == DeepSeaState.GAMEOVER);

        if (manager.getRemainingArtifacts() == 0) {
            lblTitle.setText("You Won!");
            lblTitle.setStyle("-fx-font-size: 32; -fx-font-weight: bold; -fx-text-fill: gold;");
            lblDetails.setText("All artifacts collected!");
        } else {
            lblTitle.setText("Game Over");
            lblTitle.setStyle("-fx-font-size: 32; -fx-font-weight: bold; -fx-text-fill: darkred;");
            lblDetails.setText("Artifacts collected: " + manager.getArtifactsCollected()
                    + " / " + manager.getTotalArtifacts());
        }
    }
}