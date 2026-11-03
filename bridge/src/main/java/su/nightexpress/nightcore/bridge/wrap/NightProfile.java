package su.nightexpress.nightcore.bridge.wrap;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerTextures;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public interface NightProfile {

    void apply(ItemStack itemStack);

    void apply(SkullMeta meta);

    @Nullable
    UUID getId();


    Optional<UUID> id();

    @Nullable
    String getName();


    Optional<String> name();


    PlayerTextures getTextures();

    void setTextures(@Nullable PlayerTextures textures);

    boolean isComplete();


    CompletableFuture<NightProfile> update();
}
