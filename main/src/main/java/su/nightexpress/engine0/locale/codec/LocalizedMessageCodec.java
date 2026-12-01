package su.nightexpress.engine0.locale.codec;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.codec.BukkitTitleCodec;
import su.nightexpress.engine0.bukkit.title.BukkitTitle;
import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.nightcore.bridge.wrap.NightSound;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class LocalizedMessageCodec implements ConfigCodec<LocalizedMessage> {

    public static final LocalizedMessageCodec INSTANCE = new LocalizedMessageCodec();

    private static final int SINGLE_MESSAGE = 1;

    @Override
    public LocalizedMessage read(FileConfig config, String path) throws CodecReadException {
        if (config.isConfigurationSection(path)) {
            boolean enabled = config.getOr(path + ".enabled", ConfigCodecs.BOOLEAN, true);
            boolean allowPrefix = config.getOr(path + ".allow_prefix", ConfigCodecs.BOOLEAN, true);
            NightSound sound = config.get(path + ".sound", ConfigCodecs.NIGHT_SOUND);

            List<String> chatMessages = config.get(path + ".message", ConfigCodecs.STRING_LIST);
            String actionBarMessage = config.get(path + ".action_bar", ConfigCodecs.STRING);
            BukkitTitle title = config.get(path + ".title", BukkitTitleCodec.INSTANCE);

            return LocalizedMessage.builder()
                .setEnabled(enabled)
                .setAllowPrefix(allowPrefix)
                .setChatMessages(chatMessages)
                .setTitle(title)
                .setActionBarMessage(actionBarMessage)
                .setSound(sound)
                .build();
        }
        else {
            List<String> chatMessages;
            String chatMessage = config.get(path, ConfigCodecs.STRING);
            if (chatMessage == null) {
                chatMessages = config.getOrSet(path, ConfigCodecs.STRING_LIST, List.of());
            }
            else {
                chatMessages = List.of(chatMessage);
            }

            return LocalizedMessage.builder().setChatMessages(chatMessages).build();
        }
    }

    @Override
    public void write(FileConfig config, String path, LocalizedMessage value) {
        config.remove(path);

        if (!value.isEnabled()) {
            config.set(path + ".enabled", value.isEnabled());
        }
        if (!value.isAllowPrefix()) {
            config.set(path + ".allow_prefix", value.isAllowPrefix());
        }
        config.set(path + ".sound", ConfigCodecs.NIGHT_SOUND, value.getSound());

        List<String> chatMessages = value.getChatMessages();
        if (chatMessages != null) {
            if (chatMessages.size() == SINGLE_MESSAGE) {
                config.set(path, ConfigCodecs.STRING, chatMessages.getFirst());
            }
            else if (!chatMessages.isEmpty()) {
                config.set(path + ".message", ConfigCodecs.STRING_LIST, chatMessages);
            }
        }

        config.set(path + ".action_bar", value.getActionBarMessage());
        config.set(path + ".title", BukkitTitleCodec.INSTANCE, value.getTitle());
    }
}
