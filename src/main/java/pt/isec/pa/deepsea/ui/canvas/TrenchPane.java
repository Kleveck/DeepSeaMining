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

public class TrenchPane extends HBox {

    private final DeepSeaManager manager;
    private final TrenchCanvas canvas;

    public TrenchPane(DeepSeaManager manager) {
        this.manager = manager;
        this.canvas = new TrenchCanvas(manager);

        HBox.setHgrow(canvas, Priority.ALWAYS);

        VBox buttonPanel = buildButtonPanel();

        getChildren().addAll(canvas, buttonPanel);
        setAlignment(Pos.CENTER);

        updateVisibility();

        manager.addPropertyChangeListener(evt -> updateVisibility());
    }

    private void updateVisibility() {
        boolean visible = manager.getState() == DeepSeaState.DESCENDING
                || manager.getState() == DeepSeaState.ASCENDING;

        setVisible(visible);
        setManaged(visible);

        if (visible) {
            canvas.requestFocus();
        }
    }

    private VBox buildButtonPanel() {
        String arrowStyle = "-fx-font-size:14; -fx-min-width:44; -fx-min-height:44; -fx-max-width:44; -fx-max-height:44;";

        Button btnUp = new Button("↑");
        Button btnDown = new Button("↓");
        Button btnLeft = new Button("←");
        Button btnRight = new Button("→");

        btnUp.setStyle(arrowStyle);
        btnDown.setStyle(arrowStyle);
        btnLeft.setStyle(arrowStyle);
        btnRight.setStyle(arrowStyle);

        btnUp.setOnAction(e -> {
            manager.move(-1, 0);
            canvas.requestFocus();
        });

        btnDown.setOnAction(e -> {
            manager.move(1, 0);
            canvas.requestFocus();
        });

        btnLeft.setOnAction(e -> {
            manager.move(0, -1);
            canvas.requestFocus();
        });

        btnRight.setOnAction(e -> {
            manager.move(0, 1);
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

        VBox panel = new VBox(20, dpad);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(12));
        panel.setMinWidth(170);

        return panel;
    }
}