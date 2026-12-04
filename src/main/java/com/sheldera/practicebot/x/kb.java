/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class kb
extends Enum<kb> {
    public static final /* enum */ kb PANIC;
    public static final /* enum */ kb SITTING;
    public static final /* enum */ kb STANDING;
    private static final /* synthetic */ kb[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public static kb[] values() {
        return (kb[])$VALUES.clone();
    }

    public static kb valueOf(String string) {
        return Enum.valueOf(kb.class, string);
    }

    private static /* synthetic */ kb[] $values() {
        return new kb[]{PANIC, SITTING, STANDING};
    }

    static {
        $e$0 = nL.h("82UQ4zA=", 848475296);
        $e$1 = nL.h("yNTAQyZMtw==", 707612959);
        $e$2 = nL.h("jUzHp8bPT1s=", 1745469593);
        PANIC = new kb();
        SITTING = new kb();
        STANDING = new kb();
        $VALUES = kb.$values();
    }
}

