package nl.rug.aoop.messagequeue.messagecommands;

import nl.rug.aoop.command.util.CommandHandler;
import nl.rug.aoop.messagequeue.messagequeues.MessageQueue;

/**
 * Factory for creating command handlers.
 */

public class MessageQueueCommandFactory {
    private final MessageQueue messageQueue;

    /**
     * Gets the instance of the factory.
     * @param messageQueue The message queue to put the message in.
     */

    public MessageQueueCommandFactory(MessageQueue messageQueue) {
        this.messageQueue = messageQueue;
    }

    /**
     * Gets the instance of the factory.
     * @return The instance of the factory.
     */

    public CommandHandler createCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("MQPut", new MQPutCommand(messageQueue));
        return commandHandler;
    }
}
