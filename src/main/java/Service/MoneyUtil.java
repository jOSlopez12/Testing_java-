package service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class MoneyUtil {
    private MoneyUtil() {}

    /** "1234" -> "12.34", "-99" -> "-0.99" */
    public static String format(int cents) {
        boolean negative = cents < 0;
        int abs = Math.abs(cents);
        int dollars = abs / 100;
        int rem = abs % 100;
        String s = dollars + "." + (rem < 10 ? "0" + rem : rem);
        return negative ? "-" + s : s;
    }

    /** Suma de centavos (enteros). */
    public static int add(int a, int b) {
        return a + b;
    }

    /** Porcentaje de 'cents' redondeando HALF_UP al entero (centavo) más cercano. */
    public static int percentage(int cents, int percent) {
        BigDecimal c = new BigDecimal(cents);
        BigDecimal p = new BigDecimal(percent);
        BigDecimal result = c.multiply(p)
                .divide(new BigDecimal(100), 0, RoundingMode.HALF_UP);
        return result.intValueExact();
    }

    /** Total = base + impuesto(base). */
    public static int addTax(int baseCents, int taxPercent) {
        return baseCents + percentage(baseCents, taxPercent);
    }
}