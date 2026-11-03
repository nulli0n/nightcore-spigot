package su.nightexpress.nightcore.core.config;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.locale.LocaleFiles;
import su.nightexpress.engine.locale.LocaleKey;
import su.nightexpress.engine.locale.LocaleNamespace;
import su.nightexpress.engine.locale.factory.LocalizedMenuItems;
import su.nightexpress.engine.locale.type.LocalizedMenuItem;

@NullMarked
public final class EngineLang {

    public static final LocaleNamespace NAMESPACE = new LocaleNamespace("engine");
    public static final LocaleNamespace UI        = new LocaleNamespace("ui").inFile(LocaleFiles.MENUS);

    public static final LocaleKey<LocalizedMenuItem> UI_GENERIC_BUTTON_BACK = UI.register(
        "generic.button.back",
        LocalizedMenuItems.item("Back", builder -> {
            builder.appendInfo("Return to the previous menu.");
            builder.br();
            builder.appendClick("Click to return");
        })
    );

    public static final LocaleKey<LocalizedMenuItem> UI_GENERIC_BUTTON_CLOSE = UI.register(
        "generic.button.close",
        LocalizedMenuItems.item("Close", builder -> {
            builder.appendInfo("Close the current menu.");
            builder.br();
            builder.appendClick("Click to close");
        })
    );

    public static final LocaleKey<LocalizedMenuItem> UI_GENERIC_BUTTON_NEXT_PAGE = UI.register(
        "generic.button.next_page",
        LocalizedMenuItems.item("Next Page", builder -> {
            builder.appendInfo("Go to the next page.");
            builder.br();
            builder.appendClick("Click to navigate");
        })
    );

    public static final LocaleKey<LocalizedMenuItem> UI_GENERIC_BUTTON_PREVIOUS_PAGE = UI.register(
        "generic.button.previous_page",
        LocalizedMenuItems.item("Previous Page", builder -> {
            builder.appendInfo("Go to the previous page.");
            builder.br();
            builder.appendClick("Click to navigate");
        })
    );

    private EngineLang() {
    }
}
