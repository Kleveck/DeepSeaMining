package pt.isec.pa.deepsea.ui.canvas;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import pt.isec.pa.deepsea.model.DeepSeaManager;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

/**
 * Maintenance phase panel.
 * Displayed when the game is in the IN_MAINTENANCE} state.
 * Allows the player to select a drone, refuel, repair, upgrade, and exit
 * back to the surface.
 */
public class MaintenancePane extends VBox {

    private final DeepSeaManager manager;

    private final Label lblShipFuel = new Label();
    private final Label lblShipMinerals = new Label();
    private final Label lblDroneInfo = new Label();

    public MaintenancePane(DeepSeaManager manager) {
        this.manager = manager;

        setPadding(new Insets(20));
        setSpacing(15);
        setAlignment(Pos.TOP_CENTER);

        getChildren().addAll(
                new Label("Maintenance Workshop"),
                lblShipFuel,
                lblShipMinerals,
                new Label("─────────────────────"),
                lblDroneInfo,
                buildSelectDroneRow(),
                buildRefuelRow(),
                buildActionButtons(),
                buildExitButton()
        );

        manager.addPropertyChangeListener(DeepSeaManager.PROP_STATE, evt -> update());
        manager.addPropertyChangeListener(DeepSeaManager.PROP_DATA,  evt -> update());

        update();
    }

    private HBox buildSelectDroneRow() {
        TextField tfDroneId = new TextField();
        tfDroneId.setPromptText("Drone ID");
        tfDroneId.setMaxWidth(120);

        Button btnSelect = new Button("Select Drone");
        btnSelect.setOnAction(e -> {
            try {
                int id = Integer.parseInt(tfDroneId.getText().trim());
                manager.selectDrone(id);
            }
            // ignora input invalido
            catch (NumberFormatException ex) {

            }
        });

        HBox row = new HBox(8, tfDroneId, btnSelect);
        row.setAlignment(Pos.CENTER);
        return row;
    }

    private HBox buildRefuelRow() {
        TextField tfAmount = new TextField();
        tfAmount.setPromptText("Amount");
        tfAmount.setMaxWidth(120);

        Button btnRefuel = new Button("Refuel");
        btnRefuel.setOnAction(e -> {
            try {
                int amount = Integer.parseInt(tfAmount.getText().trim());
                manager.refuel(amount);
            }
            // ignora input invalido
            catch (NumberFormatException ex) {

            }
        });

        HBox row = new HBox(8, tfAmount, btnRefuel);
        row.setAlignment(Pos.CENTER);
        return row;
    }

    private HBox buildActionButtons() {
        Button btnRepair  = new Button("Repair Drone");
        Button btnUpgrade = new Button("Upgrade Drone");

        btnRepair.setOnAction(e -> manager.repair());
        btnUpgrade.setOnAction(e -> manager.upgrade());

        HBox row = new HBox(10, btnRepair, btnUpgrade);
        row.setAlignment(Pos.CENTER);
        return row;
    }

    private HBox buildExitButton() {
        Button btnExit = new Button("Exit to Surface");
        btnExit.setOnAction(e -> manager.exit());

        HBox row = new HBox(btnExit);
        row.setAlignment(Pos.CENTER);
        row.setPadding(new Insets(20, 0, 0, 0));
        return row;
    }

    private void update() {
        setVisible(manager.getState() == DeepSeaState.IN_MAINTENANCE);

        lblShipFuel.setText("Ship Fuel: " + manager.getShipFuel());
        lblShipMinerals.setText("Ship Minerals: " + manager.getShipMinerals());

        if (manager.hasCurrentDrone()) {
            lblDroneInfo.setText(
                    "Selected Drone - Fuel: " + manager.getCurrentDroneFuel() +
                            " | Hull: " + manager.getCurrentDroneHullIntegrity()
            );
        } else {
            lblDroneInfo.setText("No drone selected");
        }
    }
}