package nl.rug.aoop.networking.util;

/**
 * Interface for handling messages.
 */

public interface MessageHandler {
    /**
     * Handles a message.
     * @param message message to handle.
     */

    void handleMessage(String message);
}
