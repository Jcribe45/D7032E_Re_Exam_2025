package com.boomerang.io;

/**
 * Interface for sending output to various destinations.
 * Enables dependency injection and testing.
 */
public interface IOutputSink {
    /**
     * Sends a message.
     * @param message The message to send
     */
    void sendMessage(String message);
    
    /**
     * Sends a message with a newline.
     * @param message The message to send
     */
    void sendLine(String message);
    
    /**
     * Sends a blank line.
     */
    default void sendBlankLine() {
        sendLine("");
    }
}
