/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.practicebot.x.nL;

public final class DespawnReason
extends Enum<DespawnReason> {
    public static final /* enum */ DespawnReason CHUNK_UNLOAD;
    public static final /* enum */ DespawnReason DEATH;
    public static final /* enum */ DespawnReason PENDING_RESPAWN;
    public static final /* enum */ DespawnReason PLUGIN;
    public static final /* enum */ DespawnReason RELOAD;
    public static final /* enum */ DespawnReason REMOVAL;
    public static final /* enum */ DespawnReason WORLD_UNLOAD;
    private static final /* synthetic */ DespawnReason[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public static DespawnReason[] values() {
        return (DespawnReason[])$VALUES.clone();
    }

    public static DespawnReason valueOf(String string) {
        return Enum.valueOf(DespawnReason.class, string);
    }

    private static /* synthetic */ DespawnReason[] $values() {
        return new DespawnReason[]{CHUNK_UNLOAD, DEATH, PENDING_RESPAWN, PLUGIN, RELOAD, REMOVAL, WORLD_UNLOAD};
    }

    static {
        $e$0 = nL.h("T/GheqEjQpFw85An", -1271849890);
        $e$1 = nL.h("EVzp2MA=", 300329816);
        $e$2 = nL.h("giv74ZmP6fxMpx9LNU3I", 991423287);
        $e$3 = nL.h("zcR3zhoC", -1093071482);
        $e$4 = nL.h("BTNZmBCZ", 1982252080);
        $e$5 = nL.h("jzsiSPb8Uw==", 1463974406);
        $e$6 = nL.h("Y29tsOqUbTJoElIA", -29186159);
        CHUNK_UNLOAD = new DespawnReason();
        DEATH = new DespawnReason();
        PENDING_RESPAWN = new DespawnReason();
        PLUGIN = new DespawnReason();
        RELOAD = new DespawnReason();
        REMOVAL = new DespawnReason();
        WORLD_UNLOAD = new DespawnReason();
        $VALUES = DespawnReason.$values();
    }
}

