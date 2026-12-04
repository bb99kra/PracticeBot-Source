/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.practicebot.x.nL;

public final class SpawnReason
extends Enum<SpawnReason> {
    public static final /* enum */ SpawnReason CHUNK_LOAD;
    public static final /* enum */ SpawnReason COMMAND;
    public static final /* enum */ SpawnReason CREATE;
    public static final /* enum */ SpawnReason PLUGIN;
    public static final /* enum */ SpawnReason RESPAWN;
    public static final /* enum */ SpawnReason TIMED_RESPAWN;
    private static final /* synthetic */ SpawnReason[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public static SpawnReason[] values() {
        return (SpawnReason[])$VALUES.clone();
    }

    public static SpawnReason valueOf(String string) {
        return Enum.valueOf(SpawnReason.class, string);
    }

    private static /* synthetic */ SpawnReason[] $values() {
        return new SpawnReason[]{CHUNK_LOAD, COMMAND, CREATE, PLUGIN, RESPAWN, TIMED_RESPAWN};
    }

    static {
        $e$0 = nL.h("o7N0EtUJKihTbg==", 1330638389);
        $e$1 = nL.h("pOqon1Kb6g==", 1420022352);
        $e$2 = nL.h("a8yhUvyY", 908650929);
        $e$3 = nL.h("qrxIfeK2", 1478040267);
        $e$4 = nL.h("zBG1Fax5bA==", -1891919663);
        $e$5 = nL.h("K4gqXjp76/GTTpoVaQ==", 2063343563);
        CHUNK_LOAD = new SpawnReason();
        COMMAND = new SpawnReason();
        CREATE = new SpawnReason();
        PLUGIN = new SpawnReason();
        RESPAWN = new SpawnReason();
        TIMED_RESPAWN = new SpawnReason();
        $VALUES = SpawnReason.$values();
    }
}

