package su.nightexpress.nightcore.integration.item.excellentcrates;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.ExcellentCratesAPI;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.key.CrateKey;
import su.nightexpress.excellentcrates.api.key.KeysAPI;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.integration.item.ItemProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.excellentcrates.codec.ECratesItemContextCodec;
import su.nightexpress.nightcore.util.Plugins;

@NullMarked
public class ExcellentCratesProvider implements ItemProvider<ECratesItemContext> {

    @Override
    public String getId() {
        return ItemProviderKeys.EXCELLENT_CRATES;
    }

    @Override
    public boolean isAvailable() {
        return Plugins.isInstalled("ExcellentCrates");
    }

    @Override
    public boolean canHandle(ItemStack itemStack) {
        ExcellentCratesAPI api = ExcellentCratesAPIService.resolve();
        if (api == null) {
            return false;
        }

        if (api.getCratesAPI().items().getCrateId(itemStack) != null) {
            return true;
        }

        KeysAPI keys = api.getKeysAPI().orElse(null);
        return keys != null && keys.getItemAPI().getKeyIdFromItem(itemStack) != null;
    }

    @Override
    public Optional<ItemStack> createItemStack(ECratesItemContext data) {
        ExcellentCratesAPI api = ExcellentCratesAPIService.resolve();
        if (api == null) {
            return Optional.empty();
        }

        ECratesItemType type = data.type();
        Identifier itemId = data.itemId();

        Optional<ItemStack> itemStack = switch (type) {
            case CRATE -> {
                Crate crate = api.getCratesAPI().registry().get(itemId);
                if (crate == null) {
                    yield Optional.empty();
                }
                yield Optional.of(api.getCratesAPI().items().createTaggedItem(crate));
            }
            case KEY -> {
                KeysAPI keys = api.getKeysAPI().orElse(null);
                if (keys == null) {
                    yield Optional.empty();
                }

                CrateKey key = keys.getRegistry().get(itemId);
                if (key == null) {
                    yield Optional.empty();
                }

                yield keys.getItemAPI().createTaggedItem(key);
            }
        };

        return itemStack.map(stack -> {
            stack.setAmount(data.amount());
            return stack;
        });
    }

    @Override
    public Optional<ECratesItemContext> extractData(ItemStack itemStack) {
        ExcellentCratesAPI api = ExcellentCratesAPIService.resolve();
        if (api == null) {
            return Optional.empty();
        }

        int amount = itemStack.getAmount();

        Identifier crateId = api.getCratesAPI().items().getCrateId(itemStack);
        if (crateId != null) {
            ECratesItemContext context = new ECratesItemContext(ECratesItemType.CRATE, crateId, amount);
            return Optional.of(context);
        }

        KeysAPI keys = api.getKeysAPI().orElse(null);
        if (keys != null) {
            Identifier keyId = keys.getItemAPI().getKeyIdFromItem(itemStack);
            if (keyId != null) {
                ECratesItemContext context = new ECratesItemContext(ECratesItemType.KEY, keyId, amount);
                return Optional.of(context);
            }
        }

        return Optional.empty();
    }

    @Override
    public ConfigCodec<ECratesItemContext> getDataCodec() {
        return ECratesItemContextCodec.INSTANCE;
    }

    @Override
    public Class<ECratesItemContext> getDataType() {
        return ECratesItemContext.class;
    }

    @Override
    public boolean isValid(ECratesItemContext data) {
        ExcellentCratesAPI api = ExcellentCratesAPIService.resolve();
        if (api == null) {
            return false;
        }

        ECratesItemType type = data.type();
        Identifier itemId = data.itemId();

        return switch (type) {
            case CRATE -> api.getCratesAPI().registry().contains(itemId);
            case KEY -> api.getKeysAPI().map(keys -> keys.getRegistry().contains(itemId)).orElse(false);
        };
    }

    @Override
    public boolean matches(ItemStack itemStack, ECratesItemContext data) {
        ECratesItemContext context = this.extractData(itemStack).orElse(null);
        return context != null && context.type() == data.type() && context.itemId().equals(data.itemId());
    }
}
