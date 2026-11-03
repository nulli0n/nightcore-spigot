package su.nightexpress.engine0.ui.inventory.action.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.MenuDataRegistry;
import su.nightexpress.engine0.ui.inventory.action.type.NamedAction;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public final class NamedActionCodec<T extends MenuContext> implements ConfigCodec<NamedAction<? super T>> {

    private final MenuDataRegistry<T> registry;

    public NamedActionCodec(MenuDataRegistry<T> registry) {
        this.registry = registry;
    }

    @Override
    public NamedAction<? super T> read(FileConfig config, String path) throws CodecReadException {
        String actionName = config.getString(path);
        if (actionName == null) {
            throw new CodecReadException("Action name is missing at path: " + path);
        }

        NamedAction<? super T> action = this.registry.getAction(actionName);
        if (action == null) {
            throw new CodecReadException("Action not found for name: " + actionName + " at path: " + path);
        }

        return action;
    }

    @Override
    public void write(FileConfig config, String path, NamedAction<? super T> value) {
        config.set(path, value.name());
    }
}
