/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public final class wl
extends Enum<wl> {
    public static final /* enum */ wl dKs = new wl();
    public static final /* enum */ wl dKt = new wl();
    public static final /* enum */ wl dKu = new wl();
    public static final /* enum */ wl dKv = new wl();
    private static final /* synthetic */ wl[] dKw;

    public static wl[] RS() {
        return (wl[])dKw.clone();
    }

    public static wl fP(String string) {
        return Enum.valueOf(wl.class, string);
    }

    private static /* synthetic */ wl[] RT() {
        return new wl[]{dKs, dKt, dKu, dKv};
    }

    static {
        dKw = wl.RT();
    }
}

