package su.nightexpress.nightcore.util;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Stream;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.geysermc.floodgate.api.FloodgateApi;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.title.BukkitTitle;
import su.nightexpress.nightcore.NightCore;
import su.nightexpress.nightcore.bridge.wrap.NightProfile;
import su.nightexpress.nightcore.integration.permission.PermissionBridge;
import su.nightexpress.nightcore.util.bridge.Software;
import su.nightexpress.nightcore.util.bridge.wrapper.NightComponent;
import su.nightexpress.nightcore.util.profile.CachedProfile;
import su.nightexpress.nightcore.util.profile.PlayerProfiles;
import su.nightexpress.nightcore.util.text.TextRoot;
import su.nightexpress.nightcore.util.text.night.NightMessage;

@NullMarked
public final class Players {

    @Deprecated
    public static final String TEXTURES_HOST = PlayerProfiles.TEXTURES_HOST;

    public static final String PLAYER_COMMAND_PREFIX = "player:";

    private Players() {
    }


    public static Stream<? extends Player> stream() {
        return Bukkit.getServer().getOnlinePlayers().stream();
    }


    public static Set<Player> getOnline() {
        return new HashSet<>(Bukkit.getServer().getOnlinePlayers());
    }


    public static List<String> playerNames() {
        return playerNames(null);
    }


    public static List<String> playerNames(@Nullable Player viewer) {
        return getOnline().stream()
            .filter(player -> viewer == null || viewer.canSee(player))
            .map(Player::getName)
            .sorted(String::compareTo)
            .toList();
    }


    @Deprecated
    public static List<String> realPlayerNames() {
        return realPlayerNames(null);
    }


    @Deprecated
    public static List<String> realPlayerNames(@Nullable Player viewer) {
        return playerNames(viewer, false);
    }


    @Deprecated
    public static List<String> playerNames(@Nullable Player viewer, boolean includeCustom) {
        return playerNames(viewer);
    }

    public static boolean isOnline(UUID playerId) {
        return getPlayer(playerId) != null;
    }


    @Deprecated
    public static Optional<Player> find(String nameOrNick) {
        return Optional.ofNullable(getPlayer(nameOrNick));
    }


    public static Optional<Player> findById(UUID playerId) {
        return Optional.ofNullable(getPlayer(playerId));
    }


    public static Optional<Player> findByName(String playerName) {
        return Optional.ofNullable(getPlayer(playerName));
    }

    @Nullable
    public static Player getPlayer(String name) {
        return Bukkit.getServer().getPlayer(name);
    }

    @Nullable
    public static Player getExactPlayer(String name) {
        return Bukkit.getServer().getPlayerExact(name);
    }

    @Nullable
    public static Player getPlayer(UUID uuid) {
        return Bukkit.getServer().getPlayer(uuid);
    }

    public static boolean isBedrock(Player player) {
        return Plugins.hasFloodgate() && FloodgateApi.getInstance().isFloodgatePlayer(player.getUniqueId());
    }

    @Deprecated
    public static boolean isReal(Player player) {
        return player.isOnline();
    }

    public static void closeDialog(Player player) {
        Software.get().closeDialog(player);
    }


    public static String getDisplayNameSerialized(Player player) {
        return Software.get().getDisplayNameSerialized(player);
    }

    public static void setDisplayName(Player player, @Nullable String name) {
        setDisplayName(player, name == null ? null : NightMessage.parse(name));
    }

    public static void setDisplayName(Player player, @Nullable NightComponent name) {
        Software.get().setDisplayName(player, name);
    }

    @Nullable
    public static String getPlayerListHeaderSerialized(Player player) {
        return Software.get().getPlayerListHeaderSerialized(player);
    }

    @Nullable
    public static String getPlayerListFooterSerialized(Player player) {
        return Software.get().getPlayerListFooterSerialized(player);
    }

    public static void setPlayerListHeaderFooter(
                                                 Player player, @Nullable String header,
                                                 @Nullable String footer) {
        setPlayerListHeaderFooter(
            player,
            header == null ? null : NightMessage.parse(header),
            footer == null ? null : NightMessage.parse(footer));
    }

    public static void setPlayerListHeaderFooter(
                                                 Player player, @Nullable NightComponent header,
                                                 @Nullable NightComponent footer) {
        Software.get().setPlayerListHeaderFooter(player, header, footer);
    }


    public static String getPlayerListNameSerialized(Player player) {
        return Software.get().getPlayerListNameSerialized(player);
    }

    public static void setPlayerListName(Player player, String name) {
        setPlayerListName(player, NightMessage.parse(name));
    }

    public static void setPlayerListName(Player player, NightComponent name) {
        Software.get().setPlayerListName(player, name);
    }

    public static void kick(Player player, String reason) {
        kick(player, NightMessage.parse(reason));
    }

    public static void kick(Player player, NightComponent reason) {
        Software.get().kick(player, reason);
    }

    public static void disallowLogin(
                                     AsyncPlayerPreLoginEvent event,
                                     AsyncPlayerPreLoginEvent.Result result, String message) {
        disallowLogin(event, result, NightMessage.parse(message));
    }

    public static void disallowLogin(
                                     AsyncPlayerPreLoginEvent event,
                                     AsyncPlayerPreLoginEvent.Result result, NightComponent message) {
        Software.get().disallowLogin(event, result, message);
    }


    public static NightProfile getProfile(OfflinePlayer player) {
        return Software.get().getProfile(player);
    }


    @Deprecated
    public static NightProfile createProfile(UUID uuid) {
        return PlayerProfiles.createProfile(uuid).query();
    }


    @Deprecated
    public static NightProfile createProfile(String name) {
        return PlayerProfiles.createProfile(name);
    }


    @Deprecated
    public static NightProfile createProfile(UUID uuid, @Nullable String name) {
        return PlayerProfiles.createProfile(uuid, name).query();
    }

    @Nullable
    @Deprecated
    public static NightProfile createProfileBySkinURL(String urlData) {
        CachedProfile profile = PlayerProfiles.createProfileBySkinURL(urlData);
        return profile == null ? null : profile.query();
    }

    @Nullable
    @Deprecated
    public static String getProfileSkinURL(NightProfile profile) {
        return PlayerProfiles.getProfileSkinURL(profile);
    }


    @Deprecated
    public static String getPermissionGroup(Player player) {
        return getPrimaryGroupOrDefault(player);
    }

    @Nullable
    public static String getPrimaryGroup(Player player) {
        return PermissionBridge.provider()
            .map(provider -> provider.getPrimaryGroup(player))
            .orElse(null);
    }


    public static String getPrimaryGroup(Player player, String fallback) {
        String group = getPrimaryGroup(player);
        return group == null ? fallback : group;
    }


    public static CompletableFuture<String> getPrimaryGroup(UUID playerId) {
        return PermissionBridge.provider()
            .map(provider -> provider.getPrimaryGroup(playerId))
            .orElse(CompletableFuture.completedFuture(null));
    }


    public static String getPrimaryGroupOrDefault(Player player) {
        return getPrimaryGroup(player, Placeholders.DEFAULT);
    }


    @Deprecated
    public static Set<String> getPermissionGroups(Player player) {
        return getInheritanceGroupsOrDefault(player);
    }


    public static Set<String> getInheritanceGroups(Player player) {
        return PermissionBridge.provider()
            .map(provider -> provider.getPermissionGroups(player))
            .orElse(Collections.emptySet());
    }


    public static Set<String> getInheritanceGroups(Player player, Set<String> fallback) {
        Set<String> groups = getInheritanceGroups(player);
        return groups.isEmpty() ? fallback : groups;
    }


    public static CompletableFuture<Set<String>> getInheritanceGroups(UUID playerId) {
        return PermissionBridge.provider()
            .map(provider -> provider.getPermissionGroups(playerId))
            .orElse(CompletableFuture.completedFuture(Collections.emptySet()));
    }


    public static Set<String> getInheritanceGroupsOrDefault(Player player) {
        return getInheritanceGroups(player, Lists.newSet(Placeholders.DEFAULT));
    }


    @Deprecated
    public static String getPrefix(Player player) {
        return getPrefixOrEmpty(player);
    }


    public static String getPrefixOrEmpty(Player player) {
        return getPrefix(player, "");
    }

    @Nullable
    public static String getRawPrefix(Player player) {
        return PermissionBridge.provider()
            .map(provider -> provider.getPrefix(player))
            .orElse(null);
    }


    public static CompletableFuture<String> getRawPrefix(UUID playerId) {
        return PermissionBridge.provider()
            .map(provider -> provider.getPrefix(playerId))
            .orElse(CompletableFuture.completedFuture(null));
    }


    public static String getPrefix(Player player, String fallback) {
        String prefix = getRawPrefix(player);
        return prefix == null ? fallback : prefix;
    }


    @Deprecated
    public static String getSuffix(Player player) {
        return getSuffixOrEmpty(player);
    }


    public static String getSuffixOrEmpty(Player player) {
        return getSuffix(player, "");
    }

    @Nullable
    public static String getRawSuffix(Player player) {
        return PermissionBridge.provider()
            .map(provider -> provider.getSuffix(player))
            .orElse(null);
    }


    public static CompletableFuture<String> getRawSuffix(UUID playerId) {
        return PermissionBridge.provider()
            .map(provider -> provider.getSuffix(playerId))
            .orElse(CompletableFuture.completedFuture(null));
    }


    public static String getSuffix(Player player, String fallback) {
        String suffix = getRawSuffix(player);
        return suffix == null ? fallback : suffix;
    }

    @Deprecated
    public static void sendModernMessage(CommandSender sender, String message) {
        sendMessage(sender, message);
    }

    public static void sendMessage(CommandSender sender, String message) {
        sendMessage(sender, NightMessage.parse(message));
    }

    public static void sendMessage(CommandSender sender, NightComponent component) {
        Software.get().getTextComponentAdapter().send(sender, component);
    }

    @Deprecated
    public static void sendActionBarText(Player player, String message) {
        sendActionBar(player, message);
    }

    @Deprecated
    public static void sendActionBar(Player player, TextRoot message) {
        sendActionBar(player, message.getString());
    }

    public static void sendActionBar(Player player, String message) {
        sendActionBar(player, NightMessage.parse(message));
    }

    public static void sendActionBar(Player player, NightComponent component) {
        Software.get().getTextComponentAdapter().sendActionBar(player, component);
    }

    @Deprecated
    public static void sendTitle(
                                 Player player, String title, String subtitle, int fadeIn,
                                 int stay, int fadeOut) {
        sendTitles(player, title, subtitle, fadeIn, stay, fadeOut);
    }

    public static void sendTitles(
                                  Player player, String title, String subtitle, int fadeIn,
                                  int stay, int fadeOut) {
        sendTitles(player, NightMessage.parse(title), NightMessage.parse(subtitle), fadeIn, stay, fadeOut);
    }

    public static void sendTitles(
                                  Player player, NightComponent title,
                                  NightComponent subtitle, int fadeIn, int stay, int fadeOut) {
        Software.get().sendTitles(player, title, subtitle, fadeIn, stay, fadeOut);
    }

    public static void sendTitle(Player player, NightComponent title, NightComponent subtitle,
                                 BukkitTitle.Times times) {
        sendTitles(player, title, subtitle, times.fadeIn(), times.stay(), times.fadeOut());
    }

    public static void dispatchCommands(Player player, String... commands) {
        for (String command : commands) {
            dispatchCommand0(player, command);
        }
    }

    public static void dispatchCommands(Player player, List<String> commands) {
        for (String command : commands) {
            dispatchCommand0(player, command);
        }
    }

    public static void dispatchCommand(Player player, String command) {
        dispatchCommand0(player, command);
    }

    private static void dispatchCommand0(Player player, String command) {
        CommandSender sender = Bukkit.getConsoleSender();
        boolean usePlayer = false;

        if (command.startsWith(PLAYER_COMMAND_PREFIX)) {
            command = command.substring(PLAYER_COMMAND_PREFIX.length());
            sender = player;
            usePlayer = true;
        }

        command = Placeholders.forPlayerWithPAPI(player).apply(command).trim();

        if (Version.isFolia()) {
            if (usePlayer) {
                CommandSender playerSender = sender;
                String playerCommand = command;
                NightCore.get().runTask(player, () -> Bukkit.dispatchCommand(playerSender, playerCommand));
            }
            else {
                CommandSender consoleSender = sender;
                String consoleCommand = command;
                NightCore.get().runTask(() -> Bukkit.dispatchCommand(consoleSender, consoleCommand));
            }
        }
        else {
            Bukkit.dispatchCommand(sender, command);
        }
    }

    public static boolean hasEmptyInventory(Player player) {
        return Stream.of(player.getInventory().getContents())
            .allMatch(item -> item == null || item.getType().isAir());
    }

    public static boolean hasEmptyContents(Player player) {
        return Stream.of(player.getInventory().getContents())
            .allMatch(item -> item == null || item.getType().isAir());
    }

    public static int countItemSpace(Player player, ItemStack item) {
        int stackSize = item.getType().getMaxStackSize();
        return Stream.of(player.getInventory().getStorageContents())
            .mapToInt(itemHas -> {
                if (itemHas == null || itemHas.getType().isAir()) {
                    return stackSize;
                }
                if (itemHas.isSimilar(item)) {
                    return (stackSize - itemHas.getAmount());
                }
                return 0;
            })
            .sum();
    }

    public static int countItem(Player player, Predicate<ItemStack> predicate) {
        return Stream.of(player.getInventory().getContents())
            .filter(item -> item != null && predicate.test(item))
            .mapToInt(ItemStack::getAmount)
            .sum();
    }

    public static int countItem(Player player, ItemStack item) {
        return countItem(player, item::isSimilar);
    }

    public static int countItem(Player player, Material material) {
        return countItem(player, itemHas -> itemHas.getType() == material);
    }

    public static void takeItem(Player player, ItemStack item) {
        takeItem(player, item, -1);
    }

    public static void takeItem(Player player, ItemStack item, int amount) {
        takeItem(player, itemHas -> itemHas.isSimilar(item), amount);
    }

    public static void takeItem(Player player, Material material) {
        takeItem(player, material, -1);
    }

    public static void takeItem(Player player, Material material, int amount) {
        takeItem(player, itemHas -> itemHas.getType() == material, amount);
    }

    public static void takeItem(Player player, Predicate<ItemStack> predicate) {
        takeItem(player, predicate, -1);
    }

    public static void takeItem(Player player, Predicate<ItemStack> predicate, int amount) {
        int takenAmount = 0;

        Inventory inventory = player.getInventory();
        for (ItemStack itemHas : inventory.getContents()) {
            if (itemHas == null || !predicate.test(itemHas)) continue;

            if (amount < 0) {
                itemHas.setAmount(0);
                continue;
            }

            int hasAmount = itemHas.getAmount();
            if (takenAmount + hasAmount > amount) {
                int diff = (takenAmount + hasAmount) - amount;
                itemHas.setAmount(diff);
                break;
            }

            itemHas.setAmount(0);
            if ((takenAmount += hasAmount) == amount) {
                break;
            }
        }
    }

    public static void addItem(Player player, ItemStack... items) {
        for (ItemStack item : items) {
            addItem(player, item, item.getAmount());
        }
    }

    public static void addItem(Player player, ItemStack itemStack, int amount) {
        if (amount <= 0 || itemStack.getType().isAir()) return;

        ItemStack split = new ItemStack(itemStack);

        int realAmount = Math.min(split.getMaxStackSize(), amount);
        split.setAmount(realAmount);

        ItemStack copy = split.clone();
        World world = player.getWorld();
        if (Version.isFolia()) {
            NightCore.get().runTask(player, () -> player.getInventory()
                .addItem(copy)
                .values()
                .forEach(left -> world.dropItem(player.getLocation(), left)));
        }
        else {
            player.getInventory().addItem(copy).values().forEach(left -> world.dropItem(player.getLocation(), left));
        }

        amount -= realAmount;
        if (amount > 0) addItem(player, itemStack, amount);
    }
}
