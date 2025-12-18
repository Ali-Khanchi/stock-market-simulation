package nl.rug.aoop.messagequeue.messagecommands;

import nl.rug.aoop.command.util.Command;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.messagequeues.MessageQueue;
import java.util.Map;

/**
 * Command for putting a message in a message queue.
 */

public class MQPutCommand implements Command {
    private final MessageQueue messageQueue;

    /**
     * Constructor for the command.
     * @param messageQueue The message queue to put the message in.
     */

    public MQPutCommand(MessageQueue messageQueue) {
        this.messageQueue = messageQueue;
    }

    /**
     * Executes the command.
     * @param params The parameters for the command.
     */

    @Override
    public void execute(Map<String, Object> params) {
        Message message = Message.fromJSON((String) params.get("body"));
        messageQueue.enqueue(message);
    }
}
