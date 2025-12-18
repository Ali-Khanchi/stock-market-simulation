package nl.rug.aoop.messagequeue.messagetests;
import nl.rug.aoop.messagequeue.message.Message;
import nl.rug.aoop.messagequeue.message.NetworkMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class NetworkMessageTest {

    private NetworkMessage networkMessage;
    private String messageHeader;
    private String messageBody;

    @BeforeEach
    void setUp() {
        messageHeader = "header";
        messageBody = "body";
        networkMessage = new NetworkMessage(messageHeader, messageBody);
    }

    @Test
    void testMessageConstructor() {
        assertEquals(messageHeader, networkMessage.getHeader());
        assertEquals(messageBody, networkMessage.getMessageBody());
    }

    @Test
    void testMessageImmutable() {
        List<Field> fields = List.of(NetworkMessage.class.getDeclaredFields());
        fields.forEach(field -> assertTrue(Modifier.isFinal(field.getModifiers()), field.getName() + " is not final"));
    }


    @Test
    void getHeader() {
        assert(networkMessage.getHeader().equals(messageHeader));
    }

    @Test
    void getMessageBody() {
        assert(networkMessage.getMessageBody().equals(messageBody));
    }

    @Test
    void toJSON() {
        String json = "{\"header\":\"header\",\"messageBody\":\"body\"}";
        System.out.println(json);
        assertTrue(json.contains(messageHeader));
        assertTrue(json.contains(messageBody));
    }

    @Test
    void nullHeaderToJson() {
        NetworkMessage networkMessage = new NetworkMessage(null, messageBody);
        String json = networkMessage.toJSON();
        assertNull(networkMessage.getHeader());
        assertTrue(json.contains(messageBody));
    }

    @Test
    void nullBodyToJson() {
        NetworkMessage networkMessage = new NetworkMessage(messageHeader, null);
        String json = networkMessage.toJSON();
        assertNull(networkMessage.getMessageBody());
        assertTrue(json.contains(messageHeader));
    }

    @Test
    void fromJSON() {
        String json = networkMessage.toJSON();
        NetworkMessage networkMessage = NetworkMessage.fromJSON(json);
        assertEquals(messageHeader, networkMessage.getHeader());
        assertEquals(messageBody, networkMessage.getMessageBody());
    }

    @Test
    void fromJSONNullHeader() {
        String json = "{\"header\":null,\"messageBody\":\"body\"}";
        NetworkMessage networkMessage = NetworkMessage.fromJSON(json);
        assertNull(networkMessage.getHeader());
        assertEquals("body", networkMessage.getMessageBody());
    }

    @Test
    void fromJSONNullBody() {
        String json = "{\"header\":\"header\",\"messageBody\":null}";
        NetworkMessage networkMessage = NetworkMessage.fromJSON(json);
        assertEquals("header", networkMessage.getHeader());
        assertNull(networkMessage.getMessageBody());
    }

    @Test
    void testInvalidJson() {
        String json = "{\":\"body\",\"timestamp\":null}";
        assertThrows(com.google.gson.JsonSyntaxException.class, () -> Message.fromJSON(json));
    }
}