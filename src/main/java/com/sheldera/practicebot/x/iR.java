/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class iR
extends Enum<iR> {
    public static final /* enum */ iR PATHFIND;
    public static final /* enum */ iR TELEPORT;
    private static final /* synthetic */ iR[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public static iR[] values() {
        return (iR[])$VALUES.clone();
    }

    public static iR valueOf(String string) {
        return Enum.valueOf(iR.class, string);
    }

    private static /* synthetic */ iR[] $values() {
        return new iR[]{PATHFIND, TELEPORT};
    }

    static {
        $e$0 = nL.h("J1nvjnQ5njo=", 63197149);
        $e$1 = nL.h("gNZozYoqgTM=", 68214522);
        PATHFIND = new iR();
        TELEPORT = new iR();
        $VALUES = iR.$values();
    }
}

