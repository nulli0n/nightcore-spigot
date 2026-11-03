package su.nightexpress.engine0.ui.inventory.type;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine0.bukkit.itemstack.composite.CompositeItem;
import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.MenuDataRegistry;
import su.nightexpress.engine0.ui.inventory.config.MenuConfigLoader;
import su.nightexpress.engine0.ui.inventory.config.ParsedMenuData;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.item.ItemType;
import su.nightexpress.engine0.ui.inventory.item.MenuItem;
import su.nightexpress.engine0.ui.inventory.item.PagedItemMapper;
import su.nightexpress.engine0.ui.inventory.item.ParsedMenuItem;
import su.nightexpress.engine0.ui.inventory.item.builder.ButtonItemBuilder;
import su.nightexpress.engine0.ui.inventory.item.builder.CustomItemBuilder;
import su.nightexpress.engine0.ui.inventory.settings.MenuSettings;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.integration.placeholder.PAPI;
import su.nightexpress.nightcore.util.bridge.wrapper.NightComponent;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;
import su.nightexpress.nightcore.util.text.night.NightMessage;

@NullMarked
public abstract class InventoryMenu<T extends MenuContext> implements Menu<T> {

    protected final MenuDataRegistry<T> dataRegistry;

    protected final Map<ItemType, Map<String, MenuItem<T>>> defaultButtons;
    protected final Map<ItemType, Map<String, MenuItem<T>>> parsedButtons;

    protected final MenuSettings defaultSettings;
    protected MenuSettings       settings;

    protected InventoryMenu(MenuSettings settings) {
        this.defaultSettings = settings;
        this.settings = settings;
        this.dataRegistry = new MenuDataRegistry<>();
        this.dataRegistry.registerDefaults();

        this.defaultButtons = new EnumMap<>(ItemType.class);
        this.parsedButtons = new EnumMap<>(ItemType.class);
    }

    @Override
    public void initialize() {
        this.registerActions();
        this.registerConditions();
        this.defineDefaultLayout();
    }

    @Override
    public void loadAndInitialize(Path filePath) {
        this.initialize();

        MenuConfigLoader<T> loader = new MenuConfigLoader<>(this, filePath);
        ParsedMenuData<T> parsedData = loader.load(this::onLoad);

        this.settings = parsedData.settings();
        this.parsedButtons.clear();
        this.parsedButtons.putAll(parsedData.buttons());
    }

    public abstract void registerActions();

    public abstract void registerConditions();

    public abstract void defineDefaultLayout();

    protected String getRawTitle(ViewerContext<T> context) {
        String title = this.settings.resolveTitle();
        Player player = context.getPlayer();

        String replaced = title;
        if (PAPI.isPresent()) {
            replaced = CommonPlaceholders.forPlaceholderAPI(player).apply(title);
        }

        return replaced;
    }

    @Override
    public NightComponent getTitle(ViewerContext<T> context) {
        return NightMessage.parse(this.getRawTitle(context));
    }

    @Override
    public boolean shouldCancelClick(InventoryViewer<T> viewer, InventoryClickEvent event) {
        return true;
    }

    @Override
    public MenuSettings getDefaultSettings() {
        return this.defaultSettings;
    }

    @Override
    public MenuSettings getSettings() {
        return this.settings;
    }

    @Override
    public void setSettings(MenuSettings settings) {
        this.settings = settings;
    }

    protected CustomItemBuilder<T> customBuilder(ItemStackTemplate item) {
        return MenuItem.custom(item);
    }

    protected CustomItemBuilder<T> customBuilder(Material material, Consumer<CompositeItem.Builder> consumer) {
        CompositeItem.Builder builder = CompositeItem.definition(material);
        consumer.accept(builder);
        return MenuItem.custom(builder.build());
    }

    protected ButtonItemBuilder<T> buttonBuilder(ItemStackTemplate item) {
        return MenuItem.button(item);
    }

    protected ButtonItemBuilder<T> buttonBuilder(Material material, Consumer<CompositeItem.Builder> consumer) {
        CompositeItem.Builder builder = CompositeItem.definition(material);
        consumer.accept(builder);
        return MenuItem.button(builder.build());
    }

    public void addDefaultButton(ParsedMenuItem<T> parsedMenuItem) {
        this.addDefaultButton(parsedMenuItem.id(), parsedMenuItem.menuItem());
    }

    public void addDefaultButton(String id, MenuItem<T> menuItem) {
        this.defaultButtons.computeIfAbsent(menuItem.getType(), k -> new LinkedHashMap<>()).put(id, menuItem);
    }

    @Override
    public MenuDataRegistry<T> getDataRegistry() {
        return this.dataRegistry;
    }

    @Override
    public List<MenuItem<T>> getItemsToDisplay() {
        List<MenuItem<T>> itemsToDisplay = new ArrayList<>();
        if (this.parsedButtons.isEmpty()) {
            this.defaultButtons.values().forEach(typeMap -> itemsToDisplay.addAll(typeMap.values()));
        }
        else {
            this.parsedButtons.values().forEach(typeMap -> itemsToDisplay.addAll(typeMap.values()));
        }
        return itemsToDisplay;
    }

    @Override
    public Map<ItemType, Map<String, MenuItem<T>>> getDefaultButtons() {
        return this.defaultButtons;
    }

    @Override
    public Map<ItemType, Map<String, MenuItem<T>>> getParsedButtons() {
        return this.parsedButtons;
    }

    protected <E> List<MenuItem<T>> paginate(ViewerContext<T> viewContext,
                                             Collection<E> elements,
                                             int[] slots,
                                             PagedItemMapper<E, T> mapper) {
        if (slots.length == 0 || elements.isEmpty()) {
            viewContext.setTotalPages(1);
            viewContext.setCurrentPage(1);
            return Collections.emptyList();
        }

        int limit = slots.length;
        int totalPages = Math.max(1, (int) Math.ceil(elements.size() / (double) limit));
        int currentPage = Math.clamp(viewContext.getCurrentPage(), 1, totalPages);

        viewContext.setTotalPages(totalPages);
        viewContext.setCurrentPage(currentPage);

        int skip = (currentPage - 1) * limit;
        List<E> pageElements = elements.stream().skip(skip).limit(limit).toList();

        List<MenuItem<T>> result = new ArrayList<>(pageElements.size());
        int slotIndex = 0;

        for (E element : pageElements) {
            if (slotIndex >= limit) break;

            MenuItem<T> menuItem = mapper.map(element, slots[slotIndex]);
            if (menuItem == null) continue; // Slot is not consumed, no gaps in the inventory will occur

            result.add(menuItem);
            slotIndex++;
        }

        return result;
    }
}
