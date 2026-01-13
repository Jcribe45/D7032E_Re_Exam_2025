package com.boomerang.io;

/**
 * Console-based output sink using System.out.
 */
public class ConsoleOutput implements IOutputSink {
    
    @Override
    public void sendMessage(String message) {
        System.out.print(message);
    }
    
    @Override
    public void sendLine(String message) {
        System.out.println(message);
    }
}
