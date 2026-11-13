package su.nightexpress.engine0.ui.inventory.viewer;

import java.util.HashMap;
import java.util.Map;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.item.MenuItem;
import su.nightexpress.nightcore.util.TimeUtil;

@NullMarked
public class ViewerContext<T extends MenuContext> {

    protected final Player  player;
    protected final Menu<T> menu;
    protected T             menuContext;

    private final Map<Integer, MenuItem<T>> currentDisplay;

    private int  currentPage;
    private int  totalPages;
    private long nextClickIn;

    private boolean closeRequested;

    private boolean refreshRequired;
    private long    refreshTicksLeft;

    public ViewerContext(Player player, Menu<T> menu, T menuContext) {
        this.player = player;
        this.menu = menu;
        this.menuContext = menuContext;

        this.currentPage = 1;
        this.totalPages = 1;
        this.nextClickIn = 0L;
        this.refreshTicksLeft = 0L;

        this.currentDisplay = new HashMap<>();
    }

    public boolean tickRefresh() {
        if (this.refreshTicksLeft <= 0) return false;

        this.refreshTicksLeft--;
        if (this.refreshTicksLeft == 0) {
            this.refreshTicksLeft = this.menu.getSettings().refreshInterval();
            return true;
        }
        return false;
    }

    public boolean canNavigateForward() {
        return this.totalPages > 1 && this.currentPage < this.totalPages;
    }

    public boolean canNavigateBackward() {
        return this.totalPages > 1 && this.currentPage > 1;
    }

    public Player getPlayer() {
        return this.player;
    }

    public Menu<T> getMenu() {
        return this.menu;
    }

    public T getMenuContext() {
        return this.menuContext;
    }

    public void setMenuContext(T menuContext) {
        this.menuContext = menuContext;
    }

    public void clearDisplay() {
        this.currentDisplay.clear();
    }

    public void addToDisplay(int slot, MenuItem<T> menuItem) {
        this.currentDisplay.put(slot, menuItem);
    }

    @Nullable
    public MenuItem<T> getResolvedItem(int slot) {
        return this.currentDisplay.get(slot);
    }

    public Map<Integer, MenuItem<T>> getCurrentDisplay() {
        return this.currentDisplay;
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = Math.max(1, currentPage);
    }

    public int getTotalPages() {
        return this.totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = Math.max(1, totalPages);
    }

    public long getNextClickIn() {
        return this.nextClickIn;
    }

    public void setNextClickIn(long nextClickIn) {
        this.nextClickIn = nextClickIn;
    }

    public boolean canClickAgain() {
        return TimeUtil.isPassed(this.nextClickIn);
    }

    public void clearClickCooldown() {
        this.setNextClickIn(0L);
    }

    public boolean isCloseRequested() {
        return this.closeRequested;
    }

    public void setCloseRequested(boolean closeRequested) {
        this.closeRequested = closeRequested;
    }

    public boolean isRefreshRequired() {
        return this.refreshRequired;
    }

    public void setRefreshRequired(boolean refreshRequired) {
        this.refreshRequired = refreshRequired;
    }
}