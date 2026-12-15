package su.nightexpress.engine.bukkit.particle.nms;

import com.mojang.brigadier.StringReader;
import com.mojang.serialization.Codec;
import org.bukkit.Bukkit;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

@NullMarked
public record NmsParticleHandles(MethodHandle worldHandle,         // (World) -> Object
                                 MethodHandle playerHandle,        // (Player) -> Object
                                 MethodHandle sendWorldParticles,  // (Object, Object, boolean, boolean, double, double, double, int, double, double, double, double) -> void
                                 MethodHandle sendPlayerParticles, // (Object, Object, Object, boolean, boolean, double, double, double, int, double, double, double, double) -> void
                                 MethodHandle readParticle,        // (StringReader, Object) -> Object
                                 MethodHandle createParticleParam, // (Particle, Object) -> Object
                                 MethodHandle minecraftToBukkit,   // (Object) -> Particle
                                 MethodHandle getParticleType,     // (Object) -> Object
                                 MethodHandle copyCompoundTag,     // (Object) -> Object
                                 MethodHandle removeCompoundKey,   // (Object, String) -> void
                                 MethodHandle isCompoundEmpty,     // (Object) -> boolean
                                 Class<?> compoundTagClass,
                                 Codec<Object> particleCodec) {

    @SuppressWarnings("unchecked")
    public static NmsParticleHandles resolve() {
        try {
            MethodHandles.Lookup lookup = MethodHandles.lookup();
            String cbPkg = Bukkit.getServer().getClass().getPackage().getName();

            Class<?> craftWorld = Class.forName(cbPkg + ".CraftWorld");
            Class<?> craftPlayer = Class.forName(cbPkg + ".entity.CraftPlayer");
            Class<?> craftParticle = Class.forName(cbPkg + ".CraftParticle");

            Class<?> serverLevel = Class.forName("net.minecraft.server.level.ServerLevel");
            Class<?> serverPlayer = Class.forName("net.minecraft.server.level.ServerPlayer");
            Class<?> particleOptions = Class.forName("net.minecraft.core.particles.ParticleOptions");
            Class<?> particleType = Class.forName("net.minecraft.core.particles.ParticleType");
            Class<?> particleTypes = Class.forName("net.minecraft.core.particles.ParticleTypes");
            Class<?> particleArgument = Class.forName("net.minecraft.commands.arguments.ParticleArgument");
            Class<?> holderLookupProvider = Class.forName("net.minecraft.core.HolderLookup$Provider");
            Class<?> compoundTag = Class.forName("net.minecraft.nbt.CompoundTag");

            MethodHandle worldHandle = lookup
                .unreflect(craftWorld.getMethod("getHandle"))
                .asType(MethodType.methodType(Object.class, World.class));

            MethodHandle playerHandle = lookup
                .unreflect(craftPlayer.getMethod("getHandle"))
                .asType(MethodType.methodType(Object.class, Player.class));

            MethodHandle sendWorld = lookup
                .unreflect(serverLevel.getMethod(
                    "sendParticles",
                    particleOptions, boolean.class, boolean.class,
                    double.class, double.class, double.class, int.class,
                    double.class, double.class, double.class, double.class
                ))
                .asType(MethodType.methodType(
                    void.class, Object.class, Object.class, boolean.class, boolean.class,
                    double.class, double.class, double.class, int.class,
                    double.class, double.class, double.class, double.class
                ));

            MethodHandle sendPlayer = lookup
                .unreflect(serverLevel.getMethod(
                    "sendParticles",
                    serverPlayer, particleOptions, boolean.class, boolean.class,
                    double.class, double.class, double.class, int.class,
                    double.class, double.class, double.class, double.class
                ))
                .asType(MethodType.methodType(
                    void.class, Object.class, Object.class, Object.class, boolean.class, boolean.class,
                    double.class, double.class, double.class, int.class,
                    double.class, double.class, double.class, double.class
                ));

            MethodHandle readParticle = lookup
                .unreflect(particleArgument.getMethod("readParticle", StringReader.class, holderLookupProvider))
                .asType(MethodType.methodType(Object.class, StringReader.class, Object.class));

            MethodHandle createParam = lookup
                .unreflect(craftParticle.getMethod("createParticleParam", Particle.class, Object.class))
                .asType(MethodType.methodType(Object.class, Particle.class, Object.class));

            MethodHandle toBukkit = lookup
                .unreflect(craftParticle.getMethod("minecraftToBukkit", particleType))
                .asType(MethodType.methodType(Particle.class, Object.class));

            MethodHandle getType = lookup
                .unreflect(particleOptions.getMethod("getType"))
                .asType(MethodType.methodType(Object.class, Object.class));

            MethodHandle copyTag = lookup
                .unreflect(compoundTag.getMethod("copy"))
                .asType(MethodType.methodType(Object.class, Object.class));

            // unreflect + asType(void) works for both 1.21.4 (void remove) and 1.21.5+ (Tag remove)
            MethodHandle removeKey = lookup
                .unreflect(compoundTag.getMethod("remove", String.class))
                .asType(MethodType.methodType(void.class, Object.class, String.class));

            MethodHandle isEmpty = lookup
                .unreflect(compoundTag.getMethod("isEmpty"))
                .asType(MethodType.methodType(boolean.class, Object.class));

            Codec<Object> codec = (Codec<Object>) particleTypes.getField("CODEC").get(null);

            return new NmsParticleHandles(
                worldHandle, playerHandle, sendWorld, sendPlayer,
                readParticle, createParam, toBukkit, getType,
                copyTag, removeKey, isEmpty, compoundTag, codec
            );
        }
        catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to resolve NMS particle handles", e);
        }
    }
}