/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class im
extends Enum<im> {
    public static final /* enum */ im BOTH;
    public static final /* enum */ im LEFT;
    public static final /* enum */ im RIGHT;
    public static final /* enum */ im SHIFT_LEFT;
    public static final /* enum */ im SHIFT_RIGHT;
    private static final /* synthetic */ im[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;

    public static im[] values() {
        return (im[])$VALUES.clone();
    }

    public static im valueOf(String string) {
        return Enum.valueOf(im.class, string);
    }

    private static /* synthetic */ im[] $values() {
        return new im[]{BOTH, LEFT, RIGHT, SHIFT_LEFT, SHIFT_RIGHT};
    }

    static {
        $e$0 = nL.h("qNRqmw==", 1368467107);
        $e$1 = nL.h("lh0Kgw==", 1276785725);
        $e$2 = nL.h("r3t+X4U=", 1381626935);
        $e$3 = nL.h("Wah7wUXOj4tliA==", 1460535289);
        $e$4 = nL.h("iWCKTQenXawaFN4=", -347482398);
        BOTH = new im();
        LEFT = new im();
        RIGHT = new im();
        SHIFT_LEFT = new im();
        SHIFT_RIGHT = new im();
        $VALUES = im.$values();
    }
}

