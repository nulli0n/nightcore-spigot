package su.nightexpress.engine.bukkit.particle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Vibration;
import org.bukkit.block.data.BlockData;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class DefaultParticleSupport implements ParticleSupport {

    private final ParticleParser                  parser;
    private final Set<Class<?>>                   unsupportedDataTypes;
    private final Map<Class<?>, Supplier<Object>> defaultBukkitData;
    private final List<Particle>                  configurable;

    public DefaultParticleSupport(ParticleParser parser,
                                  Iterable<Particle> allParticles,
                                  Set<Class<?>> unsupportedDataTypes,
                                  Map<Class<?>, Supplier<Object>> defaultBukkitData) {
        this.parser = Objects.requireNonNull(parser);
        this.unsupportedDataTypes = Set.copyOf(unsupportedDataTypes);
        this.defaultBukkitData = Map.copyOf(defaultBukkitData);

        List<Particle> allowed = new ArrayList<>();
        for (Particle particle : allParticles) {
            if (this.isConfigurable(particle)) {
                allowed.add(particle);
            }
        }
        this.configurable = List.copyOf(allowed);
    }

    public static DefaultParticleSupport createStandard(ParticleParser parser) {
        Set<Class<?>> unsupported = Set.of(Vibration.class, Particle.Trail.class);

        Map<Class<?>, Supplier<Object>> defaults = Map.of(
            BlockData.class, () -> Material.STONE.createBlockData(),
            ItemStack.class, () -> ItemStack.of(Material.STONE),
            Color.class, () -> Color.WHITE,
            Float.class, () -> 1.0F,
            Integer.class, () -> 0,
            Particle.DustOptions.class, () -> new Particle.DustOptions(Color.RED, 1.0F),
            Particle.DustTransition.class, () -> new Particle.DustTransition(Color.RED, Color.BLUE, 1.0F),
            Particle.Spell.class, () -> new Particle.Spell(Color.WHITE, 1.0F)
        );

        return new DefaultParticleSupport(parser, Arrays.asList(Particle.values()), unsupported, defaults);
    }

    @Override
    public boolean isConfigurable(Particle particle) {
        return !this.unsupportedDataTypes.contains(particle.getDataType());
    }

    @Override
    public List<Particle> configurableParticles() {
        return this.configurable;
    }

    @Override
    public Optional<ParticleSpec> createDefault(Particle particle) {
        if (!this.isConfigurable(particle)) {
            return Optional.empty();
        }
        Class<?> dataType = particle.getDataType();
        if (dataType == Void.class) {
            return Optional.of(this.parser.fromBukkit(particle, null));
        }

        Supplier<Object> supplier = this.defaultBukkitData.get(dataType);
        if (supplier == null) {
            return Optional.empty();
        }
        return Optional.of(this.parser.fromBukkit(particle, supplier.get()));
    }
}