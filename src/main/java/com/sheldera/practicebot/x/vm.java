/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Locale;

public final class vm {
    public static final String dBX = "diamond";
    public static final String dBY = "protection:3";

    private vm() {
    }

    public static String fr(String string) {
        int n2 = (vm.fs(string) + 1) % 5;
        return vm.dD(n2);
    }

    public static int fs(String string) {
        if (string == null || string.isBlank()) {
            return 0;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        if ("protection".equals(string2) || "prot".equals(string2)) {
            return 4;
        }
        if (!string2.startsWith("protection:") && !string2.startsWith("prot:")) {
            return 0;
        }
        int n2 = string2.indexOf(58);
        try {
            return Math.max(0, Math.min(4, Integer.parseInt(string2.substring(n2 + 1).trim())));
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    public static String ft(String string) {
        return vm.dD(vm.fs(string));
    }

    public static String dD(int n2) {
        int n3 = Math.max(0, Math.min(4, n2));
        return n3 == 0 ? "none" : "protection:" + n3;
    }

    public static String fu(String string) {
        return "iron".equalsIgnoreCase(string) ? dBX : "iron";
    }

    public static String fv(String string) {
        return "iron".equalsIgnoreCase(string) ? "iron" : dBX;
    }
}

