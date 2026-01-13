package com.boomerang.io;

/**
 * Interface for reading input from various sources.
 * Enables dependency injection and testing.
 */
public interface IInputSource {
    /**
     * Reads a line of text input.
     * @return The input string, or null if input is closed
     */
    String readLine();
    
    /**
     * Checks if more input is available.
     */
    boolean hasInput();
}
