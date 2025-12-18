package nl.rug.aoop.messagequeue.messagequeues;

import nl.rug.aoop.messagequeue.message.Message;

import java.util.*;

/**
 * message queue that orders messages based on their timestamp.
 */
public class OrderedQueue implements MessageQueue {

    private final Queue<Message> queue;

    /**
     * construct the ordered queue using a priority queue implementation that compares by timestamp.
     */
    public OrderedQueue() {
        Comparator<Message> messageCompare = Comparator.comparing(Message::getTimestamp);
        this.queue = new PriorityQueue<>(messageCompare);
    }

    /**
     * queue messages into the message queue.
     * @param message message to be put in.
     */

    @Override
    public void enqueue(Message message) {
        if (message != null) {
            queue.add(message);
        }
    }

    /**
     * remove and return message at head of queue.
     * @return message The message from the head of the queue to be returned.
     */

    @Override
    public Message dequeue() {
        return queue.poll();
    }

    /**
     * get number of messages in the message queue.
     * @return number of messages.
     */

    @Override
    public int getSize() {
        return queue.size();
    }
}
