package su.nightexpress.engine0.ui.inventory.display;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.display.type.NamedDisplayModifier;
import su.nightexpress.nightcore.util.Players;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;

@NullMarked
public final class DisplayModifiers {

    public static final NamedDisplayModifier<MenuContext> VIEWER_SKULL = new NamedDisplayModifier<>(
        "viewer_skull", (context, renderContext) -> {
            ItemStack itemStack = renderContext.getItemStack();
            if (itemStack.getType() == Material.PLAYER_HEAD) {
                Players.getProfile(context.getPlayer()).apply(itemStack);
            }
        });

    public static final DisplayModifier<MenuContext> PLACEHOLDER_API = new NamedDisplayModifier<>(
        "placeholder_api", (context, renderContext) -> {
            renderContext.addReplacer(builder -> {
                builder.andThen(CommonPlaceholders.forPlaceholderAPI(context.getPlayer()));
            });
        }
    );

    private DisplayModifiers() {
    }
}
