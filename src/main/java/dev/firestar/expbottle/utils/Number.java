package dev.firestar.expbottle.utils;

import java.text.NumberFormat;
import java.util.Locale;

public class Number {
    public Number() {
    }

    public static String formatWithThousandSeparatorUs(int number) {
        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.US);
        return numberFormat.format((long)number);
    }

    public static String formatWithThousandSeparatorNl(int number) {
        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.GERMAN);
        return numberFormat.format((long)number);
    }
}
