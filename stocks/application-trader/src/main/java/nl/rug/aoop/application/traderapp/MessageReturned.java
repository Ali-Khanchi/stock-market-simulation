package nl.rug.aoop.application.traderapp;

import com.google.gson.JsonSyntaxException;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.util.CommandHandler;
import nl.rug.aoop.messagequeue.message.NetworkMessage;
import nl.rug.aoop.networking.util.MessageHandler;

import java.util.HashMap;
import java.util.Map;

/**
 * Handles messages returned from the stock exchange to the trader bot.
 */
@Slf4j
public class MessageReturned implements MessageHandler {

    private final CommandHandler commandHandler;

    /**
     * Instantiates message handler.
     * @param commandHandler command handler.
     */
    public MessageReturned(CommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    /**
     * Handles a message.
     * @param message message to handle.
     */
    @Override
    public void handleMessage(String message) {
        try {
            NetworkMessage networkMessage = NetworkMessage.fromJSON(message);
            Map<String, Object> options = new HashMap<>();
            String networkMessageHeader;
            if(networkMessage.getHeader() != null) {
                networkMessageHeader = networkMessage.getHeader();
            } else {
                throw new NullPointerException("Header is null");
            }
            options.put("header", networkMessageHeader);
            options.put("body", networkMessage.getMessageBody());
            commandHandler.executeAction(networkMessageHeader, options);
        } catch (JsonSyntaxException | NullPointerException e) {
            log.error("Error while Parsing Json: " + e.getMessage());
        }
    }
}
