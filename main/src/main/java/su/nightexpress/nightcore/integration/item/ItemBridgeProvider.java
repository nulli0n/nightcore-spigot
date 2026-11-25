package su.nightexpress.nightcore.integration.item;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.integration.ItemProviderRegistry;
import su.nightexpress.nightcore.integration.item.bukkit.BukkitItemProvider;
import su.nightexpress.nightcore.integration.item.bukkit.VanillaItemDefinitionProvider;
import su.nightexpress.nightcore.integration.item.data.ItemData;
import su.nightexpress.nightcore.util.LowerCase;

@NullMarked
public class ItemBridgeProvider implements ItemProviderRegistry {

    private final Map<String, ItemProvider<?>> providers = new HashMap<>();

    public ItemBridgeProvider() {
        this.register(VanillaItemDefinitionProvider.INSTANCE);
        this.register(BukkitItemProvider.INSTANCE);
    }

    public final void register(ItemProvider<?> provider) {
        this.providers.put(LowerCase.internal(provider.getId()), provider);
    }

    public void unregisterProvider(String id) {
        this.providers.remove(LowerCase.internal(id));
    }

    public void unregisterAllProviders() {
        this.providers.clear();
    }

    @Override
    public Optional<ItemProvider<?>> findById(String id) {
        return Optional.ofNullable(this.getProvider(id));
    }

    public @Nullable ItemProvider<?> getProvider(String id) {
        return this.providers.get(LowerCase.internal(id));
    }

    public Optional<ItemProvider<?>> findProvider(String id) {
        return Optional.ofNullable(this.getProvider(id));
    }

    public Set<ItemProvider<?>> getProviders() {
        return Set.copyOf(this.providers.values());
    }

    public BukkitItemProvider getBukkitProvider() {
        return BukkitItemProvider.INSTANCE;
    }

    public VanillaItemDefinitionProvider getVanillaProvider() {
        return VanillaItemDefinitionProvider.INSTANCE;
    }

    /**
     * @deprecated Use {@link #isSNBT(ItemProvider)} instead.
     */
    @Deprecated
    public boolean isBukkit(ItemProvider<?> provider) {
        return this.isSNBT(provider);
    }

    public boolean isSNBT(ItemProvider<?> provider) {
        return provider.is(ItemProviderKeys.BUKKIT);
    }

    public boolean isPureVanilla(ItemProvider<?> provider) {
        return provider.is(ItemProviderKeys.VANILLA_DEFINITION);
    }

    /**
     * Checks if the provider is a native provider (Bukkit SNBT or Vanilla Definition) rather than a third-party plugin
     * integration (Nexo, MMOItems, etc.).
     */
    public boolean isNative(ItemProvider<?> provider) {
        return this.isSNBT(provider) || this.isPureVanilla(provider);
    }

    /**
     * Checks if the item stack is handled exclusively by native providers (Bukkit SNBT or Vanilla Definition).
     */
    public boolean isNativeOnly(ItemStack itemStack) {
        ItemProvider<?> provider = this.getProvider(itemStack);
        return provider != null && this.isNative(provider);
    }

    @Deprecated
    public boolean isBukkitOnly(ItemStack itemStack) {
        return this.isNativeOnly(itemStack);
    }

    public boolean isMixed(ItemStack itemStack) {
        return this.getProviders().stream()
            .filter(provider -> !this.isNative(provider))
            .filter(provider -> provider.isAvailable() && provider.canHandle(itemStack))
            .count() > 1;
    }

    /**
     * @deprecated Use {@link #isHandledBy(ItemStack, String)} instead.
     */
    @Deprecated
    public boolean isProducedBy(ItemStack itemStack, String providerId) {
        return this.isHandledBy(itemStack, providerId);
    }

    /**
     * @deprecated Use {@link #isHandledBy(ItemStack, ItemProvider)} instead.
     */
    @Deprecated
    public boolean isProducedBy(ItemStack itemStack, ItemProvider<?> provider) {
        return this.isHandledBy(itemStack, provider);
    }

    public boolean isHandledBy(ItemStack itemStack, String providerId) {
        ItemProvider<?> provider = this.getProvider(providerId);
        return provider != null && this.isHandledBy(itemStack, provider);
    }

    public boolean isHandledBy(ItemStack itemStack, ItemProvider<?> provider) {
        return provider.isAvailable() && provider.canHandle(itemStack);
    }

    @Deprecated
    public AdaptedItem adaptOrDummy(ItemStack itemStack) {
        return this.adaptOrThrow(itemStack);
    }

    public AdaptedItem adaptNative(ItemStack itemStack) {
        VanillaItemDefinitionProvider vanillaProvider = this.getVanillaProvider();
        if (vanillaProvider.canHandle(itemStack)) {
            return this.adapt(itemStack, vanillaProvider).orElseThrow();
        }

        return this.adapt(itemStack, this.getBukkitProvider()).orElseThrow();
    }

    public AdaptedItem adapt(ItemStack itemStack) {
        ItemProvider<?> provider = this.getProvider(itemStack);
        return this.adapt(itemStack, provider)
            .orElseThrow(() -> new IllegalArgumentException("Could not adapt item stack: " + itemStack + " using " +
                provider.getId() + " provider"));
    }

    @Deprecated
    /**
     * @deprecated Use {@link #adapt(ItemStack)} instead.
     */
    public AdaptedItem adaptOrThrow(ItemStack itemStack) {
        return this.adapt(itemStack);
    }

    @Deprecated
    /**
     * @deprecated Use {@link #adapt(ItemStack, ItemProvider)} instead.
     */
    public Optional<AdaptedItem> adaptOptional(ItemStack itemStack) {
        return this.adapt(itemStack, this.getProvider(itemStack));
    }

    public <D extends ItemData> Optional<AdaptedItem> adapt(ItemStack itemStack, ItemProvider<D> provider) {
        Optional<D> optData = provider.extractData(itemStack);
        return optData.map(data -> AdaptedItem.of(provider, data));
    }

    @Deprecated
    public Optional<AdaptedItem> read(FileConfig config, String path) {
        return config.getOptional(path, AdaptedItem.class);
    }

    @Deprecated
    public Optional<ItemProvider<?>> findProvider(ItemStack itemStack) {
        return Optional.of(this.getProvider(itemStack));
    }

    public ItemProvider<?> getProvider(ItemStack itemStack) {
        // Loop through custom (non-native) providers 
        for (ItemProvider<?> provider : this.providers.values()) {
            if (this.isNative(provider)) continue;
            if (provider.isAvailable() && provider.canHandle(itemStack)) {
                return provider;
            }
        }

        // If item stack is not handled by any custom provider, check Vanilla/SNBT providers next
        if (this.getVanillaProvider().canHandle(itemStack)) {
            return this.getVanillaProvider();
        }

        return this.getBukkitProvider();
    }

    @Deprecated
    public boolean hasProvider(ItemStack itemStack) {
        return true;
    }
}