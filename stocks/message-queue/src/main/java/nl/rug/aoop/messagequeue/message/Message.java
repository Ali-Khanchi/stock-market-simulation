package nl.rug.aoop.messagequeue.message;

import com.google.gson.GsonBuilder;
import lombok.Getter;
import com.google.gson.Gson;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Implementation of a message.
 */

public class Message implements Comparable<Message> {
    @Getter
    private final String header;
    @Getter
    private final String body;
    @Getter
    private final LocalDateTime timestamp;
    private final UUID id;
    private static final Gson GSON = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeTypeAdapter())
            .create();

    /**
     * construct a message with an automatically set timestamp at creation and a random uuid.
     * @param messageHeader header of the created message.
     * @param messageBody content of the body of the message.
     */

    public Message(String messageHeader, String messageBody) {
        this(messageHeader, messageBody, LocalDateTime.now());
    }

    /**
     * a constructor used for the testing of messages with different timestamps.
     * @param messageHeader header of the created message.
     * @param messageBody content of the body of the message.
     * @param timestamp timestamp of a message.
     */

    public Message(String messageHeader, String messageBody, LocalDateTime timestamp) {
        this.header = messageHeader;
        this.body = messageBody;
        this.timestamp = timestamp;
        this.id = UUID.randomUUID();
    }

    /**
     * create a network message with a header of what command to execute and body of which commands.
     * @return message with a header and body.
     */

    public NetworkMessage createPutMessage() {
        return new NetworkMessage("MQPut", toJSON());
    }

    /**
     * convert a message to json string.
     * @return json string representing the message.
     */

    public String toJSON() {
        return GSON.toJson(this);
    }

    /**
     * convert json string to message.
     * @param json json string to be converted.
     * @return message converted from json string.
     */

    public static Message fromJSON(String json) {
        return GSON.fromJson(json, Message.class);
    }

    /**
     * compare messages based on their timestamp.
     * @param o message to be compared to.
     * @return int representing the comparison.
     */

    @Override
    public int compareTo(Message o) {
        return this.timestamp.compareTo(o.timestamp);
    }
}
