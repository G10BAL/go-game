package edu.university.go.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ConsoleUI {

    private final Client client;
    private final BufferedReader console =
            new BufferedReader(new InputStreamReader(System.in));

    public ConsoleUI(Client client) {
        this.client = client;
    }

    public void start() throws IOException {
        System.out.println("Connected to Go server.");
        System.out.println("Commands: MOVE x y | BOARD | QUIT");

        while (true) {
            System.out.print("> ");
            String input = console.readLine();

            if (input == null || input.equalsIgnoreCase("QUIT")) {
                break;
            }

            client.send(input);
            String response = client.receive();
            System.out.println(response);
        }

        client.close();
    }
}
