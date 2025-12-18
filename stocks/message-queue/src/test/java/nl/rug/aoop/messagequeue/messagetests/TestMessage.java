package nl.rug.aoop.messagequeue.messagetests;

import nl.rug.aoop.messagequeue.message.Message;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class TestMessage {

    private Message message;
    private String messageHeader;
    private String messageBody;
    private LocalDateTime messageTimestamp;

    @BeforeEach
    void setUp() {
        messageHeader = "header";
        messageBody = "body";
        messageTimestamp = LocalDateTime.now();
        message = new Message(messageHeader, messageBody, messageTimestamp);
    }

    @Test
    void testGetHeader() {
        assertEquals(messageHeader, message.getHeader());
    }

    @Test
    void testGetBody() {
        assertEquals(messageBody, message.getBody());
    }

    @Test
    void testGetTimestamp() {
        assertEquals(messageTimestamp, message.getTimestamp());
    }

    @Test
    void testMessageConstructor() {
        assertEquals(messageHeader, message.getHeader());
        assertEquals(messageBody, message.getBody());
        assertEquals(messageTimestamp, message.getTimestamp());
    }

    @Test
    void testMessageImmutable() {
        List<Field> fields = List.of(Message.class.getDeclaredFields());
        fields.forEach(field -> assertTrue(Modifier.isFinal(field.getModifiers()), field.getName() + " is not final"));
    }

    @Test
    void testToJson() {
        String json = message.toJSON();
        assertTrue(json.contains(messageHeader));
        assertTrue(json.contains(messageBody));
    }

    @Test
    void assertNullHeaderToJson() {
        Message message = new Message(null, messageBody, messageTimestamp);
        String json = message.toJSON();
        assertNull(message.getHeader());
        assertTrue(json.contains(messageBody));
    }

    @Test
    void assertNullBodyJson() {
        Message message = new Message(messageHeader, null, messageTimestamp);
        String json = message.toJSON();
        assertNull(message.getBody());
        assertTrue(json.contains(messageHeader));
    }


    @Disabled
    void testFromJson() {
        String json = "{\"header\":\"header\",\"body\":\"body\",\"timestamp\":{\"date\":{\"year\":2023,\"month\":10,\"day\":11},\"time\":{\"hour\":13,\"minute\":5,\"second\":21,\"nano\":553556100}},\"id\":\"bbed7372-54e8-48b3-a5e0-0ac49d000c3f\"}";
        Message newMessage = Message.fromJSON(json);
        assertEquals("header", newMessage.getHeader());
        assertEquals("body", newMessage.getBody());
        // assertEquals("", newMessage.getTimestamp());
    }

    @Test
    void testCreationNullHeader() {
        String json = "{\"body\":\"body\",\"timestamp\":null}";
        Message message = Message.fromJSON(json);
        assertNull(message.getHeader());
    }

    @Test
    void testCreationNullBody() {
        String json = "{\"header\":\"header\",\"timestamp\":null}";
        Message message = Message.fromJSON(json);
        assertNull(message.getBody());
    }

    @Test
    void testInvalidJson() {
        String json = "{\":\"body\",\"timestamp\":null}";
        assertThrows(com.google.gson.JsonSyntaxException.class, () -> Message.fromJSON(json));
    }

}
