/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class eP {
    final String OY;
    final String OZ;

    private eP(String string, String string2) {
        this.OY = string;
        this.OZ = string2;
    }

    static eP ak(String string) {
        int n2 = string.indexOf(61);
        if (n2 < 0) {
            n2 = string.indexOf(32);
        }
        if (n2 <= 0 || n2 + 1 >= string.length()) {
            return null;
        }
        return new eP(string.substring(0, n2).trim(), string.substring(n2 + 1).trim());
    }
}

