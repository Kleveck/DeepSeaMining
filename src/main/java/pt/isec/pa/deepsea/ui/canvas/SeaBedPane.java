package pt.isec.pa.deepsea.ui.canvas;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import pt.isec.pa.deepsea.model.DeepSeaManager;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

public class SeaBedPane extends HBox {

    private final DeepSeaManager manager;
    private final SeaBedCanvas canvas;

    public SeaBedPane(DeepSeaManager manager) {
        this.manager = manager;
        this.canvas = new SeaBedCanvas(manager);

        HBox.setHgrow(canvas, Priority.ALWAYS);

        VBox panel = buildPanel();

        getChildren().addAll(canvas, panel);
        setAlignment(Pos.CENTER);

        updateVisibility();

        manager.addPropertyChangeListener(evt -> updateVisibility());
    }

    private VBox buildPanel() {
        String arrowStyle =
                "-fx-font-size:14; " +
                        "-fx-min-width:44; " +
                        "-fx-min-height:44; " +
                        "-fx-max-width:44; " +
                        "-fx-max-height:44;";

        Button btnUp = new Button("↑");
        Button btnDown = new Button("↓");
        Button btnLeft = new Button("←");
        Button btnRight = new Button("→");

        Button btnCollectArtifact = new Button("Collect Artifact");
        Button btnAscend = new Button("Start Ascend");

        btnUp.setStyle(arrowStyle);
        btnDown.setStyle(arrowStyle);
        btnLeft.setStyle(arrowStyle);
        btnRight.setStyle(arrowStyle);

        btnCollectArtifact.setStyle("-fx-font-size:12; -fx-min-width:130;");
        btnAscend.setStyle("-fx-font-size:12; -fx-min-width:130;");

        btnUp.setOnAction(e -> {
            manager.move(
                    manager.getCurrentDroneRow() - 1,
                    manager.getCurrentDroneCol()
            );
            canvas.requestFocus();
        });

        btnDown.setOnAction(e -> {
            manager.move(
                    manager.getCurrentDroneRow() + 1,
                    manager.getCurrentDroneCol()
            );
            canvas.requestFocus();
        });

        btnLeft.setOnAction(e -> {
            manager.move(
                    manager.getCurrentDroneRow(),
                    manager.getCurrentDroneCol() - 1
            );
            canvas.requestFocus();
        });

        btnRight.setOnAction(e -> {
            manager.move(
                    manager.getCurrentDroneRow(),
                    manager.getCurrentDroneCol() + 1
            );
            canvas.requestFocus();
        });

        btnCollectArtifact.setOnAction(e -> {
            manager.collect();
            canvas.requestFocus();
        });

        btnAscend.setOnAction(e -> {
            manager.ascend();
            canvas.requestFocus();
        });

        GridPane dpad = new GridPane();
        dpad.setHgap(4);
        dpad.setVgap(4);
        dpad.setAlignment(Pos.CENTER);

        dpad.add(btnUp, 1, 0);
        dpad.add(btnLeft, 0, 1);
        dpad.add(btnDown, 1, 1);
        dpad.add(btnRight, 2, 1);

        VBox panel = new VBox(
                20,
                dpad,
                btnCollectArtifact,
                btnAscend
        );

        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(12));
        panel.setMinWidth(170);

        return panel;
    }

    private void updateVisibility() {
        boolean visible = manager.getState() == DeepSeaState.EXPLORING;

        setVisible(visible);
        setManaged(visible);

        if (visible) {
            canvas.requestFocus();
        }
    }
}