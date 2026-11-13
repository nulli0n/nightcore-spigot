package su.nightexpress.nightcore;

import java.math.RoundingMode;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;

import su.nightexpress.engine0.EngineCodecRegistrar;
import su.nightexpress.engine0.locale.LocaleCodecRegistrar;
import su.nightexpress.engine0.locale.LocaleIOService;
import su.nightexpress.engine0.locale.LocaleRegistry;
import su.nightexpress.nightcore.bridge.chat.UniversalChatEventHandler;
import su.nightexpress.nightcore.bridge.paper.PaperBridge;
import su.nightexpress.nightcore.bridge.spigot.SpigotBridge;
import su.nightexpress.nightcore.chat.ChatManager;
import su.nightexpress.nightcore.commands.ArgumentRegistry;
import su.nightexpress.nightcore.commands.Arguments;
import su.nightexpress.nightcore.commands.command.NightCommand;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.config.PluginDetails;
import su.nightexpress.nightcore.configuration.codec.CodecRegistry;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.core.CoreConfig;
import su.nightexpress.nightcore.core.CoreDatabase;
import su.nightexpress.nightcore.core.CoreManager;
import su.nightexpress.nightcore.core.CorePerms;
import su.nightexpress.nightcore.core.command.CoreCommands;
import su.nightexpress.nightcore.core.config.CoreLang;
import su.nightexpress.nightcore.core.config.EngineLang;
import su.nightexpress.nightcore.core.tag.TagManager;
import su.nightexpress.nightcore.integration.currency.CurrencyManager;
import su.nightexpress.nightcore.language.LangAssets;
import su.nightexpress.nightcore.ui.UIUtils;
import su.nightexpress.nightcore.ui.dialog.DialogWatcher;
import su.nightexpress.nightcore.ui.inventory.MenuRegistry;
import su.nightexpress.nightcore.userdata.UserDataManager;
import su.nightexpress.nightcore.util.ItemTag;
import su.nightexpress.nightcore.util.ItemUtil;
import su.nightexpress.nightcore.util.Lists;
import su.nightexpress.nightcore.util.Plugins;
import su.nightexpress.nightcore.util.TimeUtil;
import su.nightexpress.nightcore.util.Version;
import su.nightexpress.nightcore.util.blocktracker.PlayerBlockTracker;
import su.nightexpress.nightcore.util.bridge.Software;
import su.nightexpress.nightcore.util.number.NumberFormatConfig;
import su.nightexpress.nightcore.util.number.NumberFormats;
import su.nightexpress.nightcore.util.profile.PlayerProfiles;

public class NightCore extends NightPlugin {

    public static final Set<NightPlugin> CHILDRENS = new HashSet<>();

    private static NightCore core;

    private final LocaleRegistry localeRegistry = new LocaleRegistry();

    private final ChatManager chatManager;

    private CoreDatabase    database;
    private UserDataManager userDataManager;

    private TagManager      tagManager;
    private CoreManager     coreManager;
    private MenuRegistry    menuRegistry;
    private DialogWatcher   dialogWatcher;
    private CurrencyManager currencyManager;

    @NonNull
    public static NightCore get() {
        if (core == null) throw new IllegalStateException("NightCore is not initialized!");

        return core;
    }

    public NightCore() {
        this.chatManager = new ChatManager(this);

        if (Version.isSpigot()) {
            Arguments.init(new ArgumentRegistry());
            ConfigCodecs.init(new CodecRegistry());
        }
    }

    @Override
    @NonNull
    protected PluginDetails getDefaultDetails() {
        return PluginDetails.create("nightcore", new String[]{"nightcore", "ncore"})
            .setConfigClass(CoreConfig.class)
            .setPermissionsClass(CorePerms.class);
    }

    @Override
    protected void addRegistries() {
        this.registerLang(CoreLang.class);
    }

    @Override
    protected boolean disableCommandManager() {
        return true;
    }

    @Override
    protected boolean onInit() {
        core = this;

        Version version = Version.detect();
        if (!version.isDropped()) {
            Software.INSTANCE.load(Version.isPaper() ? new PaperBridge() : new SpigotBridge());
            this.info("Server version detected as " + version.getLocalized() + ". Using " + Software.get().getName() +
                ".");

            if (!testNbt()) {
                this.error("Could not initialize NBT Utils.");
                return false;
            }

            Plugins.detectPlugins();
        }

        return true;
    }

    @Override
    protected void onStartup() {
        super.onStartup();
        EngineCodecRegistrar.register();
        LocaleCodecRegistrar.register();

        this.localeRegistry.register(EngineLang.NAMESPACE);

        this.menuRegistry = new MenuRegistry(this);
        this.chatManager.setup();

        this.currencyManager = new CurrencyManager(this);
        this.currencyManager.setup();
    }

    @Override
    public void enable() {
        LangAssets.load(this);
        UIUtils.load(this);
        this.info("Time zone set as " + TimeUtil.getTimeZone().getID());
        this.loadNumberConfig();

        this.database = new CoreDatabase(this);
        this.database.setup();

        this.userDataManager = new UserDataManager(this, this.database);
        this.userDataManager.setup();

        // TODO: Implement proper locale settings and loading mechanism for different languages.
        Path localeDir = this.dataPath().resolve("locale");
        LocaleIOService localeIO = new LocaleIOService(localeDir);
        localeIO.readLocale(localeRegistry, "en_us");

        this.tagManager = new TagManager(this);
        this.tagManager.setup();

        this.coreManager = new CoreManager(this);
        this.coreManager.setup();

        this.menuRegistry.setup();

        this.dialogWatcher = new DialogWatcher(this);
        this.dialogWatcher.setup();

        this.loadCommands();
    }

    // Temporary method to load number formatting configuration from the plugin's config file.
    private void loadNumberConfig() {
        FileConfig config = this.getConfig();
        String pattern = config.getString("number_formatting.pattern", "#,##0.##");
        String decStr = config.getString("number_formatting.decimal_separator", ".");
        String grpStr = config.getString("number_formatting.grouping_separator", ",");

        char decimalSep = decStr.isEmpty() ? '.' : decStr.charAt(0);
        char groupingSep = grpStr.isEmpty() ? ',' : grpStr.charAt(0);

        NumberFormatConfig formatConfig = new NumberFormatConfig(
            pattern,
            decimalSep,
            groupingSep,
            RoundingMode.FLOOR // DecimalFormat uses HALF_EVEN by default
        );

        NumberFormats.configureDefault(formatConfig);

        config.saveChanges();
    }

    @Override
    public void disable() {
        if (this.dialogWatcher != null) this.dialogWatcher.shutdown();
        if (this.menuRegistry != null) this.menuRegistry.shutdown();
        if (this.coreManager != null) this.coreManager.shutdown();
        if (this.tagManager != null) this.tagManager.shutdown();
        if (this.userDataManager != null) this.userDataManager.shutdown();
        if (this.database != null) this.database.shutdown();

        UIUtils.clear();
        LangAssets.shutdown();
    }

    @Override
    protected void onShutdown() {
        super.onShutdown();
        PlayerProfiles.clear();
        PlayerBlockTracker.shutdown();

        this.chatManager.shutdown();
        if (this.currencyManager != null) this.currencyManager.shutdown();

        CHILDRENS.clear();
        core = null;
    }

    private void loadCommands() {
        this.rootCommand = NightCommand.forPlugin(this, builder -> CoreCommands.load(this, builder));
    }

    @NonNull
    public Optional<DialogWatcher> getDialogWatcher() {
        return Optional.ofNullable(this.dialogWatcher);
    }

    @NonNull
    public TagManager getTagManager() {
        return this.tagManager;
    }

    @NonNull
    public CurrencyManager getCurrencyManager() {
        return this.currencyManager;
    }

    private static boolean testNbt() {
        try {
            ItemStack testItem = new ItemStack(Material.DIAMOND_SWORD);
            ItemUtil.editMeta(testItem, meta -> {
                ItemUtil.setCustomName(meta, "Test Item");
                ItemUtil.setLore(meta, Lists.newList("Test Lore 1", "Test Lore 2", "Test Lore 3"));
                ItemUtil.setCustomModelData(meta, 100500);
                meta.addEnchant(Enchantment.FIRE_ASPECT, 10, true);
            });

            ItemTag tag = ItemTag.of(testItem);
            ItemStack parsed = tag.getItemStack();
            return parsed != null && parsed.isSimilar(testItem);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    @Override
    public void addChatHandler(@NonNull EventPriority priority, @NonNull UniversalChatEventHandler handler) {
        this.chatManager.addHandler(priority, handler);
    }

    @Override
    public void removeChatHandler(@NonNull UniversalChatEventHandler handler) {
        this.chatManager.removeHandler(handler);
    }

    @NonNull
    public MenuRegistry getMenuRegistry() {
        return this.menuRegistry;
    }

    @NonNull
    public ChatManager getChatManager() {
        return this.chatManager;
    }

    public @NonNull CoreDatabase getDatabase() {
        return this.database;
    }

    public @NonNull UserDataManager getUserDataManager() {
        return this.userDataManager;
    }
}
