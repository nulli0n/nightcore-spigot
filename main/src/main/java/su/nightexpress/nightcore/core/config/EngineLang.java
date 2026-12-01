package su.nightexpress.nightcore.core.config;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.LocaleFiles;
import su.nightexpress.engine0.locale.LocaleKey;
import su.nightexpress.engine0.locale.LocaleNamespace;
import su.nightexpress.engine0.locale.factory.LocalizedMenuItems;
import su.nightexpress.engine0.locale.factory.LocalizedMessages;
import su.nightexpress.engine0.locale.type.LocalizedMenuItem;
import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;
import su.nightexpress.nightcore.util.text.night.wrapper.TagWrappers;

@NullMarked
public final class EngineLang {

    public static final LocaleNamespace NAMESPACE = new LocaleNamespace("");

    public static final LocaleNamespace MESSAGES = NAMESPACE.sub("messages").inFile(LocaleFiles.MESSAGES);
    public static final LocaleNamespace UI       = NAMESPACE.sub("ui").inFile(LocaleFiles.UI);

    public static final LocaleKey<LocalizedMessage> MESSAGE_UI_DIALOG_NOT_FOUND = MESSAGES.register(
        "ui.dialog.not_found", LocalizedMessages.chat(
            "Dialog " + TagWrappers.RED.wrap(CommonPlaceholders.GENERIC_VALUE) + " not found."
        )
    );

    public static final LocaleKey<LocalizedMessage> MESSAGE_UI_NO_CURRENT_MENU = MESSAGES.register(
        "ui.menu.no_current", LocalizedMessages.chat(
            "No menu opened."
        )
    );

    public static final LocaleKey<LocalizedMessage> MESSAGE_UI_MENU_NOT_FOUND = MESSAGES.register(
        "ui.menu.not_found", LocalizedMessages.chat(
            "Menu " + TagWrappers.RED.wrap(CommonPlaceholders.GENERIC_VALUE) + " not found."
        )
    );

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
