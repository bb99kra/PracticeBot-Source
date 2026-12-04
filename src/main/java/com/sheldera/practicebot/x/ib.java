/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class ib
extends Enum<ib> {
    public static final /* enum */ ib SLIM;
    public static final /* enum */ ib WIDE;
    private static final /* synthetic */ ib[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public static ib[] values() {
        return (ib[])$VALUES.clone();
    }

    public static ib valueOf(String string) {
        return Enum.valueOf(ib.class, string);
    }

    private static /* synthetic */ ib[] $values() {
        return new ib[]{SLIM, WIDE};
    }

    static {
        $e$0 = nL.h("JKrWKg==", 1036415761);
        $e$1 = nL.h("yPNfrQ==", -1541347410);
        SLIM = new ib();
        WIDE = new ib();
        $VALUES = ib.$values();
    }
}

