package pt.isec.pa.deepsea.ui;

import javafx.stage.FileChooser;
import javafx.stage.Window;
import pt.isec.pa.deepsea.model.DeepSeaManager;

import java.io.File;
import java.util.LinkedList;
import java.util.List;
import java.util.prefs.Preferences;

/**
 * Handles save/load operations and tracks recently opened files.
 * Uses a FileChooser for save as and open dialogs.
 */
public class SaveLoadHandler {

    private static final int MAX_RECENT = 5;
    private static final String PREF_KEY = "recent_files";
    private static final String SEPARATOR = ";";

    private final DeepSeaManager manager;
    private final Preferences prefs;

    /**
     * Constructs the handler for the given manager.
     *
     * @param manager the model facade
     */
    public SaveLoadHandler(DeepSeaManager manager) {
        this.manager = manager;
        this.prefs = Preferences.userNodeForPackage(SaveLoadHandler.class);
    }

    /**
     * Opens a FileChooser to choose a destination and saves the current game.
     *
     * @param owner the window that owns the FileChooser
     * @return true if the save was successful, false if cancelled or failed
     */
    public boolean saveAs(Window owner) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save Game");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Deep Sea Game", "*.dsm"));
        File file = chooser.showSaveDialog(owner);
        if (file == null) return false;

        boolean ok = manager.save(file.getAbsolutePath());
        if (ok) addRecent(file.getAbsolutePath());
        return ok;
    }

    /**
     * Opens a FileChooser to choose a file and loads the game from it.
     *
     * @param owner the window that owns the FileChooser
     * @return true if the load was successful, false if cancelled or failed
     */
    public boolean open(Window owner) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Open Game");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Deep Sea Game", "*.dsm"));
        File file = chooser.showOpenDialog(owner);
        if (file == null) return false;

        boolean ok = manager.load(file.getAbsolutePath());
        if (ok) addRecent(file.getAbsolutePath());
        return ok;
    }

    /**
     * Opens a game from a previously opened path (used by the Open Recent submenu).
     * @param path the file path
     * @return true if the load was successful
     */
    public boolean openRecent(String path) {
        boolean ok = manager.load(path);
        if (ok) addRecent(path);
        return ok;
    }

    /**
     * Returns the list of recently opened files, most recent first.
     * @return list of file paths MAX_RECENT entries
     */
    public List<String> getRecentFiles() {
        String stored = prefs.get(PREF_KEY, "");
        List<String> result = new LinkedList<>();
        if (stored.isBlank()) return result;
        for (String s : stored.split(SEPARATOR)) {
            if (!s.isBlank()) result.add(s);
        }
        return result;
    }

    /**
     * Adds a path to the recent files list. Removes duplicates and limits size to MAX_RECENT
     * @param path the file path to add
     */
    private void addRecent(String path) {
        LinkedList<String> recent = new LinkedList<>(getRecentFiles());
        recent.remove(path);
        recent.addFirst(path);
        while (recent.size() > MAX_RECENT) recent.removeLast();
        prefs.put(PREF_KEY, String.join(SEPARATOR, recent));
    }
}