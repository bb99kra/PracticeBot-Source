/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public final class cI
extends Enum<cI> {
    public static final /* enum */ cI la = new cI();
    public static final /* enum */ cI lb = new cI();
    public static final /* enum */ cI lc = new cI();
    private static final /* synthetic */ cI[] ld;

    public static cI[] dJ() {
        return (cI[])ld.clone();
    }

    public static cI d(String string) {
        return Enum.valueOf(cI.class, string);
    }

    static {
        ld = new cI[]{la, lb, lc};
    }
}

