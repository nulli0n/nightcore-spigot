package su.nightexpress.nightcore.db.adapter;

import java.lang.reflect.Type;
import java.math.BigDecimal;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

public final class BigDecimalAdapter implements JsonSerializer<BigDecimal>, JsonDeserializer<BigDecimal> {

    @Override
    public JsonElement serialize(BigDecimal src, Type typeOfSrc, JsonSerializationContext context) {
        return new JsonPrimitive(src.stripTrailingZeros().toPlainString());
    }

    @Override
    public BigDecimal deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        if (!json.isJsonPrimitive()) {
            return BigDecimal.ZERO;
        }

        JsonPrimitive primitive = json.getAsJsonPrimitive();
        if (primitive.isString()) {
            return new BigDecimal(primitive.getAsString());
        }

        if (primitive.isNumber()) {
            return primitive.getAsBigDecimal();
        }

        return BigDecimal.ZERO;
    }
}