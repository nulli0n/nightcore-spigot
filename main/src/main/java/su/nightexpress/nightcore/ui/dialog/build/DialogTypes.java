package su.nightexpress.nightcore.ui.dialog.build;

import java.util.List;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.nightcore.bridge.dialog.wrap.WrappedDialog;
import su.nightexpress.nightcore.bridge.dialog.wrap.button.WrappedActionButton;
import su.nightexpress.nightcore.bridge.dialog.wrap.type.WrappedConfirmationType;
import su.nightexpress.nightcore.bridge.dialog.wrap.type.WrappedDialogListType;
import su.nightexpress.nightcore.bridge.dialog.wrap.type.WrappedMultiActionType;
import su.nightexpress.nightcore.bridge.dialog.wrap.type.WrappedNoticeType;
import su.nightexpress.nightcore.bridge.dialog.wrap.type.WrappedServerLinksType;
import su.nightexpress.nightcore.locale.LangDefaults;
import su.nightexpress.nightcore.util.Lists;
import su.nightexpress.nightcore.util.text.night.wrapper.TagWrappers;

@NullMarked
public final class DialogTypes {

    private DialogTypes() {
    }

    public static WrappedConfirmationType confirmation(WrappedActionButton yesButton, WrappedActionButton noButton) {
        return new WrappedConfirmationType(yesButton, noButton);
    }

    public static WrappedDialogListType dialogList(List<WrappedDialog> dialogs,
                                                   @Nullable WrappedActionButton exitAction, int columns,
                                                   int buttonWidth) {
        return dialogList(dialogs).exitAction(exitAction).columns(columns).buttonWidth(buttonWidth).build();
    }

    public static WrappedDialogListType.Builder dialogList(List<WrappedDialog> dialogs) {
        return new WrappedDialogListType.Builder(dialogs);
    }

    public static WrappedMultiActionType.Builder multiAction(WrappedActionButton... actions) {
        return multiAction(Lists.newList(actions));
    }

    public static WrappedMultiActionType.Builder multiAction(List<WrappedActionButton> actions) {
        return new WrappedMultiActionType.Builder(actions);
    }

    public static WrappedNoticeType notice() {
        return notice(DialogButtons.action(TagWrappers.LANG.apply(LangDefaults.GAME_GUI_OK)).build());
    }

    public static WrappedNoticeType notice(WrappedActionButton action) {
        return new WrappedNoticeType(action);
    }

    public static WrappedServerLinksType serverLinks(int columns, int buttonWidth) {
        return serverLinks(null, columns, buttonWidth);
    }

    public static WrappedServerLinksType serverLinks(@Nullable WrappedActionButton exitAction, int columns,
                                                     int buttonWidth) {
        return new WrappedServerLinksType(exitAction, columns, buttonWidth);
    }
}
