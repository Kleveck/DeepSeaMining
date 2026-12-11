package pt.isec.pa.deepsea.model.io;

import pt.isec.pa.deepsea.model.data.support.Constants;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Singleton logger for the Deep Sea Mining game.
 * <p>
 * Records all operations performed on the game model, associating each message
 * with the date and time it was reported. The timestamp is generated automatically
 * by this class — it is never received as a parameter.
 * </p>
 * <p>
 * Provides operations to consult, save to a text file, and clear all messages.
 * </p>
 */
public class DeepSeaLog {

    // Singleton ---------------------------------------------------------------------------

    /** The single instance of this class. */
    private static DeepSeaLog instance;

    /**
     * Returns the single instance of DeepSeaLog, creating it if necessary.
     *
     * @return the singleton instance
     */
    public static DeepSeaLog getInstance() {
        if (instance == null) {
            instance = new DeepSeaLog();
        }
        return instance;
    }

    /**
     * Private constructor — prevents external instantiation.
     */
    private DeepSeaLog() {
        messages = new ArrayList<>();
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }


    // State ------------------------------------------------------------------------


    /** List of all log entries, each with a timestamp and message. */
    private final List<String> messages;

    /** Formatter used to generate timestamps. */
    private final DateTimeFormatter formatter;


    // Operations ---------------------------------------------------------------------

    /**
     * Records a new message in the log.
     * <p>
     * The timestamp is generated automatically at the moment this method is called.
     * </p>
     *
     * @param message the message to log
     */
    public void log(String message) {
        if (message == null || message.isBlank()) return;

        String timestamp = LocalDateTime.now().format(formatter);
        messages.add("[" + timestamp + "] " + message);
    }

    /**
     * Returns an unmodifiable view of all log messages.
     * <p>
     * Each entry includes the timestamp and the message, formatted as:
     * {@code [yyyy-MM-dd HH:mm:ss] message}
     * </p>
     *
     * @return immutable list of log entries
     */
    public List<String> getMessages() {
        return Collections.unmodifiableList(messages);
    }

    /**
     * Saves all log messages to a text file, one message per line.
     * <p>
     * The output file name is defined by {@link Constants#LOG_FILE_NAME}.
     * If the file already exists, it will be overwritten.
     * </p>
     *
     * @return true if the file was saved successfully, false if an error occurred
     */
    //save sem nome do ficheiro
    public boolean save() {
        return save(Constants.LOG_FILE_NAME);
    }

    /**
     * Saves all log messages to the given file, one message per line.
     *
     * @param filename the file path to save to
     * @return true if the file was saved successfully
     */
    //save com nome do ficheiro
    public boolean save(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (String message : messages) {
                writer.write(message);
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Clears all log messages.
     */
    public void clear() {
        messages.clear();
    }

    /**
     * Returns the number of messages currently in the log.
     *
     * @return message count
     */
    public int size() {
        return messages.size();
    }

    // -------------------------------------------------------------------------
    // toString
    // -------------------------------------------------------------------------

    /**
     * Returns all log messages as a single string, one per line.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String message : messages) {
            sb.append(message).append("\n");
        }
        return sb.toString();
    }
}