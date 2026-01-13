package com.boomerang.network;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

/**
 * Game client that connects to a remote game server.
 */
public class GameClient {
    private static final int PORT = 2048;
    private final String serverAddress;
    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;
    
    public GameClient(String serverAddress) {
        this.serverAddress = serverAddress;
    }
    
    /**
     * Connects to the server and starts the client session.
     */
    public void connect() throws Exception {
        System.out.println("Connecting to server at " + serverAddress + ":" + PORT + "...");
        
        // Connect to server
        socket = new Socket(serverAddress, PORT);
        
        // IMPORTANT: Create output stream BEFORE input stream to avoid deadlock
        output = new ObjectOutputStream(socket.getOutputStream());
        output.flush();
        input = new ObjectInputStream(socket.getInputStream());
        
        System.out.println("Connected to server!");
        
        // Start client loop
        runClientLoop();
    }
    
    /**
     * Main client loop that receives messages and sends responses.
     */
    private void runClientLoop() {
        Scanner scanner = new Scanner(System.in);
        
        try {
            String message;
            while (true) {
                // Read message from server
                try {
                    message = (String) input.readObject();
                } catch (EOFException e) {
                    System.out.println("\nConnection closed by server.");
                    break;
                } catch (ClassNotFoundException e) {
                    System.err.println("Protocol error: " + e.getMessage());
                    continue;
                }
                
                // Display message
                System.out.println(message);
                
                // Check if we need to respond
                if (message.contains("Type the letter of the card to draft") ||
                    message.contains("Type") || 
                    message.contains("keep")) {
                    
                    // Get user input
                    String response = scanner.nextLine();
                    
                    // Send response to server
                    output.writeObject(response);
                    output.flush();
                }
                
                // Check for game end
                if (message.contains("GAME OVER") || message.contains("winner")) {
                    // Wait a bit more for final messages
                    try {
                        Thread.sleep(1000);
                        while (input.available() > 0) {
                            message = (String) input.readObject();
                            System.out.println(message);
                        }
                    } catch (Exception e) {
                        // Ignore
                    }
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Connection error: " + e.getMessage());
        } finally {
            cleanup();
            scanner.close();
        }
    }
    
    /**
     * Closes the connection and cleans up resources.
     */
    private void cleanup() {
        try {
            if (output != null) output.close();
            if (input != null) input.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}
