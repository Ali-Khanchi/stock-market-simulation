package nl.rug.aoop.messagequeue.producertests;

import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.messagequeues.MessageQueue;
import nl.rug.aoop.messagequeue.messagequeues.UnorderedQueue;
import nl.rug.aoop.messagequeue.producer.SimpleProducer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleProducerTest {

    MessageQueue uq;
    SimpleProducer puq;
    @BeforeEach
    void setUp() {
        uq = new UnorderedQueue();
        puq = new SimpleProducer(uq);
    }

    void testProducerConstructor() {
        assertNotNull(puq);
    }

    @Test
    void testProduce() {
        assertEquals(uq.getSize(), 0);
        puq.put(new Message("Header", "hello"));
        assert (uq.getSize() == 1);
    }

    @Test
    void testProduceMultiple() {
        assertEquals(uq.getSize(), 0);
        puq.put(new Message("Header", "hello"));
        puq.put(new Message("Header", "hello"));
        puq.put(new Message("Header", "hello"));
        assert (uq.getSize() == 3);
    }
}