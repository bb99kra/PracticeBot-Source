/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.examination.string;

import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

final class Strings {
    private Strings() {
    }

    @NotNull
    static String withSuffix(String string, char c2) {
        return string + c2;
    }

    @NotNull
    static String wrapIn(String string, char c2) {
        return c2 + string + c2;
    }

    static int maxLength(Stream<String> stream) {
        return stream.mapToInt(String::length).max().orElse(0);
    }

    @NotNull
    static String repeat(@NotNull String string, int n2) {
        if (n2 == 0) {
            return "";
        }
        if (n2 == 1) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(string.length() * n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }

    @NotNull
    static String padEnd(@NotNull String string, int n2, char c2) {
        return string.length() >= n2 ? string : String.format("%-" + n2 + "s", Character.valueOf(c2));
    }
}

