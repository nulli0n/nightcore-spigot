package su.nightexpress.nightcore.integration.item.mmoitems;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import net.Indyuce.mmoitems.MMOItems;
import net.Indyuce.mmoitems.api.Type;
import net.Indyuce.mmoitems.api.item.template.MMOItemTemplate;
import su.nightexpress.nightcore.integration.item.AbstractIdentifiableProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.data.ItemIdData;
import su.nightexpress.nightcore.util.Plugins;

@NullMarked
public class MMOItemsItemProvider extends AbstractIdentifiableProvider {

    @Override
    public String getId() {
        return ItemProviderKeys.MMOITEMS;
    }

    @Override
    public boolean isAvailable() {
        return Plugins.isInstalled("MMOItems");
    }

    @Override
    public boolean isProducedBy(ItemStack itemStack) {
        return getItemId(itemStack) != null;
    }

    public @Nullable String getItemId(ItemStack itemStack) {
        String type = MMOItems.getTypeName(itemStack);
        String id = MMOItems.getID(itemStack);
        if (type == null || id == null) return null;

        return type + ":" + id;
    }

    @Override
    public Optional<ItemIdData> extractData(ItemStack itemStack) {
        String itemId = getItemId(itemStack);
        if (itemId != null) {
            return Optional.of(new ItemIdData(itemId, itemStack.getAmount()));
        }
        return Optional.empty();
    }

    @Override
    public Optional<ItemStack> createItemStack(ItemIdData data) {
        String[] split = data.itemId().split(":");

        Type type = Type.get(split[0]);
        if (type == null || split.length < 2) return Optional.empty();

        String id = split[1];

        MMOItemTemplate template = MMOItems.plugin.getTemplates().getTemplate(type, id);
        if (template != null) {
            ItemStack itemStack = template.newBuilder().build().newBuilder().buildSilently();
            itemStack.setAmount(data.amount());
            return Optional.of(itemStack);
        }

        return Optional.empty();
    }

    @Override
    public boolean isValid(ItemIdData data) {
        String[] split = data.itemId().split(":");
        Type type = Type.get(split[0]);
        if (type == null || split.length < 2) return false;

        String id = split[1];
        MMOItemTemplate template = MMOItems.plugin.getTemplates().getTemplate(type, id);
        return template != null;
    }

    @Override
    public boolean matches(ItemStack itemStack, ItemIdData data) {
        String itemId = getItemId(itemStack);
        return itemId != null && itemId.equalsIgnoreCase(data.itemId());
    }
}
