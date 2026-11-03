package su.nightexpress.engine0.locale.type;

import java.util.List;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.title.BukkitTitle;
import su.nightexpress.nightcore.bridge.wrap.NightSound;

@NullMarked
public class LocalizedMessage {

    private final boolean                enabled;
    private final boolean                allowPrefix;
    private final @Nullable NightSound   sound;
    private final @Nullable List<String> chatMessages;
    private final @Nullable BukkitTitle  title;
    private final @Nullable String       actionBarMessage;

    LocalizedMessage(Builder builder) {
        this.enabled = builder.enabled;
        this.allowPrefix = builder.allowPrefix;
        this.sound = builder.sound;
        this.chatMessages = builder.chatMessages;
        this.title = builder.title;
        this.actionBarMessage = builder.actionBarMessage;
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean isAllowPrefix() {
        return allowPrefix;
    }

    public @Nullable NightSound getSound() {
        return sound;
    }

    public @Nullable List<String> getChatMessages() {
        return chatMessages;
    }

    public @Nullable BukkitTitle getTitle() {
        return title;
    }

    public @Nullable String getActionBarMessage() {
        return actionBarMessage;
    }

    public static final class Builder {

        private boolean                enabled     = true;
        private boolean                allowPrefix = true;
        private @Nullable NightSound   sound;
        private @Nullable List<String> chatMessages;
        private @Nullable BukkitTitle  title;
        private @Nullable String       actionBarMessage;

        public Builder setEnabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public Builder setAllowPrefix(boolean allowPrefix) {
            this.allowPrefix = allowPrefix;
            return this;
        }

        public Builder setSound(@Nullable NightSound sound) {
            this.sound = sound;
            return this;
        }

        public Builder setChatMessages(String... chatMessages) {
            this.chatMessages = List.of(chatMessages);
            return this;
        }

        public Builder setChatMessages(@Nullable List<String> chatMessages) {
            this.chatMessages = chatMessages;
            return this;
        }

        public Builder setTitle(@Nullable BukkitTitle title) {
            this.title = title;
            return this;
        }

        public Builder setActionBarMessage(@Nullable String actionBarMessage) {
            this.actionBarMessage = actionBarMessage;
            return this;
        }

        public LocalizedMessage build() {
            return new LocalizedMessage(this);
        }
    }
}
