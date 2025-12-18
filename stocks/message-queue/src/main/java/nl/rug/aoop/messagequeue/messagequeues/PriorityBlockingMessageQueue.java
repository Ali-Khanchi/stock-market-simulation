package nl.rug.aoop.messagequeue.messagequeues;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.message.Message;

import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;

/**
 * Implementation of a priority blocking message queue.
 */
@Slf4j
public class PriorityBlockingMessageQueue implements MessageQueue{

    private final Queue<Message> pbq;

    /**
     * constructor for a priority blocking queue.
     */

    public PriorityBlockingMessageQueue() {
        pbq = new PriorityBlockingQueue<>();
    }

    @Override
    public void enqueue(Message message) {
        if (message != null) {
            pbq.add(message);
        }
    }

    @Override
    public Message dequeue() {
        return pbq.poll();
    }

    @Override
    public int getSize() {
        return pbq.size();
    }
}
