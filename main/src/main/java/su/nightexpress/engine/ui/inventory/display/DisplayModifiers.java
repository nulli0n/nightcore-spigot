package su.nightexpress.engine.ui.inventory.display;

import java.util.function.UnaryOperator;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.display.type.NamedDisplayModifier;
import su.nightexpress.nightcore.util.Players;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;

@NullMarked
public final class DisplayModifiers {

    public static final NamedDisplayModifier<MenuContext> VIEWER_SKULL = new NamedDisplayModifier<>(
        "viewer_skull", (context, item) -> {
            item.setPlayerProfile(Players.getProfile(context.getPlayer()));
        });

    public static final DisplayModifier<MenuContext> PLACEHOLDER_API = new NamedDisplayModifier<>(
        "placeholder_api", (context, item) -> {
            UnaryOperator<String> operator = CommonPlaceholders.forPlaceholderAPI(context.getPlayer());
            item.replaceNameWithLore(operator);
        }
    );

    private DisplayModifiers() {
    }
}
