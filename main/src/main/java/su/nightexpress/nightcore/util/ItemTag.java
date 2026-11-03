package su.nightexpress.nightcore.util;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.util.nbt.NbtUtil;

@NullMarked
public class ItemTag implements ItemStackTemplate {

    private final String tag;
    private final int    dataVersion;

    public ItemTag(String tag, int dataVersion) {
        this.tag = tag;
        this.dataVersion = dataVersion;
    }

    @Deprecated(forRemoval = true)
    public static ItemTag read(FileConfig config, String path) {
        return config.getOrSet(path, ItemTag.class, new ItemTag("{}", -1));
    }

    @Deprecated(forRemoval = true)
    public void write(FileConfig config, String path) {
        config.set(path, this);
    }

    public static ItemTag of(ItemStack itemStack) {
        Object compoundTag = NbtUtil.tagFromItemStack(itemStack);

        return new ItemTag(compoundTag.toString(), Version.getCurrent().getDataVersion());
    }

    public static String getTagString(ItemStack itemStack) {
        return of(itemStack).getTag();
    }

    public static String getTagStringEncoded(ItemStack itemStack) {
        return Strings.toBase64(getTagString(itemStack));
    }

    @Nullable
    public ItemStack getItemStack() {
        return NbtUtil.tagToItemStack(this.tag, this.dataVersion);
    }

    @Override
    public @Nullable ItemStack createItem() {
        return this.getItemStack();
    }

    @Deprecated(forRemoval = true)
    public boolean isEmpty() {
        return false;
    }

    public String getTag() {
        return this.tag;
    }

    public int getDataVersion() {
        return this.dataVersion;
    }
}
