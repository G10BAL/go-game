package edu.university.go.server;

import edu.university.go.game.*;

import java.util.HashMap;
import java.util.Map;

class GameSession implements GameObserver {

    private final Game game;
    private final Map<String, ClientHandler> players = new HashMap<>();

    GameSession(Game game) {
        this.game = game;
        this.game.addObserver(this);
    }
    
    void addPlayer(String playerId, ClientHandler handler) {
        players.put(playerId, handler);
        game.addPlayer(playerId);
    }

    void handleMove(Move move) {
        try {
            game.makeMove(move);
        } catch (Exception e) {
            players.get(move.playerId())
                   .send("ERROR: " + e.getMessage());
        }
    }

    @Override
    public void onGameEvent(GameEvent event) {
        broadcast("EVENT: " + event);
    }

    private void broadcast(String msg) {
        players.values().forEach(p -> p.send(msg));
    }

    // constructor for testing purposes
    GameSession() {
        this.game = null;
    }
}
