package com.boomerang;

import com.boomerang.factory.AustraliaGameFactory;
import com.boomerang.factory.IGameModeFactory;
import com.boomerang.network.GameClient;
import com.boomerang.network.GameServer;

/**
 * Main application class for Boomerang Australia.
 * Supports two modes:
 * 
 * SERVER MODE (Host game):
 *   java BoomerangGame <numPlayers> <numBots>
 *   Example: java BoomerangGame 2 0  - Host for 2 players, 0 bots
 *   
 * CLIENT MODE (Join game):
 *   java BoomerangGame <server-ip>
 *   Example: java BoomerangGame 127.0.0.1  - Connect to localhost
 */
public class BoomerangGame {
    
    public static void main(String[] args) {
        try {
            if (args.length == 0) {
                printUsage();
                return;
            }
            
            // Check if running in client mode (1 argument that's an IP address)
            if (args.length == 1) {
                // Client mode - connect to server
                runClient(args[0]);
            } else if (args.length == 2) {
                // Server mode - host the game
                runServer(args);
            } else {
                printUsage();
            }
            
        } catch (NumberFormatException e) {
            System.err.println("Error: Server mode arguments must be integers");
            printUsage();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Runs in client mode - connects to a remote server.
     */
    private static void runClient(String serverAddress) throws Exception {
        GameClient client = new GameClient(serverAddress);
        client.connect();
    }
    
    /**
     * Runs in server mode - hosts the game.
     */
    private static void runServer(String[] args) throws Exception {
        int numPlayers = Integer.parseInt(args[0]);
        int numBots = Integer.parseInt(args[1]);
        
        // Validation
        if (numPlayers < 2 || numPlayers > 4) {
            System.err.println("Error: Number of players must be between 2 and 4");
            printUsage();
            return;
        }
        
        if (numBots < 0 || numBots >= numPlayers) {
            System.err.println("Error: Number of bots must be between 0 and numPlayers-1");
            printUsage();
            return;
        }
        
        // Create and start server
        IGameModeFactory gameMode = new AustraliaGameFactory();
        
        System.out.println("================================");
        System.out.println("  BOOMERANG: AUSTRALIA");
        System.out.println("================================");
        System.out.println("Players: " + numPlayers + " (Bots: " + numBots + ")");
        System.out.println("Rounds: " + gameMode.getNumberOfRounds());
        System.out.println("================================\n");
        
        GameServer server = new GameServer(gameMode, numPlayers, numBots);
        server.start();
    }
    
    /**
     * Prints usage information.
     */
    private static void printUsage() {
        System.out.println("\n========================================");
        System.out.println("  BOOMERANG: AUSTRALIA");
        System.out.println("========================================");
        System.out.println("\nUsage:");
        System.out.println("  SERVER MODE (Host game):");
        System.out.println("    java BoomerangGame <numPlayers> <numBots>");
        System.out.println("\n  CLIENT MODE (Join game):");
        System.out.println("    java BoomerangGame <server-ip>");
        System.out.println("\n========================================");
        System.out.println("SERVER MODE Examples:");
        System.out.println("  java BoomerangGame 2 0");
        System.out.println("    → Host game for 2 players, 0 bots");
        System.out.println("    → You play as Player 0 (host)");
        System.out.println("    → Waiting for 1 remote player to connect");
        System.out.println("\n  java BoomerangGame 3 1");
        System.out.println("    → Host game for 3 players, 1 bot");
        System.out.println("    → You play as Player 0 (host)");
        System.out.println("    → Bot is Player 1");
        System.out.println("    → Waiting for 1 remote player (Player 2)");
        System.out.println("\n  java BoomerangGame 4 2");
        System.out.println("    → Host game for 4 players, 2 bots");
        System.out.println("    → You + 2 bots + 1 remote player");
        System.out.println("\n========================================");
        System.out.println("CLIENT MODE Examples:");
        System.out.println("  java BoomerangGame 127.0.0.1");
        System.out.println("    → Connect to server on localhost");
        System.out.println("\n  java BoomerangGame 192.168.1.100");
        System.out.println("    → Connect to server on LAN");
        System.out.println("\n========================================");
        System.out.println("Network Setup:");
        System.out.println("  1. Start server: java BoomerangGame 2 0");
        System.out.println("  2. In another terminal/computer:");
        System.out.println("     java BoomerangGame <server-ip>");
        System.out.println("  3. Game starts when all players connect");
        System.out.println("========================================\n");
    }
}

