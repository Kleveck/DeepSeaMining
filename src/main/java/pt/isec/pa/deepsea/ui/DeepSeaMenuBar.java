package pt.isec.pa.deepsea.ui;

import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import pt.isec.pa.deepsea.model.DeepSeaManager;
import pt.isec.pa.deepsea.model.state.DeepSeaState;

import java.io.File;

/**
 * Application menu bar for Deep Sea Mining.
 * <p>
 * Provides two top-level menus:
 * <ul>
 *   <li><b>Game</b> – New, Open, Open Recent (last 5), Save As, Exit</li>
 *   <li><b>Log</b>  – Show/Hide log window, Save logs, Clear logs</li>
 * </ul>
 * Save/Load logic is delegated to {@link SaveLoadHandler}.
 * </p>
 */
public class DeepSeaMenuBar extends MenuBar {

    private final DeepSeaManager manager;
    private final Stage primaryStage;
    private final LogStage logStage;
    private final SaveLoadHandler saveLoadHandler;

    /** Submenu rebuilt from SaveLoadHandler each time it is shown. */
    private final Menu menuOpenRecent = new Menu("Open recent");

    /** Label toggles between "Show Logs" / "Hide Logs". */
    private final MenuItem menuItemToggleLogs = new MenuItem("Show Logs");

    // ── Constructor ────────────────────────────────────────────────────────────

    public DeepSeaMenuBar(DeepSeaManager manager, Stage primaryStage,
                          LogStage logStage, SaveLoadHandler saveLoadHandler) {
        this.manager         = manager;
        this.primaryStage    = primaryStage;
        this.logStage        = logStage;
        this.saveLoadHandler = saveLoadHandler;

        getMenus().addAll(buildGameMenu(), buildLogMenu());

        // Rebuild "Open recent" lazily whenever the submenu is about to show
        menuOpenRecent.setOnShowing(e -> refreshOpenRecent());
    }

    // ── Game menu ─────────────────────────────────────────────────────────────

    private Menu buildGameMenu() {
        Menu menu = new Menu("Game");

        MenuItem itemNew  = new MenuItem("New");
        MenuItem itemOpen = new MenuItem("Open...");
        MenuItem itemSave = new MenuItem("Save as...");
        MenuItem itemExit = new MenuItem("Exit");

        itemNew.setOnAction(e  -> handleNew());
        itemOpen.setOnAction(e -> saveLoadHandler.open(primaryStage));
        itemSave.setOnAction(e -> saveLoadHandler.saveAs(primaryStage));
        itemExit.setOnAction(e -> primaryStage.close());

        menu.getItems().addAll(
                itemNew,
                new SeparatorMenuItem(),
                itemOpen,
                menuOpenRecent,
                new SeparatorMenuItem(),
                itemSave,
                new SeparatorMenuItem(),
                itemExit
        );

        return menu;
    }

    // ── Log menu ──────────────────────────────────────────────────────────────

    private Menu buildLogMenu() {
        Menu menu = new Menu("Log");

        MenuItem itemSaveLogs  = new MenuItem("Save logs");
        MenuItem itemClearLogs = new MenuItem("Clear logs");

        menuItemToggleLogs.setAccelerator(
                javafx.scene.input.KeyCombination.keyCombination("Ctrl+L"));

        menuItemToggleLogs.setOnAction(e -> handleToggleLogs());
        itemSaveLogs.setOnAction(e       -> handleSaveLogs());
        itemClearLogs.setOnAction(e      -> handleClearLogs());

        // Keep label in sync when the log window is closed via the X button
        logStage.setOnHiding(e  -> menuItemToggleLogs.setText("Show Logs"));
        logStage.setOnShowing(e -> menuItemToggleLogs.setText("Hide Logs"));

        menu.getItems().addAll(
                menuItemToggleLogs,
                new SeparatorMenuItem(),
                itemSaveLogs,
                itemClearLogs
        );

        return menu;
    }

    // ── Handlers ──────────────────────────────────────────────────────────────

    private void handleNew() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Start a new game? Any unsaved progress will be lost.",
                ButtonType.YES, ButtonType.NO);
        confirm.setTitle("New Game");
        confirm.setHeaderText(null);
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.YES)
                manager.newGame();
        });
    }

    private void handleToggleLogs() {
        if (logStage.isShowing()) {
            logStage.hide();
        } else {
            logStage.show();
        }
    }

    private void handleSaveLogs() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Save Logs");
        fc.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text files (*.txt)", "*.txt"));
        fc.setInitialFileName("deepsea_log.txt");

        File file = fc.showSaveDialog(primaryStage);
        if (file != null) {
            boolean ok = manager.saveLog(file.getAbsolutePath());
            if (!ok) showError("Failed to save the log file.");
        }
    }

    private void handleClearLogs() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Clear all current log messages?",
                ButtonType.YES, ButtonType.NO);
        confirm.setTitle("Clear Logs");
        confirm.setHeaderText(null);
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.YES) manager.clearLog();
        });
    }

    // ── Recent files ──────────────────────────────────────────────────────────

    /**
     * Rebuilds the "Open recent" submenu from {@link SaveLoadHandler#getRecentFiles()}.
     * Called lazily when the submenu is about to be shown.
     */
    private void refreshOpenRecent() {
        menuOpenRecent.getItems().clear();

        var recent = saveLoadHandler.getRecentFiles();
        if (recent.isEmpty()) {
            MenuItem empty = new MenuItem("(no recent files)");
            empty.setDisable(true);
            menuOpenRecent.getItems().add(empty);
            return;
        }

        for (String path : recent) {
            String label = new File(path).getName();
            MenuItem item = new MenuItem(label);
            item.setOnAction(e -> saveLoadHandler.openRecent(path));
            menuOpenRecent.getItems().add(item);
        }
    }

    // ── Utility ───────────────────────────────────────────────────────────────

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}