package edu.university.go.server;

import edu.university.go.board.Color;
import edu.university.go.game.Move;

import java.io.*;
import java.net.Socket;
import java.util.UUID;

class ClientHandler implements Runnable {

    private final Socket socket;
    private final GameSession session;
    private final String playerId = UUID.randomUUID().toString();

    private PrintWriter out;
    private BufferedReader in;

    ClientHandler(Socket socket, GameSession session) {
        this.socket = socket;
        this.session = session;
    }

    @Override
    public void run() {
        try {
            in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            session.addPlayer(playerId, this);
            send("CONNECTED " + playerId);

            String line;
            while ((line = in.readLine()) != null) {
                handleCommand(line);
            }

        } catch (IOException e) {
            send("ERROR: connection lost");
        }
    }

    private void handleCommand(String line) {
        // format: MOVE x y COLOR
        String[] parts = line.split(" ");
        if (parts.length == 4 && parts[0].equals("MOVE")) {
            int x = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);
            Color color = Color.valueOf(parts[3]);

            session.handleMove(new Move(color, x, y, playerId));
        } else {
            send("ERROR: invalid command");
        }
    }

    void send(String msg) {
        out.println(msg);
    }
}
