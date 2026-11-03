package su.nightexpress.engine0.locale.factory;

import java.util.List;

import org.bukkit.Sound;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.title.BukkitTitle;
import su.nightexpress.engine0.locale.LocaleDef;
import su.nightexpress.engine0.locale.codec.LocalizedMessageCodec;
import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.nightcore.util.sound.VanillaSound;

@NullMarked
public final class LocalizedMessages {

    private LocalizedMessages() {
    }

    public static LocaleDef<LocalizedMessage> chat(String... text) {
        LocalizedMessage message = LocalizedMessage.builder().setChatMessages(List.of(text)).build();

        return new LocaleDef<>(message, LocalizedMessageCodec.INSTANCE);
    }

    public static LocaleDef<LocalizedMessage> chatNoPrefix(String... text) {
        LocalizedMessage message = LocalizedMessage.builder()
            .setAllowPrefix(false)
            .setChatMessages(List.of(text))
            .build();

        return new LocaleDef<>(message, LocalizedMessageCodec.INSTANCE);
    }

    public static LocaleDef<LocalizedMessage> chat(Sound sound, String... text) {
        LocalizedMessage message = LocalizedMessage.builder()
            .setSound(VanillaSound.of(sound))
            .setChatMessages(List.of(text))
            .build();

        return new LocaleDef<>(message, LocalizedMessageCodec.INSTANCE);
    }

    public static LocaleDef<LocalizedMessage> actionBar(String text) {
        LocalizedMessage message = LocalizedMessage.builder().setActionBarMessage(text).build();

        return new LocaleDef<>(message, LocalizedMessageCodec.INSTANCE);
    }

    public static LocaleDef<LocalizedMessage> title(String title, String subtitle, int fadeIn, int stay, int fadeOut) {
        LocalizedMessage message = LocalizedMessage.builder()
            .setTitle(new BukkitTitle(title, subtitle, fadeIn, stay, fadeOut))
            .build();

        return new LocaleDef<>(message, LocalizedMessageCodec.INSTANCE);
    }
}
