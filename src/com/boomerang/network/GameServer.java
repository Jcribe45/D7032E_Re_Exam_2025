package com.boomerang.network;

import com.boomerang.factory.IGameModeFactory;
import com.boomerang.game.GameEngine;
import com.boomerang.io.ConsoleInput;
import com.boomerang.io.ConsoleOutput;
import com.boomerang.model.Player;
import com.boomerang.player.BotPlayer;
import com.boomerang.player.HumanPlayer;
import com.boomerang.player.IPlayer;
import com.boomerang.player.NetworkPlayer;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

/**
 * Game server that hosts the game and accepts client connections.
 */
public class GameServer {
    private static final int PORT = 2048;
    private final IGameModeFactory gameMode;
    private final int totalPlayers;
    private final int numBots;
    private final ServerSocket serverSocket;
    private final List<IPlayer> players;
    
    public GameServer(IGameModeFactory gameMode, int totalPlayers, int numBots) throws IOException {
        this.gameMode = gameMode;
        this.totalPlayers = totalPlayers;
        this.numBots = numBots;
        this.players = new ArrayList<>();
        
        // Only create server socket if we have remote players
        int numRemotePlayers = totalPlayers - numBots - 1; // -1 for host
        if (numRemotePlayers > 0) {
            this.serverSocket = new ServerSocket(PORT);
            System.out.println("Server started on port " + PORT);
            System.out.println("Waiting for " + numRemotePlayers + " player(s) to connect...");
        } else {
            this.serverSocket = null;
        }
    }
    
    /**
     * Starts the server, waits for connections, and runs the game.
     */
    public void start() throws Exception {
        // Add the host player (player 0)
        Player hostPlayerModel = new Player(0, "Host");
        IPlayer hostPlayer = new HumanPlayer(
            hostPlayerModel,
            new ConsoleInput(),
            new ConsoleOutput()
        );
        players.add(hostPlayer);
        System.out.println("You are player 0 (Host)");
        
        // Add bot players
        for (int i = 1; i <= numBots; i++) {
            Player botModel = new Player(i, "Bot " + i);
            IPlayer bot = new BotPlayer(botModel);
            players.add(bot);
            System.out.println("Bot player " + i + " added");
        }
        
        // Accept remote player connections
        int nextPlayerId = numBots + 1;
        int numRemotePlayers = totalPlayers - numBots - 1;
        
        for (int i = 0; i < numRemotePlayers; i++) {
            System.out.println("Waiting for player " + nextPlayerId + " to connect...");
            Socket clientSocket = serverSocket.accept();
            
            Player playerModel = new Player(nextPlayerId, "Remote " + nextPlayerId);
            NetworkPlayer networkPlayer = new NetworkPlayer(playerModel, clientSocket);
            players.add(networkPlayer);
            
            System.out.println("Player " + nextPlayerId + " connected from " + 
                             clientSocket.getInetAddress().getHostAddress());
            nextPlayerId++;
        }
        
        System.out.println("\nAll players connected! Starting game...\n");
        
        // Start the game
        GameEngine engine = new GameEngine(gameMode, players);
        Player winner = engine.playGame();
        
        System.out.println("\n================================");
        System.out.println("Game completed!");
        System.out.println("Winner: Player " + winner.getPlayerId() + 
                         " with " + winner.getScoreSheet().getTotalScore() + " points");
        System.out.println("================================");
        
        // Clean up
        cleanup();
    }
    
    /**
     * Closes all connections and cleans up resources.
     */
    private void cleanup() {
        try {
            // Close network players
            for (IPlayer player : players) {
                if (player instanceof NetworkPlayer) {
                    ((NetworkPlayer) player).close();
                }
            }
            
            // Close server socket
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            System.err.println("Error during cleanup: " + e.getMessage());
        }
    }
}
