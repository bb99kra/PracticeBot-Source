/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.text.Normalizer;
import java.util.Locale;

final class nP {
    private nP() {
    }

    static String normalize(String string) {
        if (string == null || string.isBlank()) {
            return "";
        }
        String string2 = Normalizer.normalize(string, Normalizer.Form.NFKC);
        StringBuilder stringBuilder = new StringBuilder(string2.length());
        string2.codePoints().forEach(n2 -> {
            if (Character.isWhitespace(n2) || Character.getType(n2) == 16) {
                return;
            }
            stringBuilder.appendCodePoint(nP.ci(n2) ? 45 : n2);
        });
        return stringBuilder.toString().toUpperCase(Locale.ROOT);
    }

    private static boolean ci(int n2) {
        return n2 == 8208 || n2 == 8209 || n2 == 8210 || n2 == 8211 || n2 == 8212 || n2 == 8213 || n2 == 8722 || n2 == 65123 || n2 == 65293;
    }
}

