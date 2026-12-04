/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.practicebot.x.nL;

public final class CancelReason
extends Enum<CancelReason> {
    public static final /* enum */ CancelReason NPC_DESPAWNED;
    public static final /* enum */ CancelReason PLUGIN;
    public static final /* enum */ CancelReason REPLACE;
    public static final /* enum */ CancelReason STUCK;
    public static final /* enum */ CancelReason TARGET_DIED;
    public static final /* enum */ CancelReason TARGET_MOVED_WORLD;
    private static final /* synthetic */ CancelReason[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public static CancelReason[] values() {
        return (CancelReason[])$VALUES.clone();
    }

    public static CancelReason valueOf(String string) {
        return Enum.valueOf(CancelReason.class, string);
    }

    private static /* synthetic */ CancelReason[] $values() {
        return new CancelReason[]{NPC_DESPAWNED, PLUGIN, REPLACE, STUCK, TARGET_DIED, TARGET_MOVED_WORLD};
    }

    static {
        $e$0 = nL.h("V5ietKwoWr625Z8Z6A==", -1420567331);
        $e$1 = nL.h("+IqXWYb0", -1501317865);
        $e$2 = nL.h("329HOzqrGQ==", 827660771);
        $e$3 = nL.h("e2ON2AY=", 1939059227);
        $e$4 = nL.h("dNWmjIbXMzMxdWw=", -301117997);
        $e$5 = nL.h("/ESoGSVRu1j0JlUKTZvfdAC5", -454750925);
        NPC_DESPAWNED = new CancelReason();
        PLUGIN = new CancelReason();
        REPLACE = new CancelReason();
        STUCK = new CancelReason();
        TARGET_DIED = new CancelReason();
        TARGET_MOVED_WORLD = new CancelReason();
        $VALUES = CancelReason.$values();
    }
}

