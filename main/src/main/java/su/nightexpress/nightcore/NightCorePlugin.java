package su.nightexpress.nightcore;

import java.nio.file.Path;
import java.util.function.Consumer;
import java.util.logging.Level;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.scheduler.BukkitTask;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.nightcore.bridge.chat.UniversalChatEventHandler;
import su.nightexpress.nightcore.bridge.permission.PermissionNamespace;
import su.nightexpress.nightcore.bridge.scheduler.AdaptedScheduler;
import su.nightexpress.nightcore.command.CommandManager;
import su.nightexpress.nightcore.command.api.NightPluginCommand;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.config.PluginDetails;
import su.nightexpress.nightcore.language.LangManager;
import su.nightexpress.nightcore.locale.LangContainer;
import su.nightexpress.nightcore.locale.LangElement;
import su.nightexpress.nightcore.ui.dialog.wrap.DialogKey;
import su.nightexpress.nightcore.ui.dialog.wrap.DialogRegistry;
import su.nightexpress.nightcore.ui.inventory.MenuRegistry;
import su.nightexpress.nightcore.util.wrapper.UniTask;

@NullMarked
public interface NightCorePlugin extends Plugin {

    void enable();

    void disable();

    void reload();

    @Deprecated
    NightPluginCommand getBaseCommand();

    @Override
    FileConfig getConfig();

    @Deprecated
    FileConfig getLang();

    PluginDetails getDetails();

    Path dataPath();

    void registerPermissions(PermissionNamespace namespace);

    void extractResources(String jarPath);

    @Deprecated
    void extractResources(String jarParh, String toPath);

    void extractResources(String jarParh, Path destinationPath);

    void injectLang(Class<? extends LangContainer> langClass);

    /**
     * Saves and loads {@link LangElement} objects from the provided {@link LangContainer} object into the lang config
     * file according to selected
     * language during the "enable" plugin's phase if the same can not be achieved through
     * {@link NightPlugin#registerLang(Class)}
     * <br>
     * <b>Note:</b> This can not be used outside of the {@link NightPlugin#enable()} phase.
     * 
     * @param langContainer LangContainer object with some LangElement fields defined.
     * @see NightPlugin#registerLang(Class)
     */
    void injectLang(LangContainer langContainer);


    default String getNameLocalized() {
        return this.getDetails().getName();
    }


    default String getPrefix() {
        return this.getDetails().getPrefix();
    }


    default String[] getCommandAliases() {
        return this.getDetails().getCommandAliases();
    }


    @Deprecated
    default String getLanguage() {
        return this.getDetails().getLanguage();
    }

    default void info(String msg) {
        this.getLogger().info(msg);
    }

    default void warn(String msg) {
        this.getLogger().warning(msg);
    }

    default void error(String msg) {
        this.getLogger().severe(msg);
    }

    default void warn(String msg, Throwable t) {
        this.getLogger().log(Level.WARNING, msg, t);
    }

    default void error(String msg, Throwable t) {
        this.getLogger().log(Level.SEVERE, msg, t);
    }

    default void debug(String msg) {
        this.info("[DEBUG] " + msg);
    }

    void registerListener(Listener listener);

    void addChatHandler(EventPriority priority, UniversalChatEventHandler handler);

    void removeChatHandler(UniversalChatEventHandler handler);

    @Deprecated

    LangManager getLangManager();

    @Deprecated

    CommandManager getCommandManager();


    MenuRegistry getMenuRegistry();

    @Deprecated

    default BukkitScheduler getScheduler() {
        return this.getServer().getScheduler();
    }


    AdaptedScheduler scheduler();


    DialogRegistry dialogRegistry();


    PluginManager getPluginManager();

    <T> void showDialog(Player player, DialogKey<T> key, T data,
                        @Nullable Runnable callback);

    void runTask(Runnable consumer);

    void runTask(Entity entity, Runnable consumer);

    void runTask(Location location, Runnable consumer);

    void runTask(Chunk chunk, Runnable consumer);

    void runTaskAsync(Runnable consumer);

    void runTaskLater(Runnable consumer, long delay);

    void runTaskLaterAsync(Runnable consumer, long delay);

    void runTaskTimer(Runnable consumer, long delay, long interval);

    void runTaskTimerAsync(Runnable consumer, long delay, long interval);

    @Deprecated
    default void runTask(Consumer<BukkitTask> consumer) {
        this.getScheduler().runTask(this, consumer);
    }

    @Deprecated
    default void runTaskAsync(Consumer<BukkitTask> consumer) {
        this.getScheduler().runTaskAsynchronously(this, consumer);
    }

    @Deprecated
    default void runTaskLater(Consumer<BukkitTask> consumer, long delay) {
        this.getScheduler().runTaskLater(this, consumer, delay);
    }

    @Deprecated
    default void runTaskLaterAsync(Consumer<BukkitTask> consumer, long delay) {
        this.getScheduler().runTaskLaterAsynchronously(this, consumer, delay);
    }

    @Deprecated
    default void runTaskTimer(Consumer<BukkitTask> consumer, long delay, long interval) {
        this.getScheduler().runTaskTimer(this, consumer, delay, interval);
    }

    @Deprecated
    default void runTaskTimerAsync(Consumer<BukkitTask> consumer, long delay, long interval) {
        this.getScheduler().runTaskTimerAsynchronously(this, consumer, delay, interval);
    }


    @Deprecated
    default UniTask createTask(Runnable runnable) {
        return new UniTask(this, runnable);
    }


    @Deprecated
    default UniTask createAsyncTask(Runnable runnable) {
        return this.createTask(runnable).setAsync();
    }
}
