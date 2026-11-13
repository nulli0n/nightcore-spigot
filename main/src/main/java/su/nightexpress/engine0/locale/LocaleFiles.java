package su.nightexpress.engine0.locale;

import org.jspecify.annotations.NullMarked;

@NullMarked
public final class LocaleFiles {

    public static final String MESSAGES   = "messages.yml";
    public static final String ITEMS      = "items.yml";
    public static final String ENUMS      = "enums.yml";
    public static final String REGISTRIES = "registries.yml";
    public static final String LABELS     = "labels.yml";
    public static final String UI         = "ui.yml";

    @Deprecated
    /**
     * @deprecated Use {@link #UI} instead.
     */
    public static final String MENUS = UI;

    @Deprecated
    /**
     * @deprecated Use {@link #UI} instead.
     */
    public static final String DIALOGS = UI;

    private LocaleFiles() {
    }
}
