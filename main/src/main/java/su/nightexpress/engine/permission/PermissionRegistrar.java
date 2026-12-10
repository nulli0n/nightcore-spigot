package su.nightexpress.engine.permission;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface PermissionRegistrar {

    boolean register(PermissionNode node);

    void unregister(String node);
}