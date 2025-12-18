package nl.rug.aoop.application.stockapp;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.networking.server.ClientHandler;
import nl.rug.aoop.networking.util.MessageHandler;

import java.io.IOException;
import java.net.Socket;

/**
 * Client handler for the trader bot.
 */
@Slf4j
public class TraderBotHandler extends ClientHandler {
    @Getter
    private final int traderIx;

    /**
     * Creates a thread that handles a client connection.
     * @param socket         socket to use for the connection.
     * @param id             id of the client.
     * @param messageHandler handler for messages received from the client.
     * @throws IOException if the client could not connect to the server.
     */
    public TraderBotHandler(Socket socket, int id, MessageHandler messageHandler) throws IOException {
        super(socket, id, messageHandler);
        traderIx = Integer.parseInt(in.readLine());
    }
}
