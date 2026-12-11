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

/**
 * Surface phase panel.
 * <p>
 * Groups the {@link SurfaceCanvas} and a lateral button panel
 * (directional navigation, launch drone, enter maintenance).
 * Shown/hidden as a unit so buttons never bleed into other phases.
 * </p>
 */
public class SurfacePane extends HBox {

    private final DeepSeaManager manager;

    public SurfacePane(DeepSeaManager manager) {
        this.manager = manager;

        SurfaceCanvas canvas = new SurfaceCanvas(manager);
        HBox.setHgrow(canvas, Priority.ALWAYS);

        VBox buttonPanel = buildButtonPanel();

        getChildren().addAll(canvas, buttonPanel);
        setAlignment(Pos.CENTER);

        updateVisibility();
        manager.addPropertyChangeListener(DeepSeaManager.PROP_STATE,
                evt -> updateVisibility());
    }

    private void updateVisibility() {
        setVisible(manager.getState() == DeepSeaState.NAVIGATING);
    }

    // ── Button panel ─────────────────────────────────────────────────────────

    private VBox buildButtonPanel() {
        String arrowStyle = "-fx-font-size:14; -fx-min-width:44; -fx-min-height:44; -fx-max-width:44; -fx-max-height:44;";
        String actionStyle = "-fx-font-size:12; -fx-min-width:130;";

        Button btnUp    = new Button("↑");
        Button btnDown  = new Button("↓");
        Button btnLeft  = new Button("←");
        Button btnRight = new Button("→");

        btnUp.setStyle(arrowStyle);
        btnDown.setStyle(arrowStyle);
        btnLeft.setStyle(arrowStyle);
        btnRight.setStyle(arrowStyle);

        btnUp.setOnAction(e    -> manager.move(manager.getShipRow() - 1, manager.getShipCol()));
        btnDown.setOnAction(e  -> manager.move(manager.getShipRow() + 1, manager.getShipCol()));
        btnLeft.setOnAction(e  -> manager.move(manager.getShipRow(), manager.getShipCol() - 1));
        btnRight.setOnAction(e -> manager.move(manager.getShipRow(), manager.getShipCol() + 1));

        // D-pad using GridPane for perfect alignment
        GridPane dpad = new GridPane();
        dpad.setHgap(4);
        dpad.setVgap(4);
        dpad.setAlignment(Pos.CENTER);
        dpad.add(btnUp,    1, 0);
        dpad.add(btnLeft,  0, 1);
        dpad.add(btnDown,  1, 1);
        dpad.add(btnRight, 2, 1);

        Button btnLaunch      = new Button("🚀 Launch Drone");
        Button btnMaintenance = new Button("🔧 Maintenance");
        btnLaunch.setStyle(actionStyle);
        btnMaintenance.setStyle(actionStyle);

        btnLaunch.setOnAction(e -> {
            int id = manager.getFirstDroneId();
            if (id != -1) manager.launch(id);
        });
        btnMaintenance.setOnAction(e -> manager.enter());

        VBox panel = new VBox(20, dpad, btnLaunch, btnMaintenance);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(12));
        panel.setMinWidth(150);

        return panel;
    }
}