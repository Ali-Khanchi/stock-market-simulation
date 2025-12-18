package nl.rug.aoop.messagequeue.producer;

import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.messagequeues.MessageQueue;

/**
 * Implementation of a producer that puts messages into a message queue.
 */

public class SimpleProducer implements MQProducer {

    private final MessageQueue mq;

    /**
     * constructor for a producer.
     * @param mq message queue to put messages into.
     */
    public SimpleProducer(MessageQueue mq) {
        this.mq = mq;
    }

    @Override
    public void put(Message message) {
        mq.enqueue(new Message("Header", "hello"));
    }
}
