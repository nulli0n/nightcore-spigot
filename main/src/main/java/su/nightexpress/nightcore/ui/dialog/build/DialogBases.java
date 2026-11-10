package su.nightexpress.nightcore.ui.dialog.build;

import java.util.List;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.locale.LocaleKey;
import su.nightexpress.engine0.locale.type.LocalizedLabel;
import su.nightexpress.nightcore.bridge.dialog.wrap.base.WrappedDialogAfterAction;
import su.nightexpress.nightcore.bridge.dialog.wrap.base.WrappedDialogBase;
import su.nightexpress.nightcore.bridge.dialog.wrap.body.WrappedDialogBody;
import su.nightexpress.nightcore.bridge.dialog.wrap.input.WrappedDialogInput;
import su.nightexpress.nightcore.locale.entry.TextLocale;

@NullMarked
public final class DialogBases {

    private DialogBases() {
    }

    public static WrappedDialogBase create(TextLocale title, @Nullable TextLocale externalTitle,
                                           boolean canCloseWithEscape, boolean pause,
                                           WrappedDialogAfterAction afterAction, List<WrappedDialogBody> body,
                                           List<WrappedDialogInput> inputs) {
        return create(title.text(), externalTitle == null ? null : externalTitle.text(), canCloseWithEscape, pause,
            afterAction, body, inputs);
    }

    /*
    public static WrappedDialogBase create( String title,
                                           @Nullable String externalTitle,
                                           boolean canCloseWithEscape,
                                           boolean pause,
                                            WrappedDialogAfterAction afterAction,
                                            List<WrappedDialogBody> body,
                                            List<WrappedDialogInput> inputs) {
        return create(NightMessage.parse(title), externalTitle == null ? null : NightMessage.parse(externalTitle), canCloseWithEscape, pause, afterAction, body, inputs);
    }*/


    public static WrappedDialogBase create(String title, @Nullable String externalTitle, boolean canCloseWithEscape,
                                           boolean pause, WrappedDialogAfterAction afterAction,
                                           List<WrappedDialogBody> body, List<WrappedDialogInput> inputs) {
        return builder(title).externalTitle(externalTitle).canCloseWithEscape(canCloseWithEscape).pause(pause)
            .afterAction(afterAction).body(body).inputs(inputs).build();
    }

    public static WrappedDialogBase.Builder builder(TextLocale title) {
        return builder(title.text());
    }

    public static WrappedDialogBase.Builder builder(LocaleKey<LocalizedLabel> key) {
        return builder(key.get());
    }

    public static WrappedDialogBase.Builder builder(LocalizedLabel label) {
        return builder(label.get());
    }

    /*
    public static WrappedDialogBase.Builder builder( String title) {
        return builder(NightMessage.parse(title));
    }*/

    public static WrappedDialogBase.Builder builder(String title) {
        return new WrappedDialogBase.Builder(title);
    }
}
