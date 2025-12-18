package nl.rug.aoop.messagequeue.consumertests;

import nl.rug.aoop.messagequeue.consumer.SimpleConsumer;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.messagequeues.MessageQueue;
import nl.rug.aoop.messagequeue.messagequeues.UnorderedQueue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleConsumerTest {

    private SimpleConsumer consumer;
    private MessageQueue mq;

    @BeforeEach
    void setUp() {
        mq = new UnorderedQueue();
        consumer = new SimpleConsumer(mq);
    }

    @Test
    void testConsumerConstructor() {
        assertEquals(mq, consumer.getMq());
    }

    @Test
    void testPoll() {
        Message msg1 = new Message("header", "body");
        Message msg2 = new Message("header", "body");
        mq.enqueue(msg1);
        mq.enqueue(msg2);

        assertEquals(msg1, consumer.poll());
        assertEquals(msg2, consumer.poll());
        assertNull(consumer.poll());
    }

}
