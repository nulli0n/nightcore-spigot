package su.nightexpress.engine.bukkit.nms;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import org.bukkit.Bukkit;
import org.jspecify.annotations.NullMarked;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Objects;

@NullMarked
public final class NmsNbtContext {

    private final Object             registryAccess;
    private final DynamicOps<Object> nbtOps;
    private final DynamicOps<Object> registryNbtOps;

    private NmsNbtContext(Object registryAccess,
                          DynamicOps<Object> nbtOps,
                          DynamicOps<Object> registryNbtOps) {
        this.registryAccess = Objects.requireNonNull(registryAccess);
        this.nbtOps = Objects.requireNonNull(nbtOps);
        this.registryNbtOps = Objects.requireNonNull(registryNbtOps);
    }

    @SuppressWarnings("unchecked")
    public static NmsNbtContext create() {
        try {
            MethodHandles.Lookup lookup = MethodHandles.lookup();
            String cbPkg = Bukkit.getServer().getClass().getPackage().getName();

            Class<?> craftRegistry = Class.forName(cbPkg + ".CraftRegistry");
            Class<?> nmsNbtOps = Class.forName("net.minecraft.nbt.NbtOps");
            Class<?> holderLookupProvider = Class.forName("net.minecraft.core.HolderLookup$Provider");

            MethodHandle getRegistry = lookup
                .unreflect(craftRegistry.getMethod("getMinecraftRegistry"))
                .asType(MethodType.methodType(Object.class));

            Object registryAccess = getRegistry.invokeExact();
            DynamicOps<Object> nbtOps = (DynamicOps<Object>) nmsNbtOps.getField("INSTANCE").get(null);

            MethodHandle createContext = lookup
                .unreflect(holderLookupProvider.getMethod("createSerializationContext", DynamicOps.class))
                .asType(MethodType.methodType(DynamicOps.class, Object.class, DynamicOps.class));

            DynamicOps<Object> registryNbtOps = (DynamicOps<Object>) createContext.invokeExact(registryAccess, nbtOps);
            return new NmsNbtContext(registryAccess, nbtOps, registryNbtOps);
        }
        catch (Error err) {
            throw err;
        }
        catch (Throwable t) {
            throw new IllegalStateException("Failed to initialize NmsNbtContext", t);
        }
    }

    public Object registryAccess() {
        return this.registryAccess;
    }

    public DynamicOps<Object> nbtOps() {
        return this.nbtOps;
    }

    public DynamicOps<Object> registryNbtOps() {
        return this.registryNbtOps;
    }

    public <T> T convertTag(DynamicOps<T> targetOps, Object nbtTag) {
        return this.nbtOps.convertTo(targetOps, nbtTag);
    }

    @SuppressWarnings("unchecked")
    public <T> DataResult<Object> encode(Codec<T> codec, Object nmsValue) {
        return codec.encodeStart(this.registryNbtOps, (T) nmsValue);
    }

    public <T> DataResult<T> decode(Codec<T> codec, Object nbtTag) {
        return codec.parse(this.registryNbtOps, nbtTag);
    }
}