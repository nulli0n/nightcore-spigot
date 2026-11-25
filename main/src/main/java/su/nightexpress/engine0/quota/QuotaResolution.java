package su.nightexpress.engine0.quota;

import java.util.HashSet;
import java.util.Set;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.util.LowerCase;
import su.nightexpress.nightcore.util.Players;

@NullMarked
public final class QuotaResolution {

    public static <T extends Comparable<T>> QuotaLimit<T> resolve(Player player, Quota<T> quota) {
        QuotaValues<T> values = quota.getValues();
        QuotaParams params = quota.getParams();

        Set<String> configuredKeys = values.getEntries().keySet();
        Set<String> bypassKeys = values.getBypasses();
        Set<String> matchedKeys = resolveMatchedKeys(player, configuredKeys, params);

        T fallbackValue = quota.getFallbackValue();

        if (matchedKeys.isEmpty()) {
            return QuotaLimit.of(fallbackValue);
        }

        T best = null;
        for (String key : matchedKeys) {
            if (bypassKeys.contains(key)) {
                return QuotaLimit.bypass(fallbackValue);
            }

            T candidate = values.getEntries().get(key);
            if (candidate != null && (best == null || quota.getRanking().isBetter(candidate, best))) {
                best = candidate;
            }
        }

        return QuotaLimit.of(best != null ? best : fallbackValue);
    }

    private static Set<String> resolveMatchedKeys(Player player, Set<String> keys, QuotaParams params) {
        Set<String> matchedKeys = new HashSet<>();

        if (params.isCheckGroups()) {
            matchedKeys.addAll(resolveMatchedGroups(player, keys));
        }

        if (params.isCheckPermissions()) {
            matchedKeys.addAll(resolveMatchedPermissions(player, keys, params.getPermissionPrefix()));
        }

        return matchedKeys;
    }

    private static Set<String> resolveMatchedGroups(Player player, Set<String> keys) {
        Set<String> playerGroups = Players.getInheritanceGroups(player);
        Set<String> matched = new HashSet<>();

        for (String group : playerGroups) {
            String normalized = LowerCase.internal(group);
            if (keys.contains(normalized)) {
                matched.add(normalized);
            }
        }

        return matched;
    }

    private static Set<String> resolveMatchedPermissions(Player player, Set<String> keys, String prefix) {
        Set<String> matched = new HashSet<>();

        for (String key : keys) {
            if (player.hasPermission(prefix + key)) {
                matched.add(key);
            }
        }

        return matched;
    }

    private QuotaResolution() {
    }
}
