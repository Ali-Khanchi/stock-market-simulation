package nl.rug.aoop.messagequeue.producer;

import nl.rug.aoop.messagequeue.message.Message;

/**
 * message queue producer put messages into the message queue.
 */
public interface MQProducer {
    /**
     * put a message into the queue.
     * @param message message that is added to the queue.
     */
    void put(Message message);
}
