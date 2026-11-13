package su.nightexpress.nightcore.bridge.currency;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.UnaryOperator;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.util.number.NumberFormatStrategy;
import su.nightexpress.nightcore.util.number.NumberFormats;

@NullMarked
public interface Currency {

    boolean isDummy();

    UnaryOperator<String> replacePlaceholders();

    double floorIfNeeded(double amount);

    //String formatValue(double amount);

    String format(double amount);

    String applyFormat(String format, double amount);

    default NumberFormatStrategy getFormatStrategy() {
        return NumberFormats.getDefaultStrategy();
    }

    default int getDecimalScale() {
        return this.canHandleDecimals() ? 2 : 0;
    }

    default BigDecimal rounded(BigDecimal value) {
        if (!this.canHandleDecimals()) {
            return value.setScale(0, RoundingMode.FLOOR);
        }
        return value.setScale(this.getDecimalScale(), RoundingMode.FLOOR).stripTrailingZeros();
    }

    default BigDecimal rounded(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return BigDecimal.ZERO;
        }
        return this.rounded(BigDecimal.valueOf(value));
    }

    default String formatValue(BigDecimal value) {
        BigDecimal normalized = this.rounded(value);
        return this.getFormatStrategy().format(normalized);
    }

    default String formatValue(double value) {
        BigDecimal normalized = this.rounded(value);
        return this.getFormatStrategy().format(normalized);
    }

    @Deprecated(forRemoval = true)
    default double getBalance(Player player) {
        return this.queryBalance(player);
    }

    @Deprecated(forRemoval = true)
    default double getBalance(UUID playerId) {
        return this.queryBalance(playerId);
    }

    @Deprecated(forRemoval = true)
    default void give(Player player, double amount) {
        this.give(player.getUniqueId(), amount);
    }

    @Deprecated(forRemoval = true)
    default void give(UUID playerId, double amount) {
        this.depositAsync(playerId, amount);
    }

    @Deprecated(forRemoval = true)
    default void take(Player player, double amount) {
        this.take(player.getUniqueId(), amount);
    }

    @Deprecated(forRemoval = true)
    default void take(UUID playerId, double amount) {
        this.withdrawAsync(playerId, amount);
    }


    default boolean canAfford(Player player, double amount) {
        return this.queryBalance(player) >= amount;
    }

    default boolean canAfford(UUID playerId, double amount) {
        return this.queryBalance(playerId) >= amount;
    }

    default CompletableFuture<Boolean> canAffordAsync(Player player, double amount) {
        return this.queryBalanceAsync(player).thenApply(balance -> balance >= amount);
    }

    default CompletableFuture<Boolean> canAffordAsync(UUID playerId, double amount) {
        return this.queryBalanceAsync(playerId).thenApply(balance -> balance >= amount);
    }


    double queryBalance(Player player);

    double queryBalance(UUID playerId);


    CompletableFuture<Double> queryBalanceAsync(Player player);


    CompletableFuture<Double> queryBalanceAsync(UUID playerId);

    void deposit(Player player, double amount);

    void deposit(UUID playerId, double amount);


    CompletableFuture<Boolean> depositAsync(Player player, double amount);


    CompletableFuture<Boolean> depositAsync(UUID playerId, double amount);

    void withdraw(Player player, double amount);

    void withdraw(UUID playerId, double amount);


    CompletableFuture<Boolean> withdrawAsync(Player player, double amount);


    CompletableFuture<Boolean> withdrawAsync(UUID playerId, double amount);


    boolean canHandleDecimals();

    boolean canHandleOffline();


    String getOriginalId();


    String getInternalId();


    String getName();


    String getFormat();


    ItemStack getIcon(); // TODO NightItem
}
