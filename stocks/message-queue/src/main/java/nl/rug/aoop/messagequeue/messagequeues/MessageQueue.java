package nl.rug.aoop.messagequeue.messagequeues;

import nl.rug.aoop.messagequeue.message.Message;

/**
 * defines behaviour for a message queue that allows putting and polling into.
 */
public interface MessageQueue {

    /**
     * queue messages into the message queue.
     * @param message message to be put in.
     */
    void enqueue(Message message);

    /**
     * remove and return message at head of queue.
     * @return message polled.
     */
    Message dequeue();

    /**
     * get number of messages in the message queue.
     * @return number of messages.
     */
    int getSize();

}
