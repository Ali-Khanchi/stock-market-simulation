package nl.rug.aoop.messagequeue.message;

import com.google.gson.Gson;
import lombok.Getter;

/**
 * Implementation of a message.
 */
public class NetworkMessage {
    @Getter
    private final String header;
    @Getter
    private final String messageBody;

    private static final Gson GSON = new Gson();

    /**
     * construct a message with an automatically set timestamp at creation and a random uuid.
     * @param header      header of the created message.
     * @param messageBody content of the body of the message.
     */

    public NetworkMessage(String header, String messageBody) {
        this.header = header;
        this.messageBody = messageBody;
    }

    /**
     * convert message to json string.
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

    public static NetworkMessage fromJSON(String json) {
        return GSON.fromJson(json, NetworkMessage.class);
    }
}
