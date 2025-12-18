package nl.rug.aoop.messagequeue.message;

import com.google.gson.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Implementation of Date Time Type Adapter.
 */
public class LocalDateTimeTypeAdapter implements JsonSerializer<LocalDateTime>, JsonDeserializer<LocalDateTime> {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");

    /**
     * convert LocalDateTime to json string.
     * @param localDateTime LocalDateTime to be converted.
     * @param srcType type of LocalDateTime.
     * @param context context of LocalDateTime.
     * @return json string representing the LocalDateTime.
     */

    @Override
    public JsonElement serialize(LocalDateTime localDateTime, Type srcType,
                                 JsonSerializationContext context) {
        return new JsonPrimitive(FORMATTER.format(localDateTime));
    }

    /**
     * convert json string to LocalDateTime.
     * @param json json string to be converted.
     * @param typeOfT type of LocalDateTime.
     * @param context context of LocalDateTime.
     * @return LocalDateTime converted from json string.
     */
    @Override
    public LocalDateTime deserialize(JsonElement json, Type typeOfT,
                                     JsonDeserializationContext context) throws JsonParseException {
        return LocalDateTime.parse(json.getAsString(), FORMATTER);
    }
}
