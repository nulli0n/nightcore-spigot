package su.nightexpress.nightcore.util.number;

import java.math.BigDecimal;

@FunctionalInterface
public interface NumberFormatStrategy {

    String format(BigDecimal value);
}