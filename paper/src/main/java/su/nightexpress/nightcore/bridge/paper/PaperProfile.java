package su.nightexpress.nightcore.bridge.paper;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerTextures;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import com.destroystokyo.paper.profile.PlayerProfile;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ResolvableProfile;
import su.nightexpress.nightcore.bridge.wrap.NightProfile;

@NullMarked
public class PaperProfile implements NightProfile {

    private final PlayerProfile backend;

    public PaperProfile(PlayerProfile backend) {
        this.backend = backend;
    }

    public PlayerProfile getBackend() {
        return this.backend;
    }

    @Override
    public void apply(ItemStack itemStack) {
        ResolvableProfile profile = ResolvableProfile.resolvableProfile(this.backend);
        itemStack.setData(DataComponentTypes.PROFILE, profile);
    }

    @Override
    public void apply(SkullMeta meta) {
        meta.setPlayerProfile(this.backend);
    }

    @Override
    @Nullable
    public UUID getId() {
        return this.backend.getId();
    }

    @Override
    public Optional<UUID> id() {
        return Optional.ofNullable(this.getId());
    }

    @Override
    @Nullable
    public String getName() {
        return this.backend.getName();
    }

    @Override
    public Optional<String> name() {
        return Optional.ofNullable(this.getName());
    }

    @Override
    public PlayerTextures getTextures() {
        return this.backend.getTextures();
    }

    @Override
    public void setTextures(@Nullable PlayerTextures textures) {
        this.backend.setTextures(textures);
    }

    @Override
    public boolean isComplete() {
        return this.backend.isComplete();
    }

    @Override
    public CompletableFuture<NightProfile> update() {
        return this.backend.update().thenApplyAsync(PaperProfile::new);
    }

    @Override
    public String toString() {
        return "PaperProfile{" +
            "backend=" + backend +
            '}';
    }
}
