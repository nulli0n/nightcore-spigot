package su.nightexpress.nightcore.db.column;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import su.nightexpress.nightcore.util.DecimalUtils;

@FunctionalInterface
@NullMarked
public interface ColumnDataReader<R> {

    ColumnDataReader<Boolean>   BOOLEAN   = ResultSet::getBoolean;
    ColumnDataReader<Integer>   INTEGER   = ResultSet::getInt;
    ColumnDataReader<Long>      LONG      = ResultSet::getLong;
    ColumnDataReader<Float>     FLOAT     = ResultSet::getFloat;
    ColumnDataReader<Double>    DOUBLE    = ResultSet::getDouble;
    ColumnDataReader<String>    STRING    = ResultSet::getString;
    ColumnDataReader<Timestamp> TIMESTAMP = ResultSet::getTimestamp;

    ColumnDataReader<BigDecimal> BIG_DECIMAL = (resultSet, column) -> {
        BigDecimal value = resultSet.getBigDecimal(column);
        if (resultSet.wasNull() || value == null) {
            return null;
        }

        return DecimalUtils.normalize(value);
    };

    ColumnDataReader<UUID> UUID = (resultSet, column) -> {
        String raw = resultSet.getString(column);
        if (resultSet.wasNull()) return null;

        try {
            return java.util.UUID.fromString(raw);
        }
        catch (IllegalArgumentException exception) {
            return null;
        }
    };

    static <V> ColumnDataReader<V> jsonObject(Gson gson, Class<V> type) {
        return (resultSet, column) -> {
            String jsonString = resultSet.getString(column);

            if (resultSet.wasNull() || jsonString == null) {
                return null;
            }

            return gson.fromJson(jsonString, type);
        };
    }

    static <K, V> ColumnDataReader<Map<K, V>> jsonMap(Gson gson, Class<K> keyType,
                                                      Class<V> valType) {
        return (resultSet, column) -> {
            String jsonString = resultSet.getString(column);

            if (resultSet.wasNull() || jsonString == null) {
                return null;
            }

            Type mapType = TypeToken.getParameterized(Map.class, keyType, valType).getType();
            return gson.fromJson(jsonString, mapType);
        };
    }

    static <V> ColumnDataReader<List<V>> jsonList(Gson gson, Class<V> valType) {
        return (resultSet, column) -> {
            String jsonString = resultSet.getString(column);

            if (resultSet.wasNull() || jsonString == null) {
                return null;
            }

            Type listType = TypeToken.getParameterized(List.class, valType).getType();
            return gson.fromJson(jsonString, listType);
        };
    }

    static <V> ColumnDataReader<Set<V>> jsonSet(Gson gson, Class<V> valType) {
        return (resultSet, column) -> {
            String jsonString = resultSet.getString(column);

            if (resultSet.wasNull() || jsonString == null) {
                return null;
            }

            Type setType = TypeToken.getParameterized(Set.class, valType).getType();
            return gson.fromJson(jsonString, setType);
        };
    }

    @Nullable
    R readPrimitive(ResultSet resultSet, String column) throws SQLException;

    default Optional<R> read(ResultSet resultSet, String column) throws SQLException {
        R primitive = this.readPrimitive(resultSet, column);
        return primitive == null || resultSet.wasNull() ? Optional.empty() : Optional.of(primitive);
    }
}
