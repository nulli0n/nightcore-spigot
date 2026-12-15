package su.nightexpress.engine;

import org.bukkit.Color;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.codec.BukkitColorCodec;
import su.nightexpress.engine.bukkit.codec.BukkitTitleCodec;
import su.nightexpress.engine.bukkit.title.BukkitTitle;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.id.codec.IdentifierCodec;
import su.nightexpress.engine.text.layout.LayoutComponent;
import su.nightexpress.engine.text.layout.LayoutComponentGroup;
import su.nightexpress.engine.text.layout.TextLayout;
import su.nightexpress.engine.text.layout.codec.LayoutComponentCodec;
import su.nightexpress.engine.text.layout.codec.LayoutComponentGroupCodec;
import su.nightexpress.engine.text.layout.codec.TextLayoutCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;

@NullMarked
public final class EngineCodecRegistrar {

    private EngineCodecRegistrar() {
    }

    public static void register() {
        ConfigCodecs.register(Identifier.class, IdentifierCodec.INSTANCE);

        ConfigCodecs.register(TextLayout.class, TextLayoutCodec.INSTANCE);
        ConfigCodecs.register(LayoutComponent.class, LayoutComponentCodec.INSTANCE);
        ConfigCodecs.register(LayoutComponentGroup.class, LayoutComponentGroupCodec.INSTANCE);

        ConfigCodecs.register(Color.class, BukkitColorCodec.INSTANCE);
        ConfigCodecs.register(BukkitTitle.class, BukkitTitleCodec.INSTANCE);
    }
}
