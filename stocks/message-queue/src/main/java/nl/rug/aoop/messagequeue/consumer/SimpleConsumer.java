package nl.rug.aoop.messagequeue.consumer;

import lombok.Getter;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.messagequeues.MessageQueue;

/**
 * Implementation of a producer that puts messages into a message queue.
 */

public class SimpleConsumer implements MQConsumer {
    @Getter
    private final MessageQueue mq;

    /**
     * constructor for a Consumer.
     * @param mq message queue to put messages into.
     */

    public SimpleConsumer(MessageQueue mq) {
        this.mq = mq;
    }

    /**
     * poll message from message queue.
     * @return message polled.
     */

    @Override
    public Message poll() {
        return mq.dequeue();
    }
}
