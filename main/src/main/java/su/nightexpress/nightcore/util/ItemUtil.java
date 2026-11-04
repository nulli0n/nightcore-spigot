package su.nightexpress.nightcore.util;

import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.profile.PlayerTextures;
import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import su.nightexpress.nightcore.bridge.wrap.NightProfile;
import su.nightexpress.nightcore.util.bridge.Software;
import su.nightexpress.nightcore.util.bridge.wrapper.NightComponent;
import su.nightexpress.nightcore.util.profile.CachedProfile;
import su.nightexpress.nightcore.util.profile.PlayerProfiles;
import su.nightexpress.nightcore.util.text.night.NightMessage;
import su.nightexpress.nightcore.util.text.night.ParserUtils;

@NullMarked
public class ItemUtil {

    public static final String TEXTURES_HOST = "http://textures.minecraft.net/texture/";

    public static void editMeta(ItemStack item, Consumer<ItemMeta> consumer) {
        Software.get().editMeta(item, consumer);
    }

    public static <T extends ItemMeta> void editMeta(ItemStack item, Class<T> clazz,
                                                     Consumer<T> consumer) {
        Software.get().editMeta(item, clazz, consumer);
    }


    public static String getNameSerialized(ItemStack itemStack) {
        ItemMeta meta = itemStack.getItemMeta();
        String metaName = meta == null ? null : getNameSerialized(meta);
        if (metaName != null) return metaName;

        return LangUtil.getSerializedName(itemStack.getType());
    }

    @Nullable
    public static String getDisplayNameSerialized(ItemStack itemStack) {
        ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) return null;

        return getNameSerialized(meta);
    }

    @Nullable
    public static String getNameSerialized(ItemMeta meta) {
        String customName = getCustomNameSerialized(meta);
        if (customName != null) return customName;

        return getItemNameSerialized(meta);
    }


    @Deprecated
    public static String getItemName(ItemStack item) {
        return getNameSerialized(item);
    }

    @Nullable
    @Deprecated
    public static String getItemName(ItemMeta meta) {
        return getNameSerialized(meta);
    }


    @Deprecated
    public static String getSerializedName(ItemStack item) {
        return getNameSerialized(item);
    }

    @Nullable
    @Deprecated
    public static String getSerializedName(ItemMeta meta) {
        return getNameSerialized(meta);
    }

    @Nullable
    @Deprecated
    public static String getSerializedDisplayName(ItemMeta meta) {
        return getCustomNameSerialized(meta);
    }

    @Nullable
    @Deprecated
    public static String getSerializedItemName(ItemMeta meta) {
        return getItemNameSerialized(meta);
    }


    @Deprecated
    public static List<String> getSerializedLore(ItemStack item) {
        return getLoreSerialized(item);
    }


    @Deprecated
    public static List<String> getSerializedLore(ItemMeta meta) {
        return getLoreSerialized(meta);
    }

    @Deprecated
    public static void setDisplayName(ItemMeta meta, String name) {
        setCustomName(meta, name);
    }

    @Nullable
    public static String getCustomNameSerialized(ItemStack itemStack) {
        if (Version.isPaper()) {
            return Software.get().getDisplayName(itemStack);
        }
        ItemMeta meta = itemStack.getItemMeta();
        return meta == null ? null : getCustomNameSerialized(meta);
    }

    @Nullable
    public static String getCustomNameSerialized(ItemMeta meta) {
        return Software.get().getCustomName(meta);
    }

    public static void setCustomName(ItemStack itemStack, String name) {
        if (Version.isPaper()) {
            Software.get().setDisplayName(itemStack, NightMessage.parse(name));
            return;
        }
        editMeta(itemStack, meta -> setCustomName(meta, name));
    }

    public static void setCustomName(ItemMeta meta, String name) {
        Software.get().setCustomName(meta, NightMessage.parse(name));
    }

    public static void setCustomName(ItemMeta meta, @Nullable NightComponent name) {
        Software.get().setCustomName(meta, name);
    }

    @Nullable
    public static String getItemNameSerialized(ItemStack itemStack) {
        if (Version.isPaper()) {
            return Software.get().getItemName(itemStack);
        }
        ItemMeta meta = itemStack.getItemMeta();
        return meta == null ? null : getItemNameSerialized(meta);
    }

    @Nullable
    public static String getItemNameSerialized(ItemMeta meta) {
        return Software.get().getItemName(meta);
    }

    public static void setItemName(ItemStack itemStack, @Nullable String name) {
        if (Version.isPaper()) {
            Software.get().setItemName(itemStack, name == null ? null : NightMessage.parse(name));
            return;
        }
        editMeta(itemStack, meta -> setItemName(meta, name));
    }

    public static void setItemName(ItemMeta meta, @Nullable String name) {
        Software.get().setItemName(meta, name == null ? null : NightMessage.parse(name));
    }


    @Deprecated
    public static List<String> getLore(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        return (meta == null || meta.getLore() == null) ? new ArrayList<>() : meta.getLore();
    }


    public static List<String> getLoreSerialized(ItemStack itemStack) {
        if (Version.isPaper()) {
            List<String> lore = Software.get().getLore(itemStack);
            return lore == null ? new ArrayList<>() : lore;
        }
        ItemMeta meta = itemStack.getItemMeta();
        return meta == null ? new ArrayList<>() : getLoreSerialized(meta);
    }


    public static List<String> getLoreSerialized(ItemMeta meta) {
        List<String> lore = Software.get().getLore(meta);
        return lore == null ? new ArrayList<>() : lore;
    }

    public static void setLore(ItemStack itemStack, @Nullable List<String> lore) {
        if (Version.isPaper()) {
            Software.get().setLore(itemStack, lore == null ? null : lore.stream().map(NightMessage::parse).toList());
            return;
        }
        editMeta(itemStack, meta -> setLore(meta, lore));
    }

    public static void setLore(ItemMeta meta, @Nullable List<String> lore) {
        // It seems that direct '\n' usage is not supported for item meta anymore since ~1.21.7.
        setItemLore(meta, lore == null ? null : Lists.modify(ParserUtils.breakDownLineSplitters(lore),
            NightMessage::parse));
    }

    public static void setItemLore(ItemMeta meta, @Nullable List<NightComponent> lore) {
        Software.get().setLore(meta, lore);
    }

    @Deprecated
    public static void hideAttributes(ItemStack itemStack) {
        Software.get().hideComponents(itemStack);
    }

    public static void hideComponents(ItemStack itemStack) {
        Software.get().hideComponents(itemStack);
    }

    public static void setCustomModelData(ItemStack itemStack, float data) {
        ItemUtil.editMeta(itemStack, meta -> setCustomModelData(meta, data));
    }

    public static void setCustomModelData(ItemMeta meta, float data) {
        CustomModelDataComponent component = meta.getCustomModelDataComponent();
        component.setFloats(Lists.newList(data));
        meta.setCustomModelDataComponent(component);
    }

    @Nullable
    public static Float getCustomModelData(ItemStack itemStack) {
        ItemMeta meta = itemStack.getItemMeta();
        return meta == null ? null : getCustomModelData(meta);
    }

    @Nullable
    public static Float getCustomModelData(ItemMeta meta) {
        List<Float> floats = meta.getCustomModelDataComponent().getFloats();
        return floats.isEmpty() ? null : floats.getFirst();
    }


    @Deprecated
    public static ItemStack createCustomHead(String texture) {
        ItemStack item = new ItemStack(Material.PLAYER_HEAD);
        setSkullTexture(item, texture);
        return item;
    }


    @Deprecated
    public static ItemStack getSkinHead(String texture) {
        return getCustomHead(texture);
    }


    public static ItemStack getCustomHead(String texture) {
        ItemStack item = new ItemStack(Material.PLAYER_HEAD);
        setProfileBySkinURL(item, texture);
        return item;
    }

    @Nullable
    @Deprecated
    public static PlayerProfile createSkinProfile(String urlData) {
        if (urlData.isBlank()) return null;

        String name = urlData.substring(0, 16);

        if (!urlData.startsWith(TEXTURES_HOST)) {
            urlData = TEXTURES_HOST + urlData;
        }

        try {
            UUID uuid = UUID.nameUUIDFromBytes(urlData.getBytes());
            // If no name, then meta#getOwnerProfile will return 'null'.
            PlayerProfile profile = Bukkit.createPlayerProfile(uuid, name);
            URL url = URI.create(urlData).toURL();//new URL(urlData);
            PlayerTextures textures = profile.getTextures();

            textures.setSkin(url);
            profile.setTextures(textures);
            return profile;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static void setHeadSkin(ItemStack item, String urlData) {
        setProfileBySkinURL(item, urlData);
    }

    @Nullable
    @Deprecated
    public static String getHeadSkin(ItemStack item) {
        return getProfileSkinURL(item);
    }

    @Nullable
    public static NightProfile getOwnerProfile(ItemStack itemStack) {
        return Software.get().getOwnerProfile(itemStack);
    }

    @Nullable
    public static String getProfileSkinURL(ItemStack itemStack) {
        NightProfile profile = getOwnerProfile(itemStack);
        if (profile == null) return null;

        return PlayerProfiles.getProfileSkinURL(profile);
    }

    public static void setSkinURL(ItemStack itemStack, String urlData) {
        editMeta(itemStack, SkullMeta.class,
            skullMeta -> PlayerProfiles.createStaticTexturedProfile(urlData).apply(skullMeta));
    }

    public static void setProfileBySkinURL(ItemStack itemStack, String urlData) {
        CachedProfile profile = PlayerProfiles.createProfileBySkinURL(urlData);
        if (profile == null) return;

        editMeta(itemStack, SkullMeta.class, skullMeta -> profile.query().apply(skullMeta));
    }

    @Deprecated
    public static void setSkullTexture(ItemStack item, String value) {
        if (item.getType() != Material.PLAYER_HEAD) return;

        try {
            byte[] decoded = Base64.getDecoder().decode(value);
            String decodedStr = new String(decoded, StandardCharsets.UTF_8);
            JsonElement element = JsonParser.parseString(decodedStr);

            String url = element.getAsJsonObject().getAsJsonObject("textures").getAsJsonObject("SKIN").get("url")
                .getAsString();
            url = url.substring(ItemUtil.TEXTURES_HOST.length());

            setProfileBySkinURL(item, url);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static boolean isTool(ItemStack item) {
        return isAxe(item) || isHoe(item) || isPickaxe(item) || isShovel(item);
    }

    public static boolean isArmor(ItemStack item) {
        return isHelmet(item) || isChestplate(item) || isLeggings(item) || isBoots(item);
    }

    public static boolean isBow(ItemStack item) {
        return item.getType() == Material.BOW || item.getType() == Material.CROSSBOW;
    }

    public static boolean isSword(ItemStack item) {
        return Tag.ITEMS_SWORDS.isTagged(item.getType());
    }

    public static boolean isAxe(ItemStack item) {
        return Tag.ITEMS_AXES.isTagged(item.getType());
    }

    @Deprecated
    public static boolean isTrident(ItemStack item) {
        return item.getType() == Material.TRIDENT;
    }

    public static boolean isPickaxe(ItemStack item) {
        return Tag.ITEMS_PICKAXES.isTagged(item.getType());
    }

    public static boolean isShovel(ItemStack item) {
        return Tag.ITEMS_SHOVELS.isTagged(item.getType());
    }

    public static boolean isHoe(ItemStack item) {
        return Tag.ITEMS_HOES.isTagged(item.getType());
    }

    @Deprecated
    public static boolean isElytra(ItemStack item) {
        return item.getType() == Material.ELYTRA;
    }

    @Deprecated
    public static boolean isFishingRod(ItemStack item) {
        return item.getType() == Material.FISHING_ROD;
    }

    public static boolean isHelmet(ItemStack item) {
        return getEquipmentSlot(item) == EquipmentSlot.HEAD;
    }

    public static boolean isChestplate(ItemStack item) {
        return getEquipmentSlot(item) == EquipmentSlot.CHEST;
    }

    public static boolean isLeggings(ItemStack item) {
        return getEquipmentSlot(item) == EquipmentSlot.LEGS;
    }

    public static boolean isBoots(ItemStack item) {
        return getEquipmentSlot(item) == EquipmentSlot.FEET;
    }


    public static EquipmentSlot getEquipmentSlot(ItemStack item) {
        Material material = item.getType();
        return material.isItem() ? material.getEquipmentSlot() : EquipmentSlot.HAND;
    }

    @Nullable
    @Deprecated
    public static String compress(ItemStack item) {
        return ItemNbt.compress(item);
    }

    @Nullable
    @Deprecated
    public static ItemStack decompress(String compressed) {
        return ItemNbt.decompress(compressed);
    }


    @Deprecated
    public static List<String> compress(ItemStack[] items) {
        return ItemNbt.compress(Arrays.asList(items));
    }


    @Deprecated
    public static List<String> compress(List<ItemStack> items) {
        return new ArrayList<>(items.stream().map(ItemNbt::compress).filter(Objects::nonNull).toList());
    }

    @Deprecated
    public static ItemStack[] decompress(List<String> list) {
        List<ItemStack> items = list.stream().map(ItemNbt::decompress).filter(Objects::nonNull).toList();
        return items.toArray(new ItemStack[list.size()]);
    }
}
