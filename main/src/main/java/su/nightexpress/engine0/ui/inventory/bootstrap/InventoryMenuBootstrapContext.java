package su.nightexpress.engine0.ui.inventory.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bootstrap.context.NamedBootstrapContext;
import su.nightexpress.engine0.id.Identifier;
import su.nightexpress.engine0.ui.inventory.engine.MenuEngine;
import su.nightexpress.engine0.ui.inventory.engine.MenuRenderer;
import su.nightexpress.engine0.ui.inventory.engine.MenuSessionManager;
import su.nightexpress.engine0.ui.inventory.engine.controller.MenuClickController;
import su.nightexpress.engine0.ui.inventory.engine.controller.MenuRefreshController;
import su.nightexpress.engine0.ui.inventory.registry.MenuRegistry;
import su.nightexpress.engine0.ui.inventory.registry.StandardMenuRegistry;
import su.nightexpress.engine0.ui.inventory.slot.SlotPattern;
import su.nightexpress.engine0.ui.inventory.slot.codec.SlotPatternCodec;
import su.nightexpress.nightcore.NightCorePlugin;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;

@NullMarked
public class InventoryMenuBootstrapContext extends NamedBootstrapContext {

    private static final Identifier ID   = new Identifier("system.ui.inventory");
    private static final String     NAME = "Inventory Menu System";

    public final MenuRegistry menuRegistry;
    public final MenuEngine   menuEngine;

    public InventoryMenuBootstrapContext(NightCorePlugin plugin) {
        super(ID, NAME);

        ConfigCodecs.register(SlotPattern.class, SlotPatternCodec.INSTANCE);

        this.menuRegistry = new StandardMenuRegistry();
        MenuSessionManager sessionManager = new MenuSessionManager();
        MenuRenderer renderer = new MenuRenderer();

        this.menuEngine = new MenuEngine(plugin, this.menuRegistry, sessionManager, renderer);

        this.addComponent(new MenuRefreshController(plugin, sessionManager, renderer));
        this.addComponent(new MenuClickController(plugin, menuEngine, sessionManager));
    }
}
