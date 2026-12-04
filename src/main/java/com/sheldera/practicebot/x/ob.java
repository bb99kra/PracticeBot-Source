/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nN;
import java.util.List;
import java.util.Locale;

public final class ob {
    private static final List<String> csX = List.of("protection", "none");
    private static final List<String> csY = List.of("protection", "blast_protection", "none");
    private static final List<String> csZ = List.of("protection", "blast_protection");

    private ob() {
    }

    public static String d(nN nN2, String string) {
        List<String> list = ob.i(nN2);
        String string2 = ob.e(nN2, string);
        int n2 = list.indexOf(string2);
        return list.get((n2 + 1) % list.size());
    }

    public static String e(nN nN2, String string) {
        List<String> list = ob.i(nN2);
        String string2 = string == null ? "protection" : string.trim().toLowerCase(Locale.ROOT);
        return list.contains(string2) ? string2 : "protection";
    }

    private static List<String> i(nN nN2) {
        if (nN2 == nN.MACE) {
            return csX;
        }
        if (nN2 == nN.CART) {
            return csY;
        }
        return csZ;
    }
}

