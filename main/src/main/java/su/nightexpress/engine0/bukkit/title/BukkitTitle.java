package su.nightexpress.engine0.bukkit.title;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class BukkitTitle {

    public static final Times DEFAULT_TIMES = new Times(10, 70, 20);

    private final String title;
    private final String subtitle;
    private final Times  times;

    public BukkitTitle(String title, String subtitle) {
        this(title, subtitle, DEFAULT_TIMES);
    }

    public BukkitTitle(String title, String subtitle, int fadeIn, int stay, int fadeOut) {
        this(title, subtitle, new Times(fadeIn, stay, fadeOut));
    }

    public BukkitTitle(String title, String subtitle, Times times) {
        this.title = title;
        this.subtitle = subtitle;
        this.times = times;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public Times getTimes() {
        return times;
    }

    public record Times(int fadeIn, int stay, int fadeOut) {

    }
}
