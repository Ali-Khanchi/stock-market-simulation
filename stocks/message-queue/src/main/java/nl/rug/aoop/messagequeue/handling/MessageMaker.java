package nl.rug.aoop.messagequeue.handling;

import com.google.gson.JsonSyntaxException;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import nl.rug.aoop.command.util.CommandHandler;
import nl.rug.aoop.messagequeue.message.NetworkMessage;
import nl.rug.aoop.networking.util.MessageHandler;
import nl.rug.aoop.networking.util.MessageReturner;
import java.util.HashMap;
import java.util.Map;

/**
 * Class that handles messages.
 */

@Slf4j
public class MessageMaker implements MessageHandler {
    @Getter
    private final CommandHandler commandHandler;

    /**
     * Creates a message handler.
     * @param ch command handler to handle commands.
     */

    public MessageMaker(CommandHandler ch) {
        this.commandHandler = ch;
    }

    /**
     * Handles a message.
     * @param networkMessageJSON message to handle.
     */
    @Override
    public void handleMessage(String networkMessageJSON) {
        try {
            NetworkMessage networkMessage = NetworkMessage.fromJSON(networkMessageJSON);
            Map<String, Object> options = new HashMap<>();
            MessageReturner messageReturner = null;
            String networkMessageHeader = null;
            if(networkMessage.getHeader() != null) {
                networkMessageHeader = networkMessage.getHeader();
            } else {
                throw new NullPointerException("Header is null");
            }
            options.put("header", networkMessageHeader);
            options.put("body", networkMessage.getMessageBody());
            options.put("returner", messageReturner);
            commandHandler.executeAction(networkMessageHeader, options);
        } catch (JsonSyntaxException | NullPointerException e) {
            log.error("Error while Parsing Json: " + e.getMessage());
        }
    }
}
