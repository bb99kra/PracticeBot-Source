/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class kd
extends Enum<kd> {
    public static final /* enum */ kd DIGGING;
    public static final /* enum */ kd FEELING_HAPPY;
    public static final /* enum */ kd IDLING;
    public static final /* enum */ kd RISING;
    public static final /* enum */ kd SCENTING;
    public static final /* enum */ kd SEARCHING;
    public static final /* enum */ kd SNIFFING;
    private static final /* synthetic */ kd[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public static kd[] values() {
        return (kd[])$VALUES.clone();
    }

    public static kd valueOf(String string) {
        return Enum.valueOf(kd.class, string);
    }

    private static /* synthetic */ kd[] $values() {
        return new kd[]{DIGGING, FEELING_HAPPY, IDLING, RISING, SCENTING, SEARCHING, SNIFFING};
    }

    static {
        $e$0 = nL.h("/aWTeC+5/A==", 380263608);
        $e$1 = nL.h("qefmmifZICtbTDk6+Q==", 793688051);
        $e$2 = nL.h("r/snHA3A", -422613326);
        $e$3 = nL.h("skgp+3aW", 582459602);
        $e$4 = nL.h("7YFvmiqjV/M=", -1084592824);
        $e$5 = nL.h("GierepFZ+3Nj", -876848077);
        $e$6 = nL.h("i1JSICnPDvg=", -1113610698);
        DIGGING = new kd();
        FEELING_HAPPY = new kd();
        IDLING = new kd();
        RISING = new kd();
        SCENTING = new kd();
        SEARCHING = new kd();
        SNIFFING = new kd();
        $VALUES = kd.$values();
    }
}

