package su.nightexpress.engine0.ui.inventory.action.codec;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.bukkit.event.inventory.ClickType;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.action.type.CommandsAction;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.util.Enums;

@NullMarked
public final class CommandsActionCodec implements ConfigCodec<CommandsAction<MenuContext>> {

    public static final CommandsActionCodec INSTANCE = new CommandsActionCodec();

    @Override
    public CommandsAction<MenuContext> read(FileConfig config, String path) throws CodecReadException {
        Map<ClickType, List<String>> commandMap = new EnumMap<>(ClickType.class);

        for (String rawClick : config.getSection(path)) {
            ClickType clickType = Enums.get(rawClick, ClickType.class);
            if (clickType == null) continue;

            List<String> commands = config.getStringList(path + "." + rawClick);
            if (!commands.isEmpty()) {
                commandMap.put(clickType, commands);
            }
        }

        return new CommandsAction<>(commandMap);
    }

    @Override
    public void write(FileConfig config, String path, CommandsAction<MenuContext> value) {
        value.commandMap().forEach((clickType, commands) -> {
            config.set(path + "." + clickType.name(), commands);
        });
    }
}
