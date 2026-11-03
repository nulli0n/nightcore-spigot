package su.nightexpress.engine0.locale.type;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.util.Lists;
import su.nightexpress.nightcore.util.text.night.wrapper.TagWrapper;
import su.nightexpress.nightcore.util.text.night.wrapper.TagWrappers;

@NullMarked
public record LocalizedMenuItem(String name, List<String> lore) {

    public static LocalizedMenuItem of(String name, List<String> lore) {
        return new LocalizedMenuItem(name, lore);
    }

    public static LocalizedMenuItem of(String name, String... lore) {
        return new LocalizedMenuItem(name, List.of(lore));
    }

    public static Builder builder(String name) {
        return new Builder(name);
    }

    public static final class Builder {

        private final List<String> lore;

        private String     name;
        private TagWrapper accentColor;
        private TagWrapper loreColor;

        public Builder(String name) {
            this.name = name;
            this.lore = new ArrayList<>();
            this.accentColor = TagWrappers.COLOR.with("#FFFF55");
            this.loreColor = TagWrappers.GRAY;

            this.name(name); // Apply formatting to the name using the accent color
        }

        public LocalizedMenuItem build() {
            return new LocalizedMenuItem(this.name, this.lore);
        }

        public Builder accentColor(TagWrapper wrapper) {
            this.accentColor = wrapper;
            return this;
        }

        public Builder loreColor(TagWrapper wrapper) {
            this.loreColor = wrapper;
            return this;
        }

        public Builder br() {
            this.lore.add("");
            return this;
        }

        public Builder name(String name) {
            return this.name(name, this.accentColor);
        }

        public Builder name(String name, TagWrapper color) {
            return this.rawName(color.and(TagWrappers.BOLD).wrap(name));
        }

        public Builder rawName(String name) {
            this.name = name;
            return this;
        }

        public Builder appendInfo(String... text) {
            return this.appendInfo(Lists.newList(text));
        }

        public Builder appendInfo(List<String> text) {
            this.lore.addAll(Lists.modify(text, this.loreColor::wrap));
            return this;
        }

        public Builder appendRawInfo(String... text) {
            this.lore.addAll(Lists.newList(text));
            return this;
        }

        public Builder appendCurrent(String type, String value) {
            this.appendInfo(TagWrappers.DARK_GRAY.wrap("» ") + type + ": " + TagWrappers.WHITE.wrap(value));
            return this;
        }

        public Builder appendClick(String clickText) {
            return this.appendClick(clickText, this.accentColor);
        }

        public Builder appendClick(String clickText, TagWrapper color) {
            this.lore.add(color.wrap("→ " + TagWrappers.UNDERLINED.wrap(clickText)));
            return this;
        }
    }
}
