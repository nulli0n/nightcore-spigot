package su.nightexpress.nightcore.ui.dialog.build;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.LocaleKey;
import su.nightexpress.engine0.locale.type.LocalizedLabel;
import su.nightexpress.nightcore.bridge.dialog.wrap.input.WrappedBooleanDialogInput;
import su.nightexpress.nightcore.bridge.dialog.wrap.input.WrappedNumberRangeDialogInput;
import su.nightexpress.nightcore.bridge.dialog.wrap.input.single.WrappedSingleOptionDialogInput;
import su.nightexpress.nightcore.bridge.dialog.wrap.input.single.WrappedSingleOptionEntry;
import su.nightexpress.nightcore.bridge.dialog.wrap.input.text.WrappedTextDialogInput;
import su.nightexpress.nightcore.core.config.CoreLang;
import su.nightexpress.nightcore.locale.entry.DialogElementLocale;
import su.nightexpress.nightcore.locale.entry.TextLocale;

@NullMarked
public final class DialogInputs {

    private DialogInputs() {
    }

    public static WrappedBooleanDialogInput.Builder bool(String key, TextLocale label) {
        return bool(key, label.text());
    }

    public static WrappedBooleanDialogInput.Builder bool(String key, LocaleKey<LocalizedLabel> label) {
        return bool(key, label.get());
    }

    public static WrappedBooleanDialogInput.Builder bool(String key, LocalizedLabel label) {
        return bool(key, label.get());
    }

    public static WrappedBooleanDialogInput.Builder bool(String key, String label) {
        return new WrappedBooleanDialogInput.Builder(key, label);
    }

    public static WrappedBooleanDialogInput bool(String key, String label, boolean initial,
                                                 String onTrue, String onFalse) {
        return bool(key, label).initial(initial).onTrue(onTrue).onFalse(onFalse).build();
    }

    @Deprecated
    public static WrappedNumberRangeDialogInput.Builder numberRange(String key,
                                                                    DialogElementLocale locale,
                                                                    float start, float end) {
        return new WrappedNumberRangeDialogInput.Builder(key, locale.contents(), start, end).width(locale.width());
    }

    public static WrappedNumberRangeDialogInput.Builder numberRange(String key, TextLocale label, float start,
                                                                    float end) {
        return numberRange(key, label.text(), start, end);
    }

    public static WrappedNumberRangeDialogInput.Builder numberRange(String key, LocaleKey<LocalizedLabel> label,
                                                                    float start,
                                                                    float end) {
        return numberRange(key, label.get(), start, end);
    }

    public static WrappedNumberRangeDialogInput.Builder numberRange(String key, LocalizedLabel label, float start,
                                                                    float end) {
        return numberRange(key, label.get(), start, end);
    }

    public static WrappedNumberRangeDialogInput.Builder numberRange(String key, String label,
                                                                    float start, float end) {
        return new WrappedNumberRangeDialogInput.Builder(key, label, start, end);
    }

    @Deprecated
    public static WrappedSingleOptionDialogInput.Builder singleOption(String key,
                                                                      DialogElementLocale locale,
                                                                      List<WrappedSingleOptionEntry> entries) {
        return new WrappedSingleOptionDialogInput.Builder(key, locale.contents(), entries).width(locale.width());
    }

    public static WrappedSingleOptionDialogInput.Builder singleOption(String key,
                                                                      LocaleKey<LocalizedLabel> label,
                                                                      List<WrappedSingleOptionEntry> entries) {
        return singleOption(key, label.get(), entries);
    }

    public static WrappedSingleOptionDialogInput.Builder singleOption(String key,
                                                                      LocalizedLabel label,
                                                                      List<WrappedSingleOptionEntry> entries) {
        return singleOption(key, label.get(), entries);
    }

    public static WrappedSingleOptionDialogInput.Builder singleOption(String key,
                                                                      TextLocale label,
                                                                      List<WrappedSingleOptionEntry> entries) {
        return singleOption(key, label.text(), entries);
    }

    public static WrappedSingleOptionDialogInput.Builder singleOption(String key,
                                                                      String label,
                                                                      List<WrappedSingleOptionEntry> entries) {
        return new WrappedSingleOptionDialogInput.Builder(key, label, entries);
    }

    public static WrappedSingleOptionDialogInput.Builder boolOption(String key, LocaleKey<LocalizedLabel> localeKey,
                                                                    boolean defaultValue) {
        return boolOption(key, localeKey.get(), defaultValue);
    }

    public static WrappedSingleOptionDialogInput.Builder boolOption(String key, LocalizedLabel label,
                                                                    boolean defaultValue) {
        return boolOption(key, label.get(), defaultValue);
    }

    public static WrappedSingleOptionDialogInput.Builder boolOption(String key, String label, boolean defaultValue) {
        List<WrappedSingleOptionEntry> entries = new ArrayList<>();
        entries.add(new WrappedSingleOptionEntry("true", CoreLang.STATE_YES_NO.get(true), defaultValue));
        entries.add(new WrappedSingleOptionEntry("false", CoreLang.STATE_YES_NO.get(false), !defaultValue));

        return singleOption(key, label, entries);
    }

    @Deprecated
    public static WrappedTextDialogInput.Builder text(String key,
                                                      DialogElementLocale locale) {
        return new WrappedTextDialogInput.Builder(key, locale.contents()).width(locale.width());
    }

    public static WrappedTextDialogInput.Builder text(String key, TextLocale label) {
        return text(key, label.text());
    }

    public static WrappedTextDialogInput.Builder text(String key, LocaleKey<LocalizedLabel> label) {
        return text(key, label.get());
    }

    public static WrappedTextDialogInput.Builder text(String key, LocalizedLabel label) {
        return text(key, label.get());
    }

    public static WrappedTextDialogInput.Builder text(String key, String label) {
        return new WrappedTextDialogInput.Builder(key, label);
    }
}
