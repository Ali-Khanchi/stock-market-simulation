package nl.rug.aoop.networking.server;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.util.MessageHandler;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Thread that handles a client connection.
 */

@Slf4j
public class ClientHandler implements Runnable {
    @Getter
    private final Socket socket;
    @Getter
    private final int id;
    /**
     * Reader for the client socket.
     */
    protected BufferedReader in;
    private PrintWriter out;
    @Getter
    private boolean running = false;
    @Getter
    private final MessageHandler messageHandler;
    private boolean connected;

    /**
     * Creates a thread that handles a client connection.
     * @param socket socket to use for the connection.
     * @param id id of the client.
     * @param messageHandler handler for messages received from the client.
     * @throws IOException if the client could not connect to the server.
     */

    public ClientHandler(Socket socket, int id, MessageHandler messageHandler) throws IOException {
        this.socket = socket;
        this.id = id;
        this.messageHandler = messageHandler;
        connected = true;
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    /**
     * Handles the client connection.
     */

    @Override
    public void run() {
        this.running = true;
        while (this.running) {
            try {
                String line = in.readLine();
                messageHandler.handleMessage(line);
            } catch (IOException e) {
                log.error("Exception encountered in client handler id: " + id + " " + e.getMessage());
                this.terminate();
            }
        }
    }

    /**
     * Sends a message to the client.
     * @param message message to send.
     */
    public void sendMessage(String message) throws IOException {
        if(running) {
            out.println(message);
        } else {
            throw new IOException("Client handler is not running");
        }
    }

    /**
     * Terminates the client connection.
     */
    public void terminate() {
        running = false;
        try {
            this.socket.close();
        } catch (IOException e) {
            log.error("Error closing socket: " + e.getMessage());
        }
    }
}
