package nl.rug.aoop.order.loading;

import com.google.gson.*;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Type;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Deserializer for the stock map.
 */
@Slf4j
public class StringStockMapDeserializer implements JsonDeserializer<Map<String, Stock>> {
    @Override
    public Map<String, Stock> deserialize(JsonElement elem, Type type,
        JsonDeserializationContext jDC) throws JsonParseException {
        return elem.getAsJsonObject()
                .entrySet()
                .stream()
                .collect(
                        Collectors.toMap(
                                Map.Entry::getKey,
                                e -> formatStock(e.getValue())));
    }

    private Stock formatStock(JsonElement value) {
        Gson gson = new Gson();
        return gson.fromJson(value, Stock.class);
    }
}
