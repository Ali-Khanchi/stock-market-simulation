package nl.rug.aoop.messagequeue.messagequeues;

import nl.rug.aoop.messagequeue.message.Message;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Implementation of a unordered message queue.
 */
public class UnorderedQueue implements MessageQueue {

    private final Queue<Message> queue;

    /**
     * constructor for a unordered queue.
     */
    public UnorderedQueue() {
        this.queue = new LinkedList<>();
    }

    @Override
    public void enqueue(Message message) {
        if(message != null) {
            queue.add(message);
        }
    }

    @Override
    public Message dequeue() {
        return queue.poll();
    }

    @Override
    public int getSize() {
        return queue.size();
    }
}
