package su.nightexpress.engine0.ui.inventory.config;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.bukkit.Material;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine0.bukkit.itemstack.composite.CompositeItem;
import su.nightexpress.engine0.ui.inventory.MenuDataRegistry;
import su.nightexpress.engine0.ui.inventory.Named;
import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.action.type.CompositeAction;
import su.nightexpress.engine0.ui.inventory.action.type.KeyedAction;
import su.nightexpress.engine0.ui.inventory.condition.ItemCondition;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine0.ui.inventory.display.type.CompositeDisplayModifier;
import su.nightexpress.engine0.ui.inventory.item.ItemType;
import su.nightexpress.engine0.ui.inventory.item.MenuItem;
import su.nightexpress.engine0.ui.inventory.settings.MenuSettings;
import su.nightexpress.engine0.ui.inventory.settings.StandardMenuSettings;
import su.nightexpress.engine0.ui.inventory.type.InventoryMenu;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.util.LowerCase;

@NullMarked
public class MenuConfigLoader<T extends MenuContext> {

    private static final String SECTION_BUTTONS = "Buttons";
    private static final String SECTION_CUSTOM  = "Custom";

    private static final Logger LOGGER = LoggerFactory.getLogger(MenuConfigLoader.class);

    private final Path                filePath;
    private final InventoryMenu<T>    menu;
    private final MenuDataRegistry<T> dataRegistry;

    public MenuConfigLoader(InventoryMenu<T> menu, Path filePath) {
        this.menu = menu;
        this.dataRegistry = menu.getDataRegistry();
        this.filePath = filePath;
    }

    public ParsedMenuData<T> load(Consumer<FileConfig> consumer) {
        FileConfig config = FileConfig.load(this.filePath);

        MenuSettings defaultSettings = this.menu.getDefaultSettings();
        StandardMenuSettings settings = StandardMenuSettings.load(config, defaultSettings);

        consumer.accept(config);

        Map<ItemType, Map<String, MenuItem<T>>> loadedItems = new EnumMap<>(ItemType.class);
        loadedItems.put(ItemType.BUTTON, this.loadButtons(config, SECTION_BUTTONS, ItemType.BUTTON));
        loadedItems.put(ItemType.CUSTOM, this.loadButtons(config, SECTION_CUSTOM, ItemType.CUSTOM));

        config.saveChanges();

        return new ParsedMenuData<>(settings, loadedItems);
    }

    private Map<String, MenuItem<T>> loadButtons(FileConfig config, String sectionPath, ItemType type) {
        Map<String, MenuItem<T>> defaults = this.menu.getDefaultButtons()
            .getOrDefault(type, Collections.emptyMap());

        boolean emptySection = config.getSection(sectionPath).isEmpty();

        defaults.forEach((id, item) -> {
            if (type == ItemType.BUTTON && !config.contains(sectionPath + "." + id)) {
                this.writeItemDefaults(config, sectionPath + "." + id, item, false);
            }
            else if (type == ItemType.CUSTOM && emptySection) {
                this.writeItemDefaults(config, sectionPath + "." + id, item, true);
            }
        });

        Map<String, MenuItem<T>> result = new LinkedHashMap<>();

        for (String rawId : config.getSection(sectionPath)) {
            String itemId = LowerCase.internal(rawId);

            MenuItem<T> defaultButton = defaults.get(itemId);
            if (defaultButton == null && type == ItemType.BUTTON) {
                LOGGER.warn("Unknown button '{}' at '{}' in '{}'", rawId, sectionPath, this.filePath);
                continue;
            }

            String itemPath = sectionPath + "." + rawId;
            result.put(itemId, this.readItem(config, itemPath, defaultButton));
        }

        return result;
    }

    private MenuItem<T> readItem(FileConfig config, String path, @Nullable MenuItem<T> defaultItem) {
        ItemStackTemplate fallbackIcon = defaultItem == null ? CompositeItem.definition(Material.STONE)
            .build() : defaultItem.getIcon();
        int[] fallbackSlots = defaultItem == null ? new int[0] : defaultItem.getSlots();

        ItemStackTemplate icon = config.getOrSet(path + ".Icon", ItemStackTemplate.class, fallbackIcon);
        int[] slots = config.getOrSet(path + ".Slots", ConfigCodecs.INT_ARRAY, fallbackSlots);

        ItemAction<? super T> extraAction = this.readAction(config, path + ".Actions");
        ItemCondition<? super T> extraCondition = this.readCondition(config, path + ".Condition");
        DisplayModifier<? super T> extraModifier = this.readDisplayModifier(config, path + ".DisplayModifiers");

        if (defaultItem != null && defaultItem.getType() == ItemType.BUTTON) {
            return new MenuItem<T>(
                defaultItem.getType(),
                icon,
                slots,
                ItemAction.combine(defaultItem.getAction(), extraAction),
                ItemCondition.combine(defaultItem.getCondition(), extraCondition),
                DisplayModifier.combine(defaultItem.getDisplayModifier(), extraModifier)
            );
        }
        else {
            return new MenuItem<>(
                ItemType.CUSTOM,
                icon,
                slots,
                extraAction,
                extraCondition,
                extraModifier
            );
        }
    }

    private void writeItemDefaults(FileConfig config, String path, MenuItem<T> item, boolean writeNamedComponents) {
        config.set(path + ".Icon", item.getIcon());
        config.setArray(path + ".Slots", item.getSlots());

        if (!writeNamedComponents) return;

        ItemAction<? super T> action = item.getAction();
        if (action != null) {
            this.writeActions(config, path + ".Actions", action);
        }

        if (item.getCondition() instanceof Named namedCondition) {
            config.set(path + ".Condition", namedCondition.name());
        }

        // TODO: Support for composite modifier
        if (item.getDisplayModifier() instanceof Named namedModifier) {
            config.set(path + ".DisplayModifiers", List.of(namedModifier.name()));
        }
    }

    private void writeActions(FileConfig config, String sectionPath, ItemAction<? super T> action) {
        if (action instanceof CompositeAction<? super T> composite) {
            composite.actions().forEach(sub -> this.writeActions(config, sectionPath, sub));
            return;
        }

        if (action instanceof KeyedAction<? super T> keyedAction) {
            String key = keyedAction.getKey();
            ConfigCodec<? extends KeyedAction<? super T>> codec = this.dataRegistry.getActionCodec(key);
            if (codec == null) {
                LOGGER.warn("Missing action codec for key '{}' in '{}'", key, this.filePath);
                return;
            }

            this.writeActionValue(codec, config, sectionPath + "." + key, keyedAction);
        }
    }

    @SuppressWarnings("unchecked")
    private <A extends KeyedAction<? super T>> void writeActionValue(ConfigCodec<A> codec,
                                                                     FileConfig config,
                                                                     String path,
                                                                     KeyedAction<? super T> action) {
        codec.write(config, path, (A) action);
    }

    @Nullable
    private ItemAction<? super T> readAction(FileConfig config, String path) {
        List<ItemAction<? super T>> actions = new ArrayList<>();
        config.getSection(path).forEach(actionKey -> {
            String normalized = LowerCase.internal(actionKey);
            var codec = this.dataRegistry.getActionCodec(normalized);
            if (codec == null) {
                LOGGER.warn("Unknown item action: '{}'", actionKey);
                return;
            }

            ItemAction<? super T> action = config.get(path + "." + actionKey, codec);
            if (action != null) {
                actions.add(action);
            }
        });

        return new CompositeAction<>(actions);
    }

    @Nullable
    private ItemCondition<? super T> readCondition(FileConfig config, String path) {
        String conditionName = config.getString(path);
        return conditionName == null ? null : this.dataRegistry.getCondition(conditionName);
    }

    @Nullable
    private DisplayModifier<? super T> readDisplayModifier(FileConfig config, String path) {
        List<DisplayModifier<? super T>> modifiers = new ArrayList<>();

        for (String name : config.getStringList(path)) {
            DisplayModifier<? super T> modifier = this.dataRegistry.getDisplayModifier(name);
            if (modifier != null) {
                modifiers.add(modifier);
            }
        }

        return modifiers.isEmpty() ? null : new CompositeDisplayModifier<>(modifiers);
    }
}