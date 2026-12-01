package su.nightexpress.nightcore.db.statement.template;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.nightcore.db.column.Column;
import su.nightexpress.nightcore.db.statement.ColumnMapping;
import su.nightexpress.nightcore.db.statement.ParameterBinder;
import su.nightexpress.nightcore.db.statement.PropertyAccessor;
import su.nightexpress.nightcore.db.statement.condition.Wheres;
import su.nightexpress.nightcore.db.statement.type.BatchStatement;

@NullMarked
public abstract class UpsertStatement<T> implements BatchStatement<T> {

    protected final List<String>              columns;
    protected final List<ColumnMapping<T, ?>> columnMappings;

    protected UpsertStatement(List<String> columns, List<ColumnMapping<T, ?>> columnMappings) {
        this.columns = columns;
        this.columnMappings = columnMappings;
    }

    @Override
    public void prepare(PreparedStatement statement,
                        @NonNull T entity,
                        @Nullable Wheres<T> where) throws SQLException {
        int paramCount = 1;

        for (ColumnMapping<T, ?> columnMapping : this.columnMappings) {
            columnMapping.apply(statement, paramCount, entity);
            paramCount++;
        }

        if (where != null && !where.isEmpty()) {
            for (PropertyAccessor<T, Object> parameter : where.getParameters()) {
                statement.setObject(paramCount, parameter.access(entity));
                paramCount++;
            }
        }
    }

    public abstract static class AbstractBuilder<B extends AbstractBuilder<B, S, T>, S extends UpsertStatement<T>, T> {

        protected final List<String>              columns;
        protected final List<ColumnMapping<T, ?>> columnMappings;
        protected final List<String>              autoDetectedConflictKeys;

        AbstractBuilder() {
            this.columns = new ArrayList<>();
            this.columnMappings = new ArrayList<>();
            this.autoDetectedConflictKeys = new ArrayList<>();
        }

        public abstract @NonNull S build();

        protected abstract @NonNull B getThis();

        public @NonNull B setInt(Column<?> column, PropertyAccessor<T, Integer> accessor) {
            return this.set(column, accessor, ParameterBinder.INT);
        }

        public @NonNull B setInt(String column, PropertyAccessor<T, Integer> accessor) {
            return this.set(column, accessor, ParameterBinder.INT);
        }


        public @NonNull B setLong(Column<?> column, PropertyAccessor<T, Long> accessor) {
            return this.set(column, accessor, ParameterBinder.LONG);
        }

        public @NonNull B setLong(String column, PropertyAccessor<T, Long> accessor) {
            return this.set(column, accessor, ParameterBinder.LONG);
        }

        public @NonNull B setDouble(Column<?> column, PropertyAccessor<T, Double> accessor) {
            return this.set(column, accessor, ParameterBinder.DOUBLE);
        }

        public @NonNull B setDouble(String column, PropertyAccessor<T, Double> accessor) {
            return this.set(column, accessor, ParameterBinder.DOUBLE);
        }

        public @NonNull B setBigDecimal(Column<?> column, PropertyAccessor<T, BigDecimal> accessor) {
            return this.set(column, accessor, ParameterBinder.BIG_DECIMAL);
        }

        public @NonNull B setBigDecimal(String column, PropertyAccessor<T, BigDecimal> accessor) {
            return this.set(column, accessor, ParameterBinder.BIG_DECIMAL);
        }

        public @NonNull B setFloat(Column<?> column, PropertyAccessor<T, Float> accessor) {
            return this.set(column, accessor, ParameterBinder.FLOAT);
        }

        public @NonNull B setFloat(String column, PropertyAccessor<T, Float> accessor) {
            return this.set(column, accessor, ParameterBinder.FLOAT);
        }

        public @NonNull B setBoolean(Column<?> column, PropertyAccessor<T, Boolean> accessor) {
            return this.set(column, accessor, ParameterBinder.BOOLEAN);
        }

        public @NonNull B setBoolean(String column, PropertyAccessor<T, Boolean> accessor) {
            return this.set(column, accessor, ParameterBinder.BOOLEAN);
        }

        public @NonNull B setString(Column<?> column, PropertyAccessor<T, String> accessor) {
            return this.set(column, accessor, ParameterBinder.STRING);
        }

        public @NonNull B setString(String column, PropertyAccessor<T, String> accessor) {
            return this.set(column, accessor, ParameterBinder.STRING);
        }

        public @NonNull B setUUID(Column<?> column, PropertyAccessor<T, UUID> accessor) {
            return this.set(column, accessor, ParameterBinder.UUID);
        }

        public @NonNull B setUUID(String column, PropertyAccessor<T, UUID> accessor) {
            return this.set(column, accessor, ParameterBinder.UUID);
        }

        public @NonNull B setTimestamp(Column<?> column, PropertyAccessor<T, Timestamp> accessor) {
            return this.set(column, accessor, ParameterBinder.TIMESTAMP);
        }

        public @NonNull B setObject(Column<?> column, PropertyAccessor<T, Object> accessor) {
            return this.set(column, accessor, ParameterBinder.GENERIC);
        }

        public @NonNull B setObject(String column, PropertyAccessor<T, Object> accessor) {
            return this.set(column, accessor, ParameterBinder.GENERIC);
        }

        public @NonNull <R> B set(Column<?> column, PropertyAccessor<T, R> accessor,
                                  ParameterBinder<R> binder) {
            if (column.isPrimaryKey() || column.isUnique()) {
                this.autoDetectedConflictKeys.add(column.getQuotedName());
            }
            return this.set(column.getQuotedName(), accessor, binder);
        }

        private @NonNull <R> B set(String column,
                                   PropertyAccessor<T, R> accessor,
                                   ParameterBinder<R> binder) {
            this.columns.add(column);
            this.columnMappings.add(new ColumnMapping<>(accessor, binder));
            return this.getThis();
        }
    }
}
