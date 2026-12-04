/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.practicebot.x.nL;

public final class PlayerFilter$Mode
extends Enum<PlayerFilter$Mode> {
    public static final /* enum */ PlayerFilter$Mode ALLOWLIST;
    public static final /* enum */ PlayerFilter$Mode DENYLIST;
    private static final /* synthetic */ PlayerFilter$Mode[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public static PlayerFilter$Mode[] values() {
        return (PlayerFilter$Mode[])$VALUES.clone();
    }

    public static PlayerFilter$Mode valueOf(String string) {
        return Enum.valueOf(PlayerFilter$Mode.class, string);
    }

    private static /* synthetic */ PlayerFilter$Mode[] $values() {
        return new PlayerFilter$Mode[]{ALLOWLIST, DENYLIST};
    }

    static {
        $e$0 = nL.h("aeSVjJGH367e", -1161185141);
        $e$1 = nL.h("dwzKepaL/FE=", -147167876);
        ALLOWLIST = new PlayerFilter$Mode();
        DENYLIST = new PlayerFilter$Mode();
        $VALUES = PlayerFilter$Mode.$values();
    }
}

