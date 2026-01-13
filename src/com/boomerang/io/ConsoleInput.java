package com.boomerang.io;

import java.util.Scanner;

/**
 * Console-based input source using Scanner.
 */
public class ConsoleInput implements IInputSource {
    private final Scanner scanner;
    
    public ConsoleInput() {
        this.scanner = new Scanner(System.in);
    }
    
    @Override
    public String readLine() {
        try {
            if (scanner.hasNextLine()) {
                return scanner.nextLine();
            }
        } catch (Exception e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public boolean hasInput() {
        return scanner.hasNextLine();
    }
}
