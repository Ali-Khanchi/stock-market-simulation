package nl.rug.aoop.messagequeue.messagequeuetests;

import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.messagequeues.MessageQueue;
import nl.rug.aoop.messagequeue.messagequeues.PriorityBlockingMessageQueue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PriorityBlockingMessageQueueTest {

    private MessageQueue queue;

    @BeforeEach
    void setUp() {
        queue = new PriorityBlockingMessageQueue();
    }

    @Test
    void testQueueConstructor() {
        assertNotNull(queue);
        assertEquals(0, queue.getSize());
    }

    @Test
    void testQueueMethods() {
        List<Method> methods = List.of(queue.getClass().getDeclaredMethods());
        List<String> methodNames = methods.stream().map(Method::getName).toList();
        assertTrue(methodNames.contains("enqueue"));
        assertTrue(methodNames.contains("dequeue"));
        assertTrue(methodNames.contains("getSize"));
    }


    @Test
    void testSingleEnqueue() {
        Message message = new Message("header", "body");
        queue.enqueue(message);
        assertEquals(1, queue.getSize());
        queue.dequeue();
    }

    @Test
    void testSingleDequeue() {
        Message message = new Message("header", "body");
        queue.enqueue(message);
        assertEquals(message, queue.dequeue());
        assertEquals(0, queue.getSize());
    }

    @Test
    void testSameMessageInsert() {
        Message mes1 = new Message("Header", "Message");
        Message mes2 = new Message("Header", "Message");

        queue.enqueue(mes1);
        queue.enqueue(mes2);

        assertEquals(queue.dequeue(), mes1);
        assertEquals(queue.dequeue(), mes2);
    }

    @Test
    void testQueueEnqueue() {
        Message message2 = new Message("header2", "body2", LocalDateTime.of(10, 1, 1, 1, 1, 1));
        Message message3 = new Message("header3", "body3", LocalDateTime.of(100, 1, 1, 1, 1, 1));
        Message message1 = new Message("header1", "body1", LocalDateTime.of(1, 1, 1, 1, 1, 1));

        queue.enqueue(message3);
        queue.enqueue(message2);
        queue.enqueue(message1);

        assertEquals(message1, queue.dequeue());
        assertEquals(message2, queue.dequeue());
        assertEquals(message3, queue.dequeue());
    }

    @Test
    void testGetSize() {
        Message message1 = new Message("header1", "body1");
        Message message2 = new Message("header2", "body2");
        Message message3 = new Message("header3", "body3");

        assertEquals(0, queue.getSize());

        queue.enqueue(message3);
        queue.enqueue(message1);
        queue.enqueue(message2);

        assertEquals(3, queue.getSize());

        queue.dequeue();
        assertEquals(2, queue.getSize());
        queue.dequeue();
        assertEquals(1, queue.getSize());
        queue.dequeue();
        assertEquals(0, queue.getSize());
    }

    @Test
    void testEnqueueNullMessage() {
        Message message1 = null;
        queue.enqueue(message1);
        assertEquals(0, queue.getSize());
    }


    @Test
    void testInsertNull2() {
        Message message1 = new Message("header1", "body1");
        Message message2 = null;
        queue.enqueue(message2);
        queue.enqueue(message1);
        assertEquals(1, queue.getSize());
        assertEquals(message1, queue.dequeue());

    }

    @Test
    void testEnqueueDuplicateMessages() {
        Message message1 = new Message("headerd", "bodyd");

        queue.enqueue(message1);
        queue.enqueue(message1);

        assertEquals(2, queue.getSize());
        Message dupMessage = queue.dequeue();
        assertEquals(dupMessage, queue.dequeue());
    }

    @Test
    void testDequeueNull() {
        assertNull(queue.dequeue());
        assertNull(queue.dequeue());
    }
}