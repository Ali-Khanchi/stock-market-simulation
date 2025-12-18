package nl.rug.aoop.networking.server;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.util.MessageHandler;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

import static java.util.concurrent.Executors.newCachedThreadPool;

/**
 * Server class that accepts connections from clients and handles them.
 */

@Slf4j
public class Server implements Runnable {
    /**
     * The server socket.
     */
    @Getter
    protected final ServerSocket serverSocket;
    /**
     * Whether the server is running.
     */
    @Getter
    protected boolean running;
    /**
     * The id of the server.
     */
    @Getter
    protected int id;
    /**
     * The executor service.
     */
    protected final ExecutorService executorService;
    /**
     * The message handler.
     */
    @Getter
    protected MessageHandler messageHandler;
    /**
     * The client handlers.
     */
    protected final ArrayList<ClientHandler> clientHandlers;

    /**
     * Creates a server that listens for connections on the given port.
     * @param port port to listen on.
     * @param messageHandler handler for messages received from the clients.
     * @throws IOException if the server could not be created.
     */
    public Server(int port, MessageHandler messageHandler) throws IOException {
        this.messageHandler = messageHandler;
        running = false;
        serverSocket = new ServerSocket(port);
        executorService = newCachedThreadPool();
        clientHandlers = new ArrayList<>();
        id = 0;
    }

    @Override
    public void run() {
        log.info("Running server");
        running = true;
        while(running) {
            try {
                Socket socket = this.serverSocket.accept();
                log.info("New connection from client");
                ClientHandler clientHandler = new ClientHandler(socket, id, messageHandler);
                clientHandlers.add(clientHandler);
                executorService.submit(clientHandler);
                id++;
            } catch (IOException e) {
                log.error("Error accepting client: " + e.getMessage());
            }
        }
    }

    /**
     * Broadcasts a message to all clients.
     * @param message message to broadcast.
     */
    public void broadcast(String message) {
        for (ClientHandler clientHandler : clientHandlers) {
            try {
                clientHandler.sendMessage(message);
            } catch (IOException e) {
                log.error("Error sending message to client: " + e.getMessage());
            }
        }
    }

    /**
     * Terminates the server.
     * @throws IOException if the server could not be terminated.
     */
    public void terminate() throws IOException {
        running = false;
        serverSocket.close();
        executorService.shutdown();
    }

    public Integer getPort() {
        return serverSocket.getLocalPort();
    }

    public Integer getNoClients() {
        return clientHandlers.size();
    }
}
