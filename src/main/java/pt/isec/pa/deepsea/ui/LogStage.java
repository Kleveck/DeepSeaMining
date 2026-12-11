package pt.isec.pa.deepsea.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import pt.isec.pa.deepsea.model.DeepSeaManager;

import java.io.File;
import java.util.List;

/**
 * Separate window (Stage) that displays the game's log messages.
 * <p>
 * This window is non-modal and can be shown/hidden independently.
 * It listens for PROP_LOG property changes from the manager to
 * refresh its content automatically.
 * </p>
 */
public class LogStage extends Stage {

    private final DeepSeaManager manager;
    private final ListView<String> logListView;

    /**
     * Creates a new LogStage bound to the given manager.
     *
     * @param manager the game facade
     */
    public LogStage(DeepSeaManager manager) {
        this.manager = manager;
        this.logListView = new ListView<>();

        setTitle("Deep Sea Mining — Logs");
        setWidth(620);
        setHeight(450);
        setResizable(true);

        // ── Layout ──────────────────────────────────────────────────────────
        VBox.setVgrow(logListView, Priority.ALWAYS);
        logListView.setStyle("-fx-font-family: monospace; -fx-font-size: 12;");

        Button btnSave  = new Button("💾 Save Logs");
        Button btnClear = new Button("🗑 Clear Logs");

        btnSave.setOnAction(e -> handleSaveLogs());
        btnClear.setOnAction(e -> handleClearLogs());

        HBox buttonBar = new HBox(8, btnSave, btnClear);
        buttonBar.setAlignment(Pos.CENTER_RIGHT);
        buttonBar.setPadding(new Insets(6, 0, 0, 0));

        VBox root = new VBox(8, logListView, buttonBar);
        root.setPadding(new Insets(10));

        setScene(new Scene(root));

        // ── Listen for log changes ───────────────────────────────────────────
        manager.addPropertyChangeListener(DeepSeaManager.PROP_LOG,
                evt -> refreshLogs());

        // Also refresh on state changes so live actions appear
        manager.addPropertyChangeListener(DeepSeaManager.PROP_STATE,
                evt -> refreshLogs());

        // Initial load
        refreshLogs();
    }

    // ── Private helpers ──────────────────────────────────────────────────────

    /**
     * Reloads the log list from the manager.
     */
    private void refreshLogs() {
        List<String> logs = manager.getLog();
        logListView.getItems().setAll(logs);
        if (!logs.isEmpty()) {
            logListView.scrollTo(logs.size() - 1);
        }
    }

    private void handleSaveLogs() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Save Logs");
        fc.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text files (*.txt)", "*.txt"));
        fc.setInitialFileName("deepsea_log.txt");

        File file = fc.showSaveDialog(this);
        if (file != null) {
            boolean ok = manager.saveLog(file.getAbsolutePath());
            if (!ok) {
                showAlert("Error saving log file.");
            }
        }
    }

    private void handleClearLogs() {
        manager.clearLog();
        // PROP_LOG fires → refreshLogs() is called automatically
    }

    private void showAlert(String message) {
        javafx.scene.control.Alert alert =
                new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR, message);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}