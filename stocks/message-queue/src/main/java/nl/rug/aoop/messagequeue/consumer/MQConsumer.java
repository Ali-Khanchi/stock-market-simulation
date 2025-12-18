package nl.rug.aoop.messagequeue.consumer;

import nl.rug.aoop.messagequeue.message.Message;

/**
 * message queue consumers poll messages out of the message queue.
 */
public interface MQConsumer {
    /**
     * poll a message from the queue.
     * @return the message at the head of the queue.
     */
    Message poll();
}
