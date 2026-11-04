package su.nightexpress.engine0.ui.inventory.item;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.locale.LocaleKey;
import su.nightexpress.engine0.locale.type.LocalizedMenuItem;
import su.nightexpress.engine0.placeholder.PlaceholderApplier;
import su.nightexpress.nightcore.util.ItemUtil;
import su.nightexpress.nightcore.util.StringUtil;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public final class ItemRenderContext {

    private final ItemStack itemStack;

    // Serialized text buffer (lazy-loaded)
    private @Nullable String displayName;
    private boolean          displayNameLoaded;
    private boolean          displayNameDirty;

    private @Nullable List<String> lore;
    private boolean                loreLoaded;
    private boolean                loreDirty;

    private final List<Consumer<ItemStack>> itemModifiers;
    private final List<PlaceholderContext>  textReplacers;

    public ItemRenderContext(ItemStack itemStack) {
        this.itemStack = itemStack;
        this.itemModifiers = new ArrayList<>();
        this.textReplacers = new ArrayList<>();
    }

    public ItemStack getItemStack() {
        return this.itemStack;
    }

    /**
     * Sets the display name for the item in its raw serialized form.
     * This does not immediately parse it into a Component.
     * The display name will be applied to the item when {@link #complete()} is called.
     */
    public void setDisplayName(@Nullable String rawName) {
        this.displayName = rawName;
        this.displayNameLoaded = true;
        this.displayNameDirty = true;
    }

    public void setLore(@Nullable List<String> rawLore) {
        this.lore = rawLore != null ? new ArrayList<>(rawLore) : rawLore;
        this.loreLoaded = true;
        this.loreDirty = true;
    }

    public @Nullable String getDisplayName() {
        if (!this.displayNameLoaded) {
            this.displayName = ItemUtil.getItemNameSerialized(itemStack);
            this.displayNameLoaded = true;
        }
        return this.displayName;
    }

    public @Nullable List<String> getLore() {
        if (!this.loreLoaded) {
            this.lore = ItemUtil.getLoreSerialized(itemStack);
            this.loreLoaded = true;
        }
        return this.lore;
    }

    public void setLocale(LocaleKey<LocalizedMenuItem> menuItem) {
        this.setLocale(menuItem.get());
    }

    public void setLocale(LocalizedMenuItem menuItem) {
        this.setDisplayName(menuItem.name());
        this.setLore(menuItem.lore());
    }

    public void modifyItem(Consumer<ItemStack> modifier) {
        this.itemModifiers.add(modifier);
    }

    public void addReplacer(PlaceholderApplier applier) {
        this.addReplacer(PlaceholderContext.builder().apply(applier).build());
    }

    public void addReplacer(PlaceholderContext replacer) {
        this.textReplacers.add(replacer);
    }

    public ItemStack complete() {
        if (!this.textReplacers.isEmpty()) {
            this.applyReplacers();
        }

        if (this.displayNameDirty) {
            ItemUtil.setItemName(this.itemStack, this.displayName);
        }

        if (this.loreDirty) {
            ItemUtil.setLore(this.itemStack, this.lore);

        }

        for (Consumer<ItemStack> modifier : this.itemModifiers) {
            modifier.accept(this.itemStack);
        }

        return this.itemStack;
    }

    private void applyReplacers() {
        if (this.textReplacers.isEmpty()) {
            return;
        }

        UnaryOperator<String> combinedReplacer = str -> {
            for (PlaceholderContext ctx : this.textReplacers) {
                str = ctx.apply(str);
            }
            return str;
        };

        String currentName = getDisplayName();
        if (currentName != null) {
            String replacedName = combinedReplacer.apply(currentName);
            if (!replacedName.equals(currentName)) {
                this.displayName = replacedName;
                this.displayNameDirty = true;
            }
        }

        this.replaceLore(combinedReplacer);
    }

    private void replaceLore(UnaryOperator<String> replacer) {
        List<String> currentLore = getLore();
        if (currentLore == null || currentLore.isEmpty()) {
            return;
        }

        List<String> replacedLore = new ArrayList<>(currentLore.size());
        boolean changed = false;
        for (String line : currentLore) {
            String replacedLine = replacer.apply(line);
            if (!replacedLine.equals(line)) {
                changed = true;
            }
            //replacedLore.add(replacedLine);
            if (!line.isEmpty() && replacedLine.isEmpty()) continue; // Skip empty repalcements to keep item lore pretty.

            // Split the replaced line by delimiters and add each part to the replaced lore list
            StringUtil.splitDelimiters(replacedLine, replacedLore::add);
        }

        if (changed) {
            this.lore = replacedLore;
            this.loreDirty = true;
        }
    }
}