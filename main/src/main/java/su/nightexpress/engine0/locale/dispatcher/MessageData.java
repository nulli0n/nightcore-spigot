package su.nightexpress.engine0.locale.dispatcher;

import java.util.List;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.title.BukkitTitle;
import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.nightcore.bridge.wrap.NightSound;
import su.nightexpress.nightcore.util.bridge.wrapper.NightComponent;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;
import su.nightexpress.nightcore.util.text.night.NightMessage;

@NullMarked
public record MessageData(@Nullable NightComponent chatMessage,
                          @Nullable NightComponent title,
                          @Nullable NightComponent subtitle,
                          @Nullable NightComponent actionBar,
                          BukkitTitle.@Nullable Times titleTimes,
                          @Nullable NightSound sound) {

    public static MessageData of(LocalizedMessage message, PlaceholderContext placeholders, @Nullable String prefix) {
        List<String> rawChatMessages = message.getChatMessages();
        String rawActionBarMessage = message.getActionBarMessage();
        BukkitTitle rawTitle = message.getTitle();
        BukkitTitle.Times titleTimes = rawTitle == null ? null : rawTitle.getTimes();
        NightSound sound = message.getSound();

        NightComponent chatMessage = null;
        NightComponent title = null;
        NightComponent subtitle = null;
        NightComponent actionBarMessage = null;

        if (rawChatMessages != null) {
            String merged = String.join("\n", rawChatMessages);
            String rawChatMessage = prefix == null || !message.isAllowPrefix() ? merged : prefix + merged;
            chatMessage = NightMessage.parse(placeholders.apply(rawChatMessage));
        }

        if (rawTitle != null) {
            title = NightMessage.parse(placeholders.apply(rawTitle.getTitle()));
            subtitle = NightMessage.parse(placeholders.apply(rawTitle.getSubtitle()));
        }

        if (rawActionBarMessage != null) {
            actionBarMessage = NightMessage.parse(placeholders.apply(rawActionBarMessage));
        }

        return new MessageData(
            chatMessage,
            title,
            subtitle,
            actionBarMessage,
            titleTimes,
            sound
        );
    }
}
