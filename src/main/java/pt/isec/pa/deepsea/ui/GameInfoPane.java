package pt.isec.pa.deepsea.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import pt.isec.pa.deepsea.model.DeepSeaManager;

public class GameInfoPane extends HBox {

    private final DeepSeaManager manager;

    private final Label stateLabel = new Label();
    private final Label shipFuelLabel = new Label();
    private final Label droneFuelLabel = new Label();
    private final Label droneHullLabel = new Label();
    private final Label dronePositionLabel = new Label();
    private final Label mineralsLabel = new Label();
    private final Label artifactsLabel = new Label();

    public GameInfoPane(DeepSeaManager manager) {
        this.manager = manager;

        createViews();
        registerHandlers();
        updateInfo();
    }

    private void createViews() {
        setPadding(new Insets(6, 10, 6, 10));
        setSpacing(18);
        setAlignment(Pos.CENTER_LEFT);

        String labelStyle = "-fx-font-size: 12;";

        stateLabel.setStyle(labelStyle);
        shipFuelLabel.setStyle(labelStyle);
        droneFuelLabel.setStyle(labelStyle);
        droneHullLabel.setStyle(labelStyle);
        dronePositionLabel.setStyle(labelStyle);
        mineralsLabel.setStyle(labelStyle);
        artifactsLabel.setStyle(labelStyle);

        getChildren().addAll(
                stateLabel,
                shipFuelLabel,
                droneFuelLabel,
                droneHullLabel,
                dronePositionLabel,
                mineralsLabel,
                artifactsLabel
        );
    }

    private void registerHandlers() {
        manager.addPropertyChangeListener(evt -> updateInfo());
    }

    private void updateInfo() {
        stateLabel.setText("State: " + manager.getState());
        shipFuelLabel.setText("Ship fuel: " + manager.getShipFuel());

        if (manager.hasCurrentDrone()) {
            droneFuelLabel.setText("Drone fuel: " + manager.getCurrentDroneFuel());
            droneHullLabel.setText("Hull: " + manager.getCurrentDroneHullIntegrity());
            dronePositionLabel.setText("Pos: (" +
                    manager.getCurrentDroneRow() + ", " +
                    manager.getCurrentDroneCol() + ")");
        } else {
            droneFuelLabel.setText("Drone fuel: -");
            droneHullLabel.setText("Hull: -");
            dronePositionLabel.setText("Pos: -");
        }

        mineralsLabel.setText("Minerals: " + manager.getShipMinerals());
        artifactsLabel.setText("Artifacts: " + manager.getArtifactsCollected());
    }
}