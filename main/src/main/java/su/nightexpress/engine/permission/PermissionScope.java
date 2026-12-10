package su.nightexpress.engine.permission;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;

@NullMarked
public record PermissionScope<S>(Identifier id, Class<S> type) {

    public static <S> PermissionScope<S> of(String id, Class<S> type) {
        return new PermissionScope<>(new Identifier(id), type);
    }
}