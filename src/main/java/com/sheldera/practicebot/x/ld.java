/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class ld
extends Enum<ld> {
    public static final /* enum */ ld GROUND;
    public static final /* enum */ ld WALL_CLIMB;
    private static final /* synthetic */ ld[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public static ld[] values() {
        return (ld[])$VALUES.clone();
    }

    public static ld valueOf(String string) {
        return Enum.valueOf(ld.class, string);
    }

    private static /* synthetic */ ld[] $values() {
        return new ld[]{GROUND, WALL_CLIMB};
    }

    static {
        $e$0 = nL.h("Aiw5swAS", 272066891);
        $e$1 = nL.h("XkzooTxoQrdvzQ==", -2006282934);
        GROUND = new ld();
        WALL_CLIMB = new ld();
        $VALUES = ld.$values();
    }
}

