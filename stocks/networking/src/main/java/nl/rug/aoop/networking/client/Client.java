package nl.rug.aoop.networking.client;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.util.MessageHandler;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.time.Duration;

import static org.awaitility.Awaitility.await;

/**
 * Client class that connects to a server and sends messages to it.
 */
@Slf4j
public class Client implements Runnable {
    @Getter
    private final InetSocketAddress serverAddress;
    @Getter
    private boolean running;
    @Getter
    private boolean connected;
    @Getter
    private final Socket socket;
    @Getter
    private BufferedReader in;
    @Getter
    private PrintWriter out;
    private static final int TIMEOUT = 5000;
    @Getter
    private final MessageHandler messageHandler;

    /**
     * Creates a client that connects to a server at the given address and port.
     * @param serverAddress address of the server.
     * @param messageHandler handler for messages received from the server.
     * @throws IOException if the client could not connect to the server.
     */
    public Client(InetSocketAddress serverAddress, MessageHandler messageHandler) throws IOException {
        this(serverAddress, messageHandler, new Socket());
    }

    /**
     * Creates a client that connects to a server at the given address and port.
     * @param add address of the server.
     * @param messageHandler handler for messages received from the server.
     * @param socket socket to use for the connection.
     * @throws IOException if the client could not connect to the server.
     */
    public Client(InetSocketAddress add, MessageHandler messageHandler, Socket socket) throws IOException {
        this.serverAddress = add;
        this.messageHandler = messageHandler;
        running = false;
        connected = false;
        this.socket = initSocket(socket);
    }

    /**
     * Initializes the socket and connects it to the server.
     * @param socket socket to initialize.
     * @return the initialized socket.
     * @throws IOException if the client could not connect to the server.
     */
    public Socket initSocket(Socket socket) throws IOException {
        log.info("Connecting to server at " + serverAddress.toString());
        socket.connect(serverAddress, TIMEOUT);
        log.info("Connected to server at " + serverAddress.toString());
        await().atMost(Duration.ofSeconds(1)).until(socket::isConnected);
            if(!socket.isConnected()) {
                log.error("Could not connect to server at " + serverAddress.toString());
                throw new IOException("Could not connect to server at " + serverAddress);
            } else {
                connected = true;
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
        }
        return socket;
    }

    /**
     * Sends a message to the server.
     * @param message message to send.
     * @throws IOException if the client is not running.
     */
    public void sendMessage(String message) throws IOException {
        if(running) {
            out.println(message);
        } else {
            throw new IOException("Client is not running");
        }
    }

    /**
     * Starts the client.
     */
    @Override
    public void run() {
        log.info("Running client");
        running = true;
        while(running) {
            try {
                String line = in.readLine();
                messageHandler.handleMessage(line);
            } catch (IOException e) {
                log.error("Error reading from server: " + e.getMessage());
            }
        }
    }

    /**
     * Terminates the client.
     */
    public void terminate() {
        try {
            socket.close();
        } catch (IOException e) {
            log.error("Could not close socket");
        }
        log.info("Socket closed.");
        running = false;
        connected = false;
    }
}
