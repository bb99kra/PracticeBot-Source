/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public final class uI {
    private final String dqT;
    private final String dqU;

    public uI(String string, String string2) {
        this.dqT = uI.normalize(string);
        this.dqU = uI.normalize(string2);
    }

    public uI(uI uI2) {
        this(uI2.dqT, uI2.dqU);
    }

    public static uI OU() {
        return new uI("", "");
    }

    public String me() {
        return this.dqT;
    }

    public String OV() {
        return this.dqU;
    }

    public boolean OW() {
        return !this.dqT.isBlank() && !this.dqU.isBlank();
    }

    private static String normalize(String string) {
        return string == null ? "" : string.trim().toLowerCase();
    }
}

